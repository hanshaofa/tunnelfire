package com.lkt.tunnelFire.web.dict.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.web.dict.entity.SysDictTree;
import com.lkt.tunnelFire.web.dict.exception.DictExcEnum;
import com.lkt.tunnelFire.web.dict.mapper.SysDictTreeMapper;
import com.lkt.tunnelFire.web.dict.service.SysDictTreeService;
import com.lkt.tunnelFire.web.dict.vo.DictTreeVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-18
 */
@Service
public class SysDictTreeServiceImpl extends ServiceImpl<SysDictTreeMapper, SysDictTree> implements SysDictTreeService {

    @Override
    public void addDictItem(DictTreeVO dictTreeVO) {
        SysDictTree byCode = getByCode(dictTreeVO.getCode());
        if (byCode != null) {
            throw new BizException(DictExcEnum.DICT_CODE_EXIST.getWrapper());
        }


        SysDictTree sysDictTree = new SysDictTree();
        BeanUtils.copyProperties(dictTreeVO, sysDictTree);

        this.save(sysDictTree);

    }

    @Override
    public void updateDictItem(DictTreeVO dictTreeVO) {
        Integer id = dictTreeVO.getId();
        SysDictTree dict = this.getById(id);
        if (dict == null) {
            return;
        }
        checkSame(id, dictTreeVO.getCode());
        BeanUtils.copyProperties(dictTreeVO, dict);
        this.updateById(dict);

    }

    @Override
    public DictTreeVO detail(Integer id) {
        SysDictTree tree = this.getById(id);
        DictTreeVO dictTreeVO = new DictTreeVO();
        if (tree == null) {
            return dictTreeVO;
        }
        BeanUtils.copyProperties(tree, dictTreeVO);
        return dictTreeVO;
    }

    @Override
    public SysDictTree getByCode(String code) {
        QueryWrapper<SysDictTree> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysDictTree::getCode, code);
        SysDictTree one = this.getOne(queryWrapper);
        return one;
    }

    @Override
    public List<SysDictTree> getChildren(Integer id) {
        QueryWrapper<SysDictTree> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysDictTree::getParentId, id);
        return this.list(queryWrapper);
    }

    @Override
    public List<DictTreeVO> listDict() {
        List<DictTreeVO> treeVOS = new ArrayList<>();
        List<SysDictTree> list = this.list();

        if (CollectionUtils.isEmpty(list)) {
            return treeVOS;
        }
        List<DictTreeVO> all = list.parallelStream().map(m -> {
            DictTreeVO dictTreeVO = new DictTreeVO();
            BeanUtils.copyProperties(m, dictTreeVO);
            dictTreeVO.setValue(m.getCode());
            return dictTreeVO;
        }).collect(Collectors.toList());

        //找到根据节点
        List<DictTreeVO> root = all.parallelStream().filter(m -> m.getParentId() == null || m.getParentId() == 0).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(root)) {
            return treeVOS;
        }
        for (DictTreeVO dictTreeVO : root) {
            List<DictTreeVO> children = dictChildren(dictTreeVO, all);
            dictTreeVO.setChildren(children);
            treeVOS.add(dictTreeVO);

        }
        return treeVOS;
    }

    @Override
    public DictTreeVO listDictByCode(String code) {
        DictTreeVO re = new DictTreeVO();

        List<SysDictTree> list = this.list();
        List<DictTreeVO> all = list.parallelStream().map(m -> {
            DictTreeVO dictTreeVO = new DictTreeVO();
            BeanUtils.copyProperties(m, dictTreeVO);
            dictTreeVO.setValue(m.getCode());
            return dictTreeVO;
        }).collect(Collectors.toList());
        //查询本级
        List<DictTreeVO> cur = all.parallelStream().filter(m -> m.getCode().equals(code)).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(cur)) {
            return re;
        }
        DictTreeVO dictTreeVO = cur.get(0);
        List<DictTreeVO> treeVOS = dictChildren(dictTreeVO, all);
        dictTreeVO.setChildren(treeVOS);
        return dictTreeVO;
    }

    @Override
    public void deleteDict(Integer id) {
        List<SysDictTree> children = getChildren(id);
        if (!CollectionUtils.isEmpty(children)) {
            throw new BizException(DictExcEnum.DICT_ITEM_CHILDREN_EXIST.getWrapper());
        }
        SysDictTree byId = getById(id);
        if(byId!=null) {

        }
        this.removeById(id);

    }

    @Override
    public String getLabelByCode(String code) {
        QueryWrapper<SysDictTree> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysDictTree::getCode, code);
        SysDictTree one = this.getOne(queryWrapper);
        if (one == null) {

            return "";
        }
        return one.getLabel();
    }

    public List<DictTreeVO> dictChildren(DictTreeVO parent, List<DictTreeVO> all) {
        List<DictTreeVO> children =
                all.parallelStream().filter(
                        m -> parent.getId().equals(m.getParentId())
                ).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(children)) {
            return null;
        } else {
            List<DictTreeVO> childrenList = parent.getChildren();
            for (DictTreeVO p : children) {
                if (childrenList == null) {
                    childrenList = new ArrayList<>();
                    parent.setChildren(childrenList);
                }
                childrenList.add(p);
                dictChildren(p, all);
            }
        }
        return children;
    }

    private void checkSame(Integer id, String code) {
        SysDictTree byCode = getByCode(code);
        if (byCode != null && !byCode.getId().equals(id)) {
            throw new BizException(DictExcEnum.DICT_CODE_EXIST.getWrapper());
        }
    }
}

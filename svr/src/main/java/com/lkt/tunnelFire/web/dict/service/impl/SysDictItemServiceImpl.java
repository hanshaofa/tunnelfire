package com.lkt.tunnelFire.web.dict.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.mybatisplus.XPage;
import com.lkt.tunnelFire.common.utils.BeanHumpUtils;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.dict.entity.SysDict;
import com.lkt.tunnelFire.web.dict.entity.SysDictItem;
import com.lkt.tunnelFire.web.dict.exception.DictExcEnum;
import com.lkt.tunnelFire.web.dict.mapper.SysDictItemMapper;
import com.lkt.tunnelFire.web.dict.service.SysDictItemService;
import com.lkt.tunnelFire.web.dict.service.SysDictService;
import com.lkt.tunnelFire.web.dict.vo.DictInfoUpdateVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemDetailVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemInsetVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 系统字典数据项 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-29
 */
@Service
public class SysDictItemServiceImpl extends ServiceImpl<SysDictItemMapper, SysDictItem> implements SysDictItemService {


    @Autowired
    private SysDictService sysDictService;

    @Autowired
    private SysDictItemService sysDictItemService;



    @Override
    public void addDictItem(DictItemInsetVO dictItemInsetVo) {

        SysDict dict = sysDictService.getById(dictItemInsetVo.getDictId());
        if (dict == null) {
            throw new BizException(DictExcEnum.DICT_NOT_EXIST.getWrapper());
        }
        SysDictItem old = findByName(dictItemInsetVo.getText());
        if (old != null) {
            throw new BizException(DictExcEnum.DICT_ITEM_EXIST.getWrapper());
        }

        SysDictItem sysDictItem = new SysDictItem();
        BeanUtils.copyProperties(dictItemInsetVo, sysDictItem);

        this.save(sysDictItem);




    }

    @Override
    public void updateDictItem(DictItemDetailVO dictItemInsetVo) {
        SysDictItem old = findByName(dictItemInsetVo.getText());
        if (old != null && !old.getId().equals(dictItemInsetVo.getId())) {
            throw new BizException(DictExcEnum.DICT_ITEM_EXIST.getWrapper());
        }
        SysDictItem item = this.getById(dictItemInsetVo.getId());
        if (item == null) {
            throw new BizException(DictExcEnum.DICT_ITEM_NOT_EXIST.getWrapper());
        }
        item.setText(dictItemInsetVo.getText());
        item.setValue(dictItemInsetVo.getValue());
        item.setDes(dictItemInsetVo.getDes());
        item.setSort(dictItemInsetVo.getSort());
        item.setStatus(dictItemInsetVo.getStatus());

        this.updateById(item);


    }

    @Override
    public SysDictItem findByName(String name) {
        QueryWrapper<SysDictItem> sysDictItemQueryWrapper = new QueryWrapper<>();
        sysDictItemQueryWrapper.lambda().eq(SysDictItem::getText, name);
        return this.getOne(sysDictItemQueryWrapper);

    }

    @Override
    public PageResultVO<SysDictItem> findSysItemList(Integer dictId, String name, String status, Long current,
                                                     Long pageSize, String order, String column) {

        PageResultVO<SysDictItem> resultVO = new PageResultVO<>();

        //分页参数
        XPage<SysDictItem> pageParams = new XPage<>(current, pageSize, BeanHumpUtils.camelToUnderline(column), order);
        QueryWrapper<SysDictItem> sysDictItemQueryWrapper = new QueryWrapper<>();
        sysDictItemQueryWrapper.lambda().eq(SysDictItem::getDictId, dictId);
        if (!StringUtils.isEmpty(status)) {
            boolean b = Boolean.parseBoolean(status);
            sysDictItemQueryWrapper.lambda().eq(SysDictItem::getStatus, b);
        }
        if (!StringUtils.isEmpty(name)) {
            sysDictItemQueryWrapper.lambda().like(SysDictItem::getText, name);
        }


        Page<SysDictItem> sysDictItemPage = this.baseMapper.selectPage(pageParams, sysDictItemQueryWrapper);
        //执行分页
        List<SysDictItem> records = sysDictItemPage.getRecords();
        resultVO.setList(records);
        resultVO.setTotal(sysDictItemPage.getTotal());
        return resultVO;

    }

    @Override
    public void deleteById(Integer id) {
        SysDictItem byId = getById(id);
        if (byId != null) {
            this.removeById(id);

        }
    }

    @Override
    public Map<String, List<DictItemVO>> allDict() {

        Map<String, List<DictItemVO>> r = new HashMap<>();

        List<SysDict> dictList = sysDictService.list();
        List<SysDictItem> items = sysDictItemService.list();

        for (SysDict dict : dictList) {
            List<DictItemVO> dictItemVOS = r.get(dict.getCode());
            if (CollectionUtils.isEmpty(dictItemVOS)) {
                dictItemVOS = new ArrayList<>();
                r.put(dict.getCode(), dictItemVOS);
            }
            for (SysDictItem item : items) {
                if (item.getDictId().equals(dict.getId())) {
                    DictItemVO dictItemVO = new DictItemVO();
                    dictItemVO.setLabel(item.getText());
                    dictItemVO.setValue(item.getValue());
                    dictItemVOS.add(dictItemVO);
                }
            }
        }
        return r;
    }

    @Override
    public List<DictInfoUpdateVO> allDictType() {
        List<SysDict> dictList = sysDictService.list();
        List<DictInfoUpdateVO> dictInfoUpdateVOS = dictList.parallelStream().map(m -> {
            DictInfoUpdateVO dictInfoUpdateVO = new DictInfoUpdateVO();
            BeanUtils.copyProperties(m, dictInfoUpdateVO);
            return dictInfoUpdateVO;
        }).collect(Collectors.toList());
        return dictInfoUpdateVOS;
    }

    @Override
    public List<DictItemVO> allItemById(Integer id) {

        QueryWrapper<SysDictItem> itemWrapper = new QueryWrapper<>();
        itemWrapper.lambda().eq(SysDictItem::getDictId, id);

        List<SysDictItem> dictItems = sysDictItemService.list(itemWrapper);
        if (CollectionUtils.isEmpty(dictItems)) {
            return new ArrayList<>();
        }
        List<DictItemVO> collect = dictItems.parallelStream().map(m -> {
            DictItemVO dictItemVO = new DictItemVO();
            BeanUtils.copyProperties(m, dictItemVO);
            dictItemVO.setLabel(m.getText());
            return dictItemVO;
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public List<SysDictItem> allItemByDictId(Integer id) {
        QueryWrapper<SysDictItem> itemWrapper = new QueryWrapper<>();
        itemWrapper.lambda().eq(SysDictItem::getDictId, id);
        return this.list(itemWrapper);
    }

    @Override
    public List<DictItemVO> allItemByCode(String code) {
        return sysDictService.getSysDictByCode(code);
    }
}

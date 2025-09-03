package com.lkt.tunnelFire.web.dict.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.mybatisplus.XPage;
import com.lkt.tunnelFire.common.utils.BeanHumpUtils;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.dict.entity.SysDict;
import com.lkt.tunnelFire.web.dict.exception.DictExcEnum;
import com.lkt.tunnelFire.web.dict.mapper.SysDictMapper;
import com.lkt.tunnelFire.web.dict.service.SysDictItemService;
import com.lkt.tunnelFire.web.dict.service.SysDictService;
import com.lkt.tunnelFire.web.dict.vo.DictInfoSaveVO;
import com.lkt.tunnelFire.web.dict.vo.DictInfoUpdateVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 系统字典表 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-29
 */
@Service
public class SysDictServiceImpl extends ServiceImpl<SysDictMapper, SysDict> implements SysDictService {

    @Autowired
    private SysDictItemService itemService;


    /**
     * 保存数据字典
     *
     * @param sysDict sysDict
     */
    @Override
    public void saveDit(DictInfoSaveVO sysDict) {
        SysDict sys = new SysDict();
        sys.setCode(sysDict.getCode());
        sys.setDes(sysDict.getDes());
        sys.setName(sysDict.getName());
        this.save(sys);
    }

    /**
     * 修改数据字典
     *
     * @param updateVO 修改数据字典
     */
    @Override
    public void updateDit(DictInfoUpdateVO updateVO) {
        Integer id = updateVO.getId();
        SysDict dict = this.getById(id);
        if (dict == null) {
            throw new BizException(DictExcEnum.DICT_NOT_EXIST.getWrapper());
        }
        dict.setName(updateVO.getName());
        dict.setDes(updateVO.getDes());
        dict.setCode(updateVO.getCode());

        this.updateById(dict);
    }

    @Override
    public PageResultVO<SysDict> queryDictList(String name,
                                               String code,
                                               String keyword,
                                               Long current,
                                               Long pageSize,
                                               String order,
                                               String column) {
        PageResultVO<SysDict> resultVO = new PageResultVO<>();

        //分页参数
        XPage<SysDict> pageParams = new XPage<>(current, pageSize, BeanHumpUtils.camelToUnderline(column),order);
        QueryWrapper<SysDict> sysDictQueryWrapper = new QueryWrapper<>();
        if (!StringUtils.isEmpty(code)) {
            sysDictQueryWrapper.lambda().eq(SysDict::getCode, code);
        }
        if (!StringUtils.isEmpty(name)) {
            sysDictQueryWrapper.lambda().like(SysDict::getName, name);
        }

        if(!StringUtils.isEmpty(keyword)){
            sysDictQueryWrapper.lambda().and(tmp -> tmp.like(SysDict::getName, keyword).or().like(SysDict::getCode, keyword));
        }


        Page<SysDict> sysDictPage = this.baseMapper.selectPage(pageParams, sysDictQueryWrapper);
        //执行分页
        List<SysDict> records = sysDictPage.getRecords();
        resultVO.setList(records);
        resultVO.setTotal(sysDictPage.getTotal());
        return resultVO;
    }

    @Override
    public void deleteDit(Integer id) {
        this.removeById(id);
    }

    @Override
    public SysDict dictDetail(Integer id) {
        SysDict byId = this.getById(id);
        return byId;
    }

    @Override
    public List<DictItemVO> getSysDictByCode(String code) {
        QueryWrapper<SysDict> dictQueryWrapper = new QueryWrapper<>();
        dictQueryWrapper.lambda().eq(SysDict::getCode,code);
        List<SysDict> list = this.list(dictQueryWrapper);
        if(CollectionUtils.isEmpty(list)){
            return null;
        }
        SysDict sysDict = list.get(0);
        List<DictItemVO> dictItemVOS = itemService.allItemById(sysDict.getId());
        return dictItemVOS;
    }

    @Override
    public String getValueByLabel(String code, String label) {

        List<DictItemVO> sysDictByCode = getSysDictByCode(code);
        if (CollectionUtils.isEmpty(sysDictByCode)) {
            return null;
        }
        List<DictItemVO> collect = sysDictByCode.parallelStream().
                filter(map -> map.getLabel().equals(label)).collect(Collectors.toList());

        if (CollectionUtils.isEmpty(collect)) {
            return null;

        }
        return collect.get(0).getValue();
    }

    @Override
    public String getLabelByValue(String code, String value) {
        List<DictItemVO> sysDictByCode = getSysDictByCode(code);
        if (CollectionUtils.isEmpty(sysDictByCode)) {
            return null;
        }
        List<DictItemVO> collect = sysDictByCode.parallelStream().
                filter(map -> map.getValue().equals(value)).collect(Collectors.toList());

        if (CollectionUtils.isEmpty(collect)) {
            return null;

        }
        return collect.get(0).getLabel();
    }

    @Override
    public SysDict getByCode(String code) {
        QueryWrapper<SysDict> dictQueryWrapper = new QueryWrapper<>();
        dictQueryWrapper.lambda().eq(SysDict::getCode,code);
        return this.getOne(dictQueryWrapper);
    }


}

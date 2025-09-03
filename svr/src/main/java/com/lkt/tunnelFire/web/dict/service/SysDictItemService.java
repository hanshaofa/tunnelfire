package com.lkt.tunnelFire.web.dict.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.dict.entity.SysDictItem;
import com.lkt.tunnelFire.web.dict.vo.DictInfoUpdateVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemDetailVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemInsetVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemVO;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 系统字典数据项 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-29
 */
public interface SysDictItemService extends IService<SysDictItem> {
    /**
     * 新增数据项
     *
     * @param dictItemInsetVo 数据项
     */
    void addDictItem(DictItemInsetVO dictItemInsetVo);

    /**
     * 修改数据项
     *
     * @param dictItemInsetVo 数据项详情
     */
    void updateDictItem(DictItemDetailVO dictItemInsetVo);

    /**
     * 通过名称查询数据项
     *
     * @param name 数据项名称
     * @return SysDictItem
     */
    SysDictItem findByName(String name);


    /**
     * 通过名称查询数据项
     *
     * @param name 数据项名称
     * @return SysDictItem
     */
    PageResultVO<SysDictItem> findSysItemList(
            Integer dictId,
            String name,
            String status,
            Long current,
            Long pageSize,
            String order,
            String column);

    /**
     * 删除制定字典项
     *
     * @param id id
     */
    void deleteById(Integer id);

    /**
     * 获取所有字典项
     */
    Map<String, List<DictItemVO>>  allDict();

    /**
     * 获取所有字典类型
     */
    List<DictInfoUpdateVO>  allDictType();


    /**
     * 获取字典项列表通过字典类型id
     */
    List<DictItemVO>  allItemById(Integer id);



    /**
     * 获取字典项列表通过字典类型id
     */
    List<SysDictItem>  allItemByDictId(Integer id);

    List<DictItemVO> allItemByCode(String code);
}

package com.lkt.tunnelFire.web.dict.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.dict.entity.SysDict;
import com.lkt.tunnelFire.web.dict.vo.DictInfoSaveVO;
import com.lkt.tunnelFire.web.dict.vo.DictInfoUpdateVO;
import com.lkt.tunnelFire.web.dict.vo.DictItemVO;

import java.util.List;

/**
 * <p>
 * 系统字典表 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-29
 */
public interface SysDictService extends IService<SysDict> {
    /**
     * 保存数据字典
     *
     * @param sysDict sysDict
     */
    void saveDit(DictInfoSaveVO sysDict);


    /**
     * 修改数据字典
     *
     * @param updateVO updateVO
     */
    void updateDit(DictInfoUpdateVO updateVO);

    /**
     * 分页查询数据字典
     *
     * @return 结果
     */
    PageResultVO<SysDict> queryDictList(String name,
                                        String code,
                                        String keyword,
                                        Long current,
                                        Long pageSize,
                                        String order,
                                        String column);

    /**
     * 删除 数据字典
     *
     * @param id id
     */
    void deleteDit(Integer id);

    /**
     * 查询数据字典详情
     *
     * @param id id
     * @return detail
     */
    SysDict dictDetail(Integer id);

    /**
     * 通过code获取数据项
     *
     * @param code code
     * @return 数据项集合
     */
    List<DictItemVO> getSysDictByCode(String code);

    /**
     * 校验是否合法 code
     * @param code code
     * @param label 名字
     * @return value
     */
    String getValueByLabel(String code,String label);


    /**
     * 校验是否合法 code
     * @param code code
     * @param value zhi
     * @return value
     */
    String getLabelByValue(String code,String value);


    /**
     * 获取字典通过code
     */
    SysDict getByCode(String code);


}

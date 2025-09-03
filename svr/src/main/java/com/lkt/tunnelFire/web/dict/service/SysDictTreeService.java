package com.lkt.tunnelFire.web.dict.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.dict.entity.SysDictTree;
import com.lkt.tunnelFire.web.dict.vo.DictTreeVO;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-18
 */
public interface SysDictTreeService extends IService<SysDictTree> {

    /**
     * 新增数据项
     *
     * @param dictTreeVO 数据字典
     */
    void addDictItem(DictTreeVO dictTreeVO);

    /**
     * 修改数据项
     *
     * @param dictTreeVO 数据字典
     */
    void updateDictItem(DictTreeVO dictTreeVO);

    /**
     * 数据字典详情
     *
     * @param id 数据字典id
     */
    DictTreeVO detail(Integer id);

    /**
     * 通过code 获取数据字典
     *
     * @param code 字典编码
     * @return SysDictTree
     */
    SysDictTree getByCode(String code);

    /**
     * id 获取数据字典 子集
     *
     * @param id 字典编码
     * @return SysDictTree
     */
    List<SysDictTree> getChildren(Integer id);

    /**
     * 查询字典树
     *
     * @return DictTreeVO
     */
    List<DictTreeVO> listDict();

    /**
     * 查询字典树
     *
     * @return DictTreeVO
     */
    DictTreeVO listDictByCode(String code);


    /**
     * 删除字典
     *
     */
    void deleteDict(Integer id);

    /**
     * 字典编码 查询label
     * @param code 字典编码
     * @return 查询label
     */
    String getLabelByCode(String code);

}

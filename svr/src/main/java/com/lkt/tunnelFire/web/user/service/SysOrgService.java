package com.lkt.tunnelFire.web.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.vo.OrgDataVO;
import com.lkt.tunnelFire.web.user.vo.OrgInfoVO;
import com.lkt.tunnelFire.web.user.vo.OrgTreeVO;

import java.util.List;


/**
 * <p>
 * 系统机构表 服务类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
public interface SysOrgService extends IService<SysOrg> {
    /**
     * 添加org
     *
     * @param orgInfoVO org信息
     */
    void addOrg(OrgInfoVO orgInfoVO);

    /**
     * 添加org
     *
     * @param orgInfoVO org信息
     */
    void updateOrg(OrgInfoVO orgInfoVO);


    /**
     * 通过名称查询机构
     *
     * @param name 机构名称
     * @return 机构信息
     */
    SysOrg findOrgByName(String name);

    /**
     * 删除机构
     *
     * @param id 机构id
     */
    void deleteOrg(Integer id);


    /**
     * 通过id 查询下一级 机构
     *
     * @param id id
     * @return 机构列表信息
     */
    List<SysOrg> findNextOrgById(Integer id);

    /**
     * 通过id 查询下一级 机构
     *
     * @param id id
     * @return 机构列表信息
     */
    OrgInfoVO orgDetail(Integer id);

    /**
     * 机构数
     *
     * @return 机构列表信息
     */
    OrgDataVO orgList();

    /**
     * 机构数
     *
     * @return 机构列表信息
     */
    OrgDataVO orgAllList();

    /**
     * 搜索机构数
     *
     * @return 机构列表信息
     */
    List<OrgTreeVO> searchList(String name);

    /**
     * 查询机构名称通过机构id
     *
     * @param id id
     * @return 名称
     */

    String nameById(Integer id);

    /**
     * 获取本级以及下级机构
     *
     * @return 机构列表
     */
    List<OrgInfoVO> getCurAndNext();



    /**
     * 获取本级以及下级机构
     *
     * @return 机构列表
     */
    List<SysOrg> getCurAndNextAll(Integer ordId);

    /**
     * 所有机构
     *
     * @return 机构列表
     */
    List<OrgInfoVO> getAllOrg();

    /**
     * 用户机构信息名称
     */
    String userOrg(Integer userId);


    /**
     * 是否叶子机构节点
     */
    Boolean isLeaf(Integer orgId);


    List<SysOrg> getByParentId(Integer parentId);

}

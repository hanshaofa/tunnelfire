package com.lkt.tunnelFire.web.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.vo.OrgInfoVO;

import java.util.List;


/**
 * <p>
 * 系统机构表 Mapper 接口
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
public interface SysOrgMapper extends BaseMapper<SysOrg> {


    /**
     * 查询所有机构信息
     */
    List<OrgInfoVO> getAllOrgInfo();


    /**
     * 查询所有机构信息
     */
    List<SysOrg> getAllOrgEntity();


    SysOrg getOrgDetail(Integer id);

}

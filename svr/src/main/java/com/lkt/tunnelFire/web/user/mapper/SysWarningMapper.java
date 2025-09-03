package com.lkt.tunnelFire.web.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lkt.tunnelFire.web.user.entity.SysWarning;
import com.lkt.tunnelFire.web.user.vo.BusinessWarningVO;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 系统预警信息 Mapper 接口
 * </p>
 *
 * @author 肖强
 * @since 2022-06-06
 */
public interface SysWarningMapper extends BaseMapper<SysWarning> {

    SysWarning getWarnDetail(String id);

    List<BusinessWarningVO> listAllotBorrowUnReads(List<? extends Serializable> typeList,List<? extends Serializable> list);
}

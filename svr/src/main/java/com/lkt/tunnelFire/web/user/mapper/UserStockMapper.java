package com.lkt.tunnelFire.web.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lkt.tunnelFire.web.user.entity.UserStock;
import com.lkt.tunnelFire.web.user.vo.UserStockQueryVO;

/**
 * 人员仓库关联表(UserStock)表数据库访问层
 *
 * @author makejava
 * @since 2023-09-01 16:34:31
 */
public interface UserStockMapper extends BaseMapper<UserStock> {

    Page<UserStockQueryVO> queryByPage(Page<UserStockQueryVO> page, Integer stockId, String userName);
}


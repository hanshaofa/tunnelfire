package com.lkt.tunnelFire.common.utils;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpUtil;
import com.lkt.tunnelFire.constant.BaseConstants;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.vo.UserInfoVO;

public class UserSessionUtils {
    /**
     * 获取 当前用户信息
     *
     * @return SysUser
     */
    public static SysUser getCurUser() {
        // 获取session
        SaSession session = StpUtil.getSession();
        // 获取用户信息
        UserInfoVO sysUser = (UserInfoVO) session.get(BaseConstants.SESSION_USER_KEY);
        return sysUser.getSysUser();
    }
}

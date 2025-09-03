package com.lkt.tunnelFire.common.satoken;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpUtil;
import com.lkt.tunnelFire.constant.BaseConstants;
import com.lkt.tunnelFire.web.user.comm.UserManageErrorEnum;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.exception.UserManageException;
import com.lkt.tunnelFire.web.user.vo.UserInfoVO;

import java.util.List;

public class SysTokenUtil {
    /**
     * 获取当前用户信息
     * @return SysUser
     */
    public static SysUser getCurrUser() {
        // 获取session
        SaSession session = StpUtil.getSession();
        if (session == null) {
            // throw new UserManageException(UserManageErrorEnum.USER_NOT_EXIST);
        }
        // 获取用户信息
        UserInfoVO userInfoVO = (UserInfoVO) session.get(BaseConstants.SESSION_USER_KEY);
        if (userInfoVO == null) {
            throw new UserManageException(UserManageErrorEnum.USER_NOT_EXIST);
        }
        return userInfoVO.getSysUser();
    }

    /**
     * 获取当前用户信息
     * @return SysUserInfo
     */
    public static UserInfoVO getCurrUserInfo() {
        try {
            // 获取session
            SaSession session = StpUtil.getSession();
            if (session == null) {
                throw new UserManageException(UserManageErrorEnum.USER_NOT_EXIST);
            }
            // 获取用户信息
            UserInfoVO userInfoVO = (UserInfoVO) session.get(BaseConstants.SESSION_USER_KEY);
            if (userInfoVO == null) {
                throw new UserManageException(UserManageErrorEnum.USER_NOT_EXIST);
            }
            return userInfoVO;
        }catch (Exception e){
            return null;
        }

    }

    /**
     * 权限校验
     */
    public static boolean authority(Integer id){
        UserInfoVO currUserInfo = getCurrUserInfo();
        if(currUserInfo==null){
            return false;
        }
        List<Integer> userIds = currUserInfo.getUserIds();
        return userIds.contains(id);
    }
}

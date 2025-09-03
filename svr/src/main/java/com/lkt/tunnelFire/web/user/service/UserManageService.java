package com.lkt.tunnelFire.web.user.service;

import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.user.vo.*;

import java.util.List;

public interface UserManageService {
    /**
     * 登录接口
     *
     * @param account  账号
     * @param password 密码
     * @param code     验证码
     * @param key      验证key
     * @return 用户信息
     */

    UserInfoVO login(String account, String password, String code, String key);

    /**
     * 重新登录接口
     *
     * @param account  账号
     * @param password 密码
     * @return 用户信息
     */
    UserInfoVO reLogin(String account, String password);

    /**
     * 修改用户密码
     *
     * @param pwd    旧密码
     * @param newPwd 新密码
     */
    void updatePwd(String pwd, String newPwd);


    /**
     * 添加系统用户
     *
     * @param addUserVO 添加系统用户
     */
    void addUser(AddUserVO addUserVO);

    /**
     * 修改系统用户
     *
     * @param updateUserVO 修改系统用户
     */
    void updateUser(UpdateUserVO updateUserVO);

    /**
     * @param current  当前页
     * @param pageSize 长度
     * @param account  账号
     * @param gender   性别
     * @param name     名称
     * @param phone    电话
     * @param status   状态
     * @return 列表
     */
    PageResultVO<SysUserVO> list(Long current,
                                 Long pageSize,
                                 String account,
                                 String gender,
                                 String name,
                                 String phone,
                                 String status,
                                 Integer org,
                                 String order, String column);

    /**
     * 用户详情
     *
     * @param id 用户id
     * @return AddUserVO
     */
    AddUserVO detail(Integer id);

    /**
     * 删除用户
     *
     * @param id 用户id
     */
    void delete(Integer id);

    /**
     * 重置用户密码
     *
     * @param resetPasswordVO 密码信息
     */
    void resetPassword(ResetPasswordVO resetPasswordVO);

    /**
     * 设置用户状态
     *
     * @param status 状态信息
     */
    void setUserStatus(UserStatusVO status);


    /**
     * 用户数据获取
     */
    UserDataVO getUserData();


    /**
     * 当前机构所有用户及下级机构用户
     */
    List<UserListVO> getUseListByOrg(Integer orgId);

    /**
     * 当前机构所有用户及下级机构用户
     */
    List<UserListVO> getUseList(Integer orgId);

    /**
     * 当前指定机构所有用户
     */
    List<UserListVO> getUseByOrg(Integer id);


    List<UserListVO> all();

    List<UserListVO> all(Integer stockId);
}

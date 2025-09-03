package com.lkt.tunnelFire.web.user.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.RandomUtil;
import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.common.exception.SysException;
import com.lkt.tunnelFire.common.result.SysErrorEnum;
import com.lkt.tunnelFire.common.satoken.SysTokenUtil;
import com.lkt.tunnelFire.common.utils.CacheUtils;
import com.lkt.tunnelFire.common.utils.MD5Util;
import com.lkt.tunnelFire.common.utils.RandImageUtil;
import com.lkt.tunnelFire.common.utils.ThreadLocalUtils;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.syslog.annotation.Log;
import com.lkt.tunnelFire.web.syslog.enums.ModuleEnum;
import com.lkt.tunnelFire.web.user.comm.UserManageErrorEnum;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.exception.UserManageException;
import com.lkt.tunnelFire.web.user.service.UserManageService;
import com.lkt.tunnelFire.web.user.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户登录接口
 *
 * @author 肖强
 * 2022年4月28日
 */
@Api(tags = "用户管理")
@Slf4j
@RequestMapping("/user")
@RestController
public class SysUserController {

    private static final String BASE_CHECK_CODES = "qwertyuiplkjhgfdsazxcvbnmQWERTYUPLKJHGFDSAZXCVBNM1234567890";


    @Autowired
    private UserManageService userManageService;

    /**
     * 用户登录管理
     */
    @Log(module = ModuleEnum.LOGIN, type = "用户登录", desc = "用户登录请求")
    @ApiOperation(value = "登录", notes = "用户登录接口")
    @PostMapping("/login")
    public UserInfoVO login(@Validated @RequestBody LoginVO loginVO) throws Exception {
        //参数校验
        return userManageService.login(loginVO.getAccount(), loginVO.getPassword(),
                loginVO.getCode(), loginVO.getKey());
    }

    /**
     * 用户重新登录
     */
    @Log(module = ModuleEnum.LOGIN, type = "用户登录", desc = "用户登录请求")
    @ApiOperation(value = "重新登录", notes = "用户登录接口")
    @PostMapping("/reLogin")
    public UserInfoVO reLogin(@RequestBody ReLoginVO loginVO) {
        //参数校验
        if (loginVO == null
                || StringUtils.isEmpty(loginVO.getPassword())
                || StringUtils.isEmpty(loginVO.getAccount())) {
            log.error("user login valid param!:{}", loginVO);
            throw new SysException(SysErrorEnum.PARAM_VALID);
        }
        return userManageService.reLogin(loginVO.getAccount(), loginVO.getPassword());
    }

    /**
     * 获取验证码
     */

    @ApiOperation(value = "获取验证码")
    @GetMapping("/randomImage/{key}")
    public String randomImage(@PathVariable("key") String key) {
        String res = null;
        try {
            //生成验证码
            String code = RandomUtil.randomString(BASE_CHECK_CODES, 4);
            String lowerCaseCode = code.toLowerCase();
            String realKey = MD5Util.MD5Encode(lowerCaseCode + key, "utf-8");
            CacheUtils.put(realKey, lowerCaseCode, (long) 60);
            res = RandImageUtil.generate(code);
        } catch (Exception e) {
            log.error("获取验证码出错" + e.getMessage());
        }
        return res;
    }

    /**
     * 用户登出
     */
    @Log(module = ModuleEnum.LOGIN, type = "用户登出", desc = "用户登录请求")
    @ApiImplicitParam(name = "userId", value = "用户id", required = true)
    @ApiOperation(value = "登出")
    @GetMapping("/logout")
    public String logout() {
        StpUtil.logout();
        return ResultConstants.SUCCESS;
    }

    /**
     * 修改用户密码
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "修改密码", desc = "修改密码请求")
    @ApiOperation(value = "用户修改密码")
    @PutMapping("/updatePwd")
    public String updatePassword(@Validated @RequestBody UpdatePwdVO pwdVO) {
        String newPassword = pwdVO.getNewPassword();
        String password = pwdVO.getPassword();

        if (StringUtils.isEmpty(password) || StringUtils.isEmpty(newPassword)) {
            throw new SysException(SysErrorEnum.PARAM_VALID);
        }
        //新旧密码一样
        if (password.equals(newPassword)) {
            throw new UserManageException(UserManageErrorEnum.SAME_PASSWORD);
        }
        userManageService.updatePwd(password, pwdVO.getNewPassword());
        return ResultConstants.SUCCESS;
    }

    /**
     * 添加用户
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "添加用户", desc = "添加用户请求")
    @ApiOperation(value = "添加用户")
    @PostMapping("/add")
    public String addUser(@Validated @RequestBody AddUserVO addUserVO) {
        userManageService.addUser(addUserVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 修改用户
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "修改用户信息", desc = "修改用户信息")
    @ApiOperation(value = "修改用户")
    @PutMapping("/update")
    public String update(@Validated @RequestBody UpdateUserVO updateUserVO) {
        userManageService.updateUser(updateUserVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 用户列表
     */
    @ApiOperation(value = "用户列表")
    @GetMapping("/list/{current}/{pageSize}")
    public PageResultVO<SysUserVO> list(@PathVariable("current") Long current,
                                        @PathVariable("pageSize") Long pageSize,
                                        String account,
                                        String gender,
                                        String name,
                                        String phone,
                                        String status,
                                        String keyword,
                                        Integer org,
                                        String order,

                                        String column) {
        if (!StringUtils.isEmpty(keyword)) {
            name = keyword;
        }
        return userManageService.list(current, pageSize, account, gender, name, phone, status,
                ThreadLocalUtils.deal(org), order, column);

    }

    /**
     * 用户详情
     */
    @ApiOperation(value = "用户详情")
    @GetMapping("/detail/{id}")
    public AddUserVO detail(@PathVariable("id") Integer id) {
        return userManageService.detail(id);
    }

    /**
     * 删除用户
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "删除用户信息", desc = "删除用户信息")
    @ApiOperation(value = "删除用户")
    @DeleteMapping("/del/{id}")
    public String del(@PathVariable("id") Integer id) {
        userManageService.delete(id);

        return ResultConstants.SUCCESS;
    }

    /**
     * 重置密码
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "重置用户密码", desc = "重置用户密码")
    @ApiOperation(value = "重置用户密码")
    @PutMapping("/resetPwd")
    public String resetPassword(@Validated @RequestBody ResetPasswordVO resetPasswordVO) {
        userManageService.resetPassword(resetPasswordVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 设置用户状态
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "设置用户状态", desc = "设置用户状态")
    @ApiOperation(value = "设置用户状态")
    @PutMapping("/setUserStatus")
    public String resetPassword(@Validated @RequestBody UserStatusVO userStatusVO) {
        userManageService.setUserStatus(userStatusVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 获取用户菜单权限信息
     */
    @ApiOperation(value = "获取用户菜单权限信息")
    @GetMapping("/getUserData")
    public UserDataVO getUserData() {

        return userManageService.getUserData();
    }

    /**
     * 获取当前机构下的所有用户
     */
    @ApiOperation(value = "获取当前机构下的所有用户")
    @GetMapping("/getUserList/{orgId}")
    public List<UserListVO> getUseList(@PathVariable("orgId") Integer orgId) {
        return userManageService.getUseListByOrg(orgId);
    }


    /**
     * 获取指定机构下的所有用户
     */
    @ApiOperation(value = "获取指定机构下的所有用户")
    @GetMapping("/getUserByOrg/{id}")
    public List<UserListVO> getUseByOrg(@PathVariable("id") Integer id) {
        return userManageService.getUseByOrg(id);
    }

    /**
     * 获取所有用户
     */
    @ApiOperation(value = "获取所有用户")
    @GetMapping("/all")
    public List<UserListVO> all() {
        return userManageService.all();
    }

    /**
     * 获取库房所有用户
     */
    @ApiOperation(value = "获取库房所有用户")
    @GetMapping("/all/{stockId}")
    public List<UserListVO> getByStockId(@PathVariable("stockId") Integer stockId) {
        return userManageService.all(stockId);
    }


    /**
     * 获取用户详情
     */
    @ApiOperation(value = "获取当前用户详情")
    @GetMapping("/getUserInfo")
    public AddUserVO getUserInfo() {
        SysUser currUser = SysTokenUtil.getCurrUser();
        return userManageService.detail(currUser.getId());
    }

}

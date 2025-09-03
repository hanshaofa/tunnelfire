package com.lkt.tunnelFire.web.user.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.lkt.tunnelFire.common.satoken.SysTokenUtil;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.user.comm.SysUtils;
import com.lkt.tunnelFire.web.user.comm.UserManageErrorEnum;
import com.lkt.tunnelFire.web.user.constant.SysConstants;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.exception.UserManageException;
import com.lkt.tunnelFire.web.user.service.*;
import com.lkt.tunnelFire.web.user.vo.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import com.lkt.tunnelFire.web.user.entity.*;


@Service
public class UserManageServiceImpl implements UserManageService {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysRoleService sysRoleService;

    @Autowired
    private SysUserRoleService sysUserRoleService;

    @Autowired
    private SysRolePermissionService rolePermissionService;

    @Autowired
    private SysPermissionService permissionService;

    @Autowired
    private SysOrgService orgService;





    @Override
    public UserInfoVO login(String account, String password, String code, String key) {
        //处理不切换情况下换账号
        UserInfoVO currUserInfo = SysTokenUtil.getCurrUserInfo();
        //上一个账号先登出
        if (currUserInfo != null) {
            StpUtil.logout();
        }

        //查询用户信息
        SysUser sysUser = sysUserService.findUserByAccount(account);
        if (ObjectUtil.isEmpty(sysUser)) {
            throw new UserManageException(UserManageErrorEnum.USER_NOT_EXIST);
        }
        //账号锁定状态检查
        if (SysConstants.ACCOUNT_LOCKED.equals(sysUser.getIsLock())) {
            checkLockAndLockTime(sysUser);
        }

        //用户状态验证
        if (sysUser.getStatus().equals("2")) {
            throw new UserManageException(UserManageErrorEnum.USER_FREEZE_ERROR);
        }
        //用户查询成功  对比密码
        if (!StringUtils.equals(password, sysUser.getPassword())) {
            //记录错误次数，超过次数锁定账号
            saveErrorTimesAndLock(sysUser);
            throw new UserManageException(UserManageErrorEnum.USER_PASSWORD_VALID);
        }
        UserInfoVO userInfoVO = new UserInfoVO();
        sysUser.setPassword(null);
        userInfoVO.setSysUser(sysUser);

        //sa-token 登录
        boolean manager = sysUser.getManager();

        userInfoVO.setUpUserIds(getCurUserUpPermission(sysUser.getOrgId()));
        userInfoVO.setUserIds(getCurUserDataPermission(sysUser.getOrgId(), manager));
        //admin标记
        userInfoVO.setIsSuperManager(SysConstants.ADMIN.equals(sysUser.getAccount()));
        //管理员标记
        userInfoVO.setIsManager(manager);


        SysUtils.sysLogin(userInfoVO);

        return userInfoVO;
    }

    private void checkLockAndLockTime(SysUser sysUser) {
        Long lockTime = sysUser.getLockTime();
        DateTime nowDate = DateUtil.date();
        DateTime lockDate = DateUtil.date(lockTime);
        long between = DateUtil.between(nowDate, lockDate, DateUnit.MINUTE);
        //小于5分钟
        if (sysUser.getIsLock().equals(SysConstants.ACCOUNT_LOCKED) && between <= 5) {
            throw new UserManageException(UserManageErrorEnum.USER_ACCOUNT_LOCKED);
        } else {
            //解锁
            sysUser.setIsLock(SysConstants.ACCOUNT_UNLOCK);
            sysUser.setPwdErrorTimes(0);
            sysUser.setLockTime(null);
            sysUserService.updateById(sysUser);
        }
    }

    /**
     * 记录错误次数，超过次数锁定账号
     *
     * @param sysUser
     */
    private void saveErrorTimesAndLock(SysUser sysUser) {

        long now = System.currentTimeMillis();

        Integer pwdErrorTimes = sysUser.getPwdErrorTimes();
        Long lockTime = sysUser.getLockTime();
        //为null说明还没用过 ，直接初始化
        if (lockTime == null){
            sysUser.setPwdErrorTimes(1);
            sysUser.setIsLock(0);
            sysUser.setLockTime(now);
            sysUserService.updateById(sysUser);
            return;
        }

        long diff = now - sysUser.getLockTime();

        //两次错误时间大于 5 min 则重置
        if (diff > 5*60*1000){
            sysUser.setPwdErrorTimes(1);
            sysUser.setIsLock(0);
            sysUser.setLockTime(now);
            sysUserService.updateById(sysUser);
            return;
        }

        //用户已锁定并 在锁定时间内 直接返回
        if (sysUser.getIsLock().equals(SysConstants.ACCOUNT_LOCKED)){
            return;
        }

        //在原来的基础上加1
        int total = pwdErrorTimes + 1;
        sysUser.setPwdErrorTimes(total);

        //输入错误五次则锁定
        if (total >= 5) {
            sysUser.setIsLock(SysConstants.ACCOUNT_LOCKED);
        }
        sysUser.setLockTime(SysUtils.nowUnix());
        sysUserService.updateById(sysUser);
    }

    @Override
    public UserInfoVO reLogin(String account, String password) {
        //查询用户信息
        SysUser sysUser = sysUserService.findUserByAccount(account);
        if (ObjectUtil.isEmpty(sysUser)) {
            throw new UserManageException(UserManageErrorEnum.USER_NOT_EXIST);
        }
        //账号锁定状态检查
        if (SysConstants.ACCOUNT_LOCKED == sysUser.getIsLock()) {
            checkLockAndLockTime(sysUser);
        }

        if (!password.equals(sysUser.getPassword())) {
            //记录错误次数，超过次数锁定账号
            saveErrorTimesAndLock(sysUser);
            throw new UserManageException(UserManageErrorEnum.USER_PASSWORD_VALID);
        }
        UserInfoVO userInfoVO = new UserInfoVO();
        userInfoVO.setSysUser(sysUser);
        //sa-token 登录
        boolean manager = sysUser.getManager();

        userInfoVO.setUserIds(getCurUserDataPermission(sysUser.getOrgId(), manager));
        //admin标记
        userInfoVO.setIsSuperManager(SysConstants.ADMIN.equals(sysUser.getAccount()));
        //管理员标记
        userInfoVO.setIsManager(manager);
        userInfoVO.setUpUserIds(getCurUserUpPermission(sysUser.getOrgId()));

        SysUtils.sysLogin(userInfoVO);
        return userInfoVO;
    }

    /**
     * 修改用户密码
     *
     * @param pwd    旧密码
     * @param newPwd 新密码
     */
    @Override
    public void updatePwd(String pwd, String newPwd) {
        // 获取session
        SysUser currUser = SysTokenUtil.getCurrUser();
        //获取数据库
        Integer id = currUser.getId();
        SysUser user = sysUserService.getById(id);
        if (user == null) {
            throw new UserManageException(UserManageErrorEnum.USER_NOT_EXIST);
        }
        user.setPassword(newPwd);
        sysUserService.updateById(user);


    }

    /**
     * 添加系统用户
     *
     * @param addUserVO 添加系统用户
     */
    @Override
    public void addUser(AddUserVO addUserVO) {
        //保存用户
        String account = addUserVO.getAccount();
        //相同账号用户校验
        SysUser old = sysUserService.findUserByAccount(account);
        if (old != null) {
            throw new UserManageException(UserManageErrorEnum.SAME_ACCOUNT_ERROR);
        }
        SysUser sysUser = new SysUser();
        BeanUtils.copyProperties(addUserVO, sysUser);
        String birthday = addUserVO.getBirthday();
        if (StringUtils.isNotBlank(birthday)) {
            Date date = SysUtils.strToDate(birthday, "yyyy-MM-dd");
            sysUser.setBirthday(date);
        }
        //账号作为用户名称
        //sysUser.setName(addUserVO.getAccount());
        //保存账号信息
        sysUser.setStatus(SysConstants.USER_STATUS_NORMAL);
        //如果是创建下一级
        SysUser currUser = SysTokenUtil.getCurrUser();
        if (!currUser.getOrgId().equals(addUserVO.getOrgId())) {
            sysUser.setManager(true);
        }
        sysUserService.save(sysUser);
        //保存用户角色信息
        List<Integer> roleIds =
                addUserVO.getRoleIds();
        if (CollectionUtils.isEmpty(roleIds)) {
            return;
        }
        //保存用户信息
        sysUserRoleService.setUserRoles(sysUser.getId(), addUserVO.getRoleIds());

    }


    @Override
    public void updateUser(UpdateUserVO updateUserVO) {

        SysUser cur = sysUserService.getById(updateUserVO.getId());
        //保存用户
        String account = updateUserVO.getAccount();
        //相同账号用户校验

        SysUser old = sysUserService.findUserByAccount(account);
        if (old != null && !old.getId().equals(cur.getId())) {
            throw new UserManageException(UserManageErrorEnum.SAME_ACCOUNT_ERROR);
        }
        BeanUtils.copyProperties(updateUserVO, cur);

        if (ObjectUtil.isNotEmpty(updateUserVO.getBirthday())) {
            cur.setBirthday(SysUtils.strToDate(updateUserVO.getBirthday(), "yyyy-MM-dd"));
        }
        sysUserService.updateById(cur);
        //保存用户角色信息
        List<Integer> roleIds =
                updateUserVO.getRoleIds();
        if (CollectionUtils.isEmpty(roleIds)) {
            return;
        }
        //保存用户信息
        sysUserRoleService.setUserRoles(updateUserVO.getId(), updateUserVO.getRoleIds());

    }

    @Override
    public PageResultVO<SysUserVO> list(Long current, Long pageSize, String account, String gender, String name, String phone, String status, Integer org, String order, String column) {
        return null;
    }


    @Override
    public AddUserVO detail(Integer id) {
        AddUserVO addUserVO = new AddUserVO();
        SysUser user = sysUserService.getById(id);
        BeanUtils.copyProperties(user, addUserVO);
        Date birthday = user.getBirthday();
        if (birthday != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            addUserVO.setBirthday(simpleDateFormat.format(birthday));
        }
        List<SysUserRole> userRoles = sysUserRoleService.getUserRoles(id);
        List<Integer> ids = userRoles.parallelStream().map(SysUserRole::getRoleId).collect(Collectors.toList());
        addUserVO.setRoleIds(ids);


        List<SysRole> rolesByIds = sysRoleService.getRolesByIds(ids);
        if (!CollectionUtils.isEmpty(rolesByIds)) {
            List<String> roleNames = rolesByIds.parallelStream().map(SysRole::getName).collect(Collectors.toList());
            addUserVO.setUserRoles(roleNames);
        }
        addUserVO.setOrgName(orgService.nameById(user.getOrgId()));

        return addUserVO;
    }

    @Override
    public void delete(Integer id) {
        sysUserRoleService.rmUserRoles(id);
        sysUserService.removeById(id);
    }

    @Override
    public void resetPassword(ResetPasswordVO resetPasswordVO) {
        SysUser user = sysUserService.getById(resetPasswordVO.getId());
        if (user != null) {
            user.setPassword(resetPasswordVO.getPassword());
            sysUserService.updateById(user);
        }
    }

    @Override
    public void setUserStatus(UserStatusVO status) {
        SysUser user = sysUserService.getById(status.getId());
        if (user != null) {
            user.setStatus(status.getStatus());
            sysUserService.updateById(user);
        }
    }

    @Override
    public UserDataVO getUserData() {

        UserDataVO userDataVO = new UserDataVO();
        // SysUser currUser = SysTokenUtil.getCurrUser();

        //是否最后一级机构
        // userDataVO.setLastFlag(orgService.isLeaf(currUser.getOrgId()));
        userDataVO.setLastFlag(true);
        // userDataVO.setManagerFlag(currUser.getManager());
        userDataVO.setManagerFlag(true);


        //查询用户所有角色
        List<SysUserRole> userRoles = sysUserRoleService.getUserRoles(1);
        if (CollectionUtils.isEmpty(userRoles)) {
            return userDataVO;
        }
        List<Integer> roleIds = userRoles.parallelStream().map(SysUserRole::getRoleId).collect(Collectors.toList());
        //用户所有权限列表
        List<SysRolePermission> permissions = rolePermissionService.findByRoleIds(roleIds);
        if (CollectionUtils.isEmpty(permissions)) {
            return userDataVO;
        }
        List<Integer> mIds =
                permissions.parallelStream().map(SysRolePermission::getPermissionId).collect(Collectors.toList());
        List<SysPermission> all = permissionService.getPermissionSByIds(mIds);


        List<SysPermission> menuFilter =
                all.parallelStream().filter(m -> !"3".equals(m.getType())).collect(Collectors.toList());
        List<SysPermission> permissionFilter =
                all.parallelStream().filter(m -> "3".equals(m.getType())).collect(Collectors.toList());

        List<UserPermissionDataVO> ps = permissionFilter.parallelStream().map(m -> {
            UserPermissionDataVO userPermissionDataVO = new UserPermissionDataVO();
            BeanUtils.copyProperties(m, userPermissionDataVO);
            return userPermissionDataVO;
        }).collect(Collectors.toList());
        //设置权限列表
        userDataVO.setPermissions(ps);
        //设置菜单树
        List<MenuTreeVO> menuTree = null;
        try {
            menuTree = menuFilter.parallelStream().map(m -> {
                MenuTreeVO menuTreeVO = new MenuTreeVO();
                BeanUtils.copyProperties(m, menuTreeVO);
                return menuTreeVO;
            }).collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (!CollectionUtils.isEmpty(menuTree)) {
            //根节点
            List<MenuTreeVO> roots =
                    menuTree.parallelStream().filter(m -> m.getParentId() == null).collect(Collectors.toList());

            for (MenuTreeVO menuTreeVO : roots) {
                List<MenuTreeVO> children = permissionService.menuChildren(menuTreeVO, menuTree);

                if (!CollectionUtils.isEmpty(children)) {
                    List<MenuTreeVO> noNull =
                            children.parallelStream().filter(m -> m.getSortNo() == null).collect(Collectors.toList());
                    children.removeAll(noNull);
                    children.sort(Comparator.comparing(MenuTreeVO::getSortNo));
                    children.addAll(noNull);
                }

                menuTreeVO.setChildren(children);
            }
            List<MenuTreeVO> noNull =
                    roots.parallelStream().filter(m -> m.getSortNo() == null).collect(Collectors.toList());
            roots.removeAll(noNull);
            roots.sort(Comparator.comparing(MenuTreeVO::getSortNo));
            roots.addAll(noNull);
            userDataVO.setMenus(roots);
        }
        return userDataVO;
    }

    @Override
    public List<UserListVO> getUseListByOrg(Integer orgId) {
        List<UserListVO> list = new ArrayList<>();
        List<SysUser> users = sysUserService.list();
        //本级
        List<SysUser> userList =
                users.parallelStream().filter(m -> m.getOrgId().equals(orgId)).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(userList)) {
            List<UserListVO> ListVO = userList.parallelStream().map(m -> {
                UserListVO userListVO = new UserListVO();
                BeanUtils.copyProperties(m, userListVO);
                return userListVO;
            }).collect(Collectors.toList());
            list.addAll(ListVO);
        }

        List<SysOrg> orgs = orgService.list();
        cursor(orgId, orgs, list, users);

        return list;

    }

    @Override
    public List<UserListVO> getUseList(Integer orgId) {
        List<UserListVO> list = new ArrayList<>();
        List<SysOrg> orgs = orgService.list();
        List<SysUser> users = sysUserService.list();
        //本级
        List<SysUser> userList =
                users.parallelStream().filter(m -> m.getOrgId().equals(orgId)).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(userList)) {
            List<UserListVO> ListVO = userList.parallelStream().map(m -> {
                UserListVO userListVO = new UserListVO();
                BeanUtils.copyProperties(m, userListVO);
                return userListVO;
            }).collect(Collectors.toList());
            list.addAll(ListVO);
        }
        cursor(orgId, orgs, list, users);

        return list;
    }

    @Override
    public List<UserListVO> getUseByOrg(Integer id) {
        List<SysUser> users = sysUserService.list();
        //本级
        List<SysUser> userList =
                users.parallelStream().filter(m -> m.getOrgId().equals(id)).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(userList)) {
            return new ArrayList<>();
        }
        return userList.parallelStream().map(m -> {
            UserListVO userListVO = new UserListVO();
            BeanUtils.copyProperties(m, userListVO);
            return userListVO;
        }).collect(Collectors.toList());
    }

    @Override
    public List<UserListVO> all() {
        List<SysUser> users = sysUserService.list();

        return users.parallelStream().map(m -> {
            UserListVO userListVO = new UserListVO();
            BeanUtils.copyProperties(m, userListVO);
            return userListVO;
        }).collect(Collectors.toList());
    }

    @Override
    public List<UserListVO> all(Integer stockId) {
        List<UserListVO> userListVOS = new ArrayList<>();

        List<SysUser> list = sysUserService.list();
        if (CollectionUtils.isEmpty(list)) {
            return userListVOS;
        }
        return list.parallelStream().map(m -> {
            UserListVO userListVO = new UserListVO();
            BeanUtils.copyProperties(m, userListVO);
            return userListVO;
        }).collect(Collectors.toList());
    }


    public void cursor(Integer parentId, List<SysOrg> all, List<UserListVO> list, List<SysUser> users) {
        //查找下一级
        List<SysOrg> collect =
                all.parallelStream().filter(m -> parentId.equals(m.getParentId())).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(collect)) {
            return;
        }
        for (SysOrg org : collect) {
            //查找本级人员
            List<SysUser> userList =
                    users.parallelStream().filter(m -> m.getOrgId().equals(org.getId())).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(userList)) {
                continue;
            }
            List<UserListVO> ListVO = userList.parallelStream().map(m -> {
                UserListVO userListVO = new UserListVO();
                BeanUtils.copyProperties(m, userListVO);
                return userListVO;
            }).collect(Collectors.toList());

            list.addAll(ListVO);
            cursor(org.getId(), all, list, users);

        }

    }

    public List<Integer> getCurUserDataPermission(Integer orgId, Boolean isManager) {


        List<UserListVO> users;
        if (isManager) {
            //获取当前机构以及下级机构所有人员
            users = getUseList(orgId);
            if (CollectionUtils.isEmpty(users)) {
                return new ArrayList<>();
            }
        } else {
            //获取当前机构下人员
            users = getUseByOrg(orgId);
        }
        List<Integer> ids = users.parallelStream().map(UserListVO::getId).collect(Collectors.toList());
        return ids;
    }


    public List<Integer> getCurUserUpPermission(Integer orgId) {
        List<Integer> re = new ArrayList<>();
        SysOrg byId = orgService.getById(orgId);
        if (byId != null) {
            cursorUp(byId.getParentId(), re);
        }

        if (!CollectionUtils.isEmpty(re)) {
            List<SysUser> sysUsers = sysUserService.getUserListByOrgS(re);
            if (CollectionUtils.isEmpty(sysUsers)) {
                return null;
            }
            List<Integer> collect = sysUsers.parallelStream().map(SysUser::getId).collect(Collectors.toList());
            return collect;
        }

        return null;
    }

    private void cursorUp(Integer parentId, List<Integer> ids) {
        SysOrg byId = orgService.getById(parentId);
        if (byId == null) {
            return;
        }
        ids.add(byId.getId());
        cursorUp(byId.getParentId(), ids);
    }
}

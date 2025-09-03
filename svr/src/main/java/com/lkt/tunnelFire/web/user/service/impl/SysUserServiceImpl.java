package com.lkt.tunnelFire.web.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.mapper.SysUserMapper;
import com.lkt.tunnelFire.web.user.service.SysUserService;
import com.lkt.tunnelFire.web.user.vo.UserListVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 系统用户表 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-04-25
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    public SysUser findUserByAccount(String account) {
      return this.baseMapper.findUserByAccount(account);
    }

    @Override
    public String findUserNameById(Integer id) {
        SysUser byId = this.getById(id);
        if(byId!=null){
            return byId.getName();
        }
        return null;
    }

    @Override
    public SysUser findUserByName(String name) {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysUser::getName,name);
        return this.getOne(queryWrapper);
    }

    @Override
    public List<SysUser> getUserListByOrgS(List<Integer> orgIds) {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SysUser::getOrgId,orgIds);
        return list(queryWrapper);
    }

    @Override
    public List<UserListVO> getUserListByOrg(Integer orgId) {
        List<UserListVO> list = new ArrayList<>();
        List<SysOrg> orgs = this.baseMapper.getAllOrg();
        List<SysUser> users = this.baseMapper.getAllUser();
        //本级
        List<SysUser> userList = users.parallelStream().filter(m -> m.getOrgId().equals(orgId)).collect(Collectors.toList());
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
    public void cursor(Integer parentId, List<SysOrg> all, List<UserListVO> list, List<SysUser> users) {
        //查找下一级

        if(parentId==null){
            return;
        }
        List<SysOrg> collect = all.parallelStream().filter(m -> parentId.equals(m.getParentId())).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(collect)) {
            return;
        }
        for (SysOrg org : collect) {
            //查找本级人员
            List<SysUser> userList = users.parallelStream().filter(m -> m.getOrgId().equals(org.getId())).collect(Collectors.toList());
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
    public List<Integer> getCurUseList(Integer orgId) {
        List<Integer> list = new ArrayList<>();
        List<SysUser> users = this.baseMapper.getUsersByOrg(orgId);
        //本级
        List<SysUser> userList = users.parallelStream().filter(m -> m.getOrgId().equals(orgId)).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(userList)) {
            List<Integer> ids = userList.parallelStream().map(SysUser::getId).collect(Collectors.toList());
            return ids;
        }
        return list;
    }
}

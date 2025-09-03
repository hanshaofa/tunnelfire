package com.lkt.tunnelFire.web.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.common.satoken.SysTokenUtil;
import com.lkt.tunnelFire.web.user.comm.OrgExcEnum;
import com.lkt.tunnelFire.web.user.entity.SysOrg;
import com.lkt.tunnelFire.web.user.entity.SysUser;
import com.lkt.tunnelFire.web.user.mapper.SysOrgMapper;
import com.lkt.tunnelFire.web.user.service.SysOrgService;
import com.lkt.tunnelFire.web.user.service.SysUserService;
import com.lkt.tunnelFire.web.user.vo.OrgDataVO;
import com.lkt.tunnelFire.web.user.vo.OrgInfoVO;
import com.lkt.tunnelFire.web.user.vo.OrgTreeVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 系统机构表 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-09
 */
@Service
public class SysOrgServiceImpl extends ServiceImpl<SysOrgMapper, SysOrg> implements SysOrgService {


    @Autowired
    private SysUserService sysUserService;

    @Override
    public void addOrg(OrgInfoVO orgInfoVO) {
        //校验不出现同名的机构

        if (orgInfoVO.getParentId() == null) {
            orgInfoVO.setParentId(1);
        }


        String name = orgInfoVO.getName();
        SysOrg curOrg = findOrgByName(name);
        if (curOrg != null) {
            throw new BizException(OrgExcEnum.SAME_ORG_EXIST.getWrapper());
        }
        SysOrg sysOrg = new SysOrg();
        BeanUtils.copyProperties(orgInfoVO, sysOrg);
        this.save(sysOrg);


    }

    @Override
    public void updateOrg(OrgInfoVO orgInfoVO) {
        Integer id = orgInfoVO.getId();
        String name = orgInfoVO.getName();
        SysOrg cur = this.getById(id);
        if (cur != null) {
            SysOrg orgByName = findOrgByName(name);
            if (orgByName != null && !orgByName.getId().equals(id)) {
                throw new BizException(OrgExcEnum.SAME_ORG_EXIST.getWrapper());
            }
            BeanUtils.copyProperties(orgInfoVO, cur);
            this.updateById(cur);

        }
    }

    @Override
    public SysOrg findOrgByName(String name) {
        QueryWrapper<SysOrg> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysOrg::getName, name);
        SysOrg one = this.getOne(queryWrapper);
        return one;
    }

    @Override
    public void deleteOrg(Integer id) {
        //存在下级机构不允许删除
        List<SysOrg> nextOrgById = findNextOrgById(id);
        if (!CollectionUtils.isEmpty(nextOrgById)) {
            throw new BizException(OrgExcEnum.ORG_CHILDREN_NOT_NULL.getWrapper());
        }
        this.removeById(id);


    }

    @Override
    public List<SysOrg> findNextOrgById(Integer id) {
        QueryWrapper<SysOrg> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysOrg::getParentId, id);
        List<SysOrg> list = this.list(queryWrapper);
        return list;
    }

    @Override
    public OrgInfoVO orgDetail(Integer id) {

        OrgInfoVO orgInfoVO = new OrgInfoVO();
        SysOrg byId = this.baseMapper.getOrgDetail(id);
        if (byId != null) {
            BeanUtils.copyProperties(byId, orgInfoVO);
        }
        return orgInfoVO;
    }

    @Override
    public OrgDataVO orgList() {
        OrgDataVO orgDataVO = new OrgDataVO();

        List<OrgTreeVO> treeVOS = new ArrayList<>();
        List<Integer> ids;

        orgDataVO.setOrgTree(treeVOS);
        List<SysOrg> all = this.list();
        if (CollectionUtils.isEmpty(all)) {
            return orgDataVO;
        }
        ids = all.parallelStream().map(SysOrg::getId).collect(Collectors.toList());
        orgDataVO.setIds(ids);
        List<OrgTreeVO> tree = all.parallelStream().map(m -> {
            OrgTreeVO orgTreeVO = new OrgTreeVO();
            BeanUtils.copyProperties(m, orgTreeVO);
            orgTreeVO.setValue(m.getId());
            orgTreeVO.setKey(m.getId());
            orgTreeVO.setTitle(m.getName());
            return orgTreeVO;
        }).collect(Collectors.toList());

        SysUser currUser = sysUserService.getById(1);
        Integer orgId = currUser.getOrgId();
        //所有根节点
        List<OrgTreeVO> roots = tree.parallelStream().filter(m -> m.getId().equals(orgId)).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(roots)) {
            return orgDataVO;
        }
        for (OrgTreeVO org : roots) {
            org.setChildren(orgChildren(org, tree));
        }

        orgDataVO.setOrgTree(roots);
        return orgDataVO;
    }

    @Override
    public OrgDataVO orgAllList() {
        OrgDataVO orgDataVO = new OrgDataVO();

        List<OrgTreeVO> treeVOS = new ArrayList<>();
        List<Integer> ids;

        orgDataVO.setOrgTree(treeVOS);
        List<SysOrg> all = this.getBaseMapper().getAllOrgEntity();
        if (CollectionUtils.isEmpty(all)) {
            return orgDataVO;
        }
        ids = all.parallelStream().map(SysOrg::getId).collect(Collectors.toList());
        orgDataVO.setIds(ids);
        List<OrgTreeVO> tree = all.parallelStream().map(m -> {
            OrgTreeVO orgTreeVO = new OrgTreeVO();
            BeanUtils.copyProperties(m, orgTreeVO);
            orgTreeVO.setValue(m.getId());
            orgTreeVO.setKey(m.getId());
            orgTreeVO.setTitle(m.getName());
            return orgTreeVO;
        }).collect(Collectors.toList());


        Integer orgId = 1;
        //所有根节点
        List<OrgTreeVO> roots = tree.parallelStream().filter(m -> m.getId().equals(orgId)).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(roots)) {
            return orgDataVO;
        }
        for (OrgTreeVO org : roots) {
            org.setChildren(orgChildren(org, tree));
        }

        orgDataVO.setOrgTree(roots);
        return orgDataVO;
    }

    @Override
    public List<OrgTreeVO> searchList(String name) {
        QueryWrapper<SysOrg> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().like(SysOrg::getName, name);
        List<SysOrg> all = this.list(queryWrapper);
        if (CollectionUtils.isEmpty(all)) {
            return new ArrayList<>();
        }
        List<OrgTreeVO> collect = all.parallelStream().map(m -> {
            OrgTreeVO orgTreeVO = new OrgTreeVO();
            BeanUtils.copyProperties(m, orgTreeVO);
            orgTreeVO.setTitle(m.getName());
            orgTreeVO.setKey(m.getId());
            orgTreeVO.setValue(m.getId());
            return orgTreeVO;
        }).collect(Collectors.toList());


        return collect;
    }

    @Override
    public String nameById(Integer id) {
        SysOrg byId = this.getById(id);
        if (byId != null) {
            return byId.getName();
        }
        return "";
    }

    @Override
    public List<OrgInfoVO> getCurAndNext() {

        List<OrgInfoVO> list = new ArrayList<>();

        SysUser currUser = sysUserService.getById(1);
        SysOrg curOrg = this.getById(currUser.getOrgId());
        OrgInfoVO curOrgVO = new OrgInfoVO();
        list.add(curOrgVO);
        if(curOrg!=null) {
            BeanUtils.copyProperties(curOrg, curOrgVO);
        }

        List<SysOrg> nextOrgById = findNextOrgById(currUser.getOrgId());
        if (CollectionUtils.isEmpty(nextOrgById)) {
            return list;
        }
        List<OrgInfoVO> orgInfoVOList = nextOrgById.parallelStream().map(m -> {
            OrgInfoVO infoVO = new OrgInfoVO();
            BeanUtils.copyProperties(m, infoVO);
            return infoVO;
        }).collect(Collectors.toList());
        list.addAll(orgInfoVOList);
        return list;
    }



    @Override
    public List<SysOrg> getCurAndNextAll(Integer ordId) {
        List<SysOrg> orgInfoVOList = new ArrayList<>();
        SysOrg curOrg = this.getById(ordId);
        if (curOrg == null) {
            return null;
        }
        orgInfoVOList.add(curOrg);
        List<SysOrg> next = new ArrayList<>();
        getOrgNext(curOrg.getId(),next);
        orgInfoVOList.addAll(next);
        return orgInfoVOList;
    }

    private void getOrgNext(Integer parentId, List<SysOrg> list) {
        List<SysOrg> levels = getByParentId(parentId);
        if (!CollectionUtils.isEmpty(levels)) {
            for (SysOrg org : levels) {
                list.add(org);
                getOrgNext(org.getId(),list);
            }
        }
    }

    @Override
    public List<OrgInfoVO> getAllOrg() {
        return this.getBaseMapper().getAllOrgInfo();
    }

    @Override
    public String userOrg(Integer userId) {
        SysUser byId = sysUserService.getById(userId);
        if (byId != null) {
            SysOrg org = this.getById(byId.getOrgId());
            if (org != null) {
                return org.getName();
            }
        }


        return "";
    }

    @Override
    public Boolean isLeaf(Integer orgId) {
        QueryWrapper<SysOrg> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysOrg::getParentId, orgId);
        List<SysOrg> list = this.list(queryWrapper);
        return CollectionUtils.isEmpty(list);
    }

    @Override
    public List<SysOrg> getByParentId(Integer parentId) {
        QueryWrapper<SysOrg> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SysOrg::getParentId, parentId);
        return this.list(queryWrapper);
    }

    private List<OrgTreeVO> orgChildren(OrgTreeVO parent, List<OrgTreeVO> all) {

        List<OrgTreeVO> children =
                all.parallelStream().filter(
                        m -> parent.getId().equals(m.getParentId())
                ).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(children)) {
            return null;
        } else {
            List<OrgTreeVO> childrenList = parent.getChildren();
            for (OrgTreeVO p : children) {
                if (childrenList == null) {
                    childrenList = new ArrayList<>();
                    parent.setChildren(childrenList);
                }
                childrenList.add(p);
                orgChildren(p, all);
            }
        }

        return children;
    }

}

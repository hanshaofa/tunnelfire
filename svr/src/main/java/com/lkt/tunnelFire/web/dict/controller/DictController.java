package com.lkt.tunnelFire.web.dict.controller;

import com.lkt.tunnelFire.common.cache.CacheManager;
import com.lkt.tunnelFire.common.constant.ResultConstants;
import com.lkt.tunnelFire.web.common.vo.PageResultVO;
import com.lkt.tunnelFire.web.dict.entity.SysDict;
import com.lkt.tunnelFire.web.dict.entity.SysDictItem;
import com.lkt.tunnelFire.web.dict.service.SysDictItemService;
import com.lkt.tunnelFire.web.dict.service.SysDictService;
import com.lkt.tunnelFire.web.dict.vo.*;
import com.lkt.tunnelFire.web.syslog.annotation.Log;
import com.lkt.tunnelFire.web.syslog.enums.ModuleEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * 数据字典管理
 *
 * @author 肖强
 * 2022年4月29日
 */
@Slf4j
@Api(tags = "数据字典管理")
@Validated
@RequestMapping("/dict")
@RestController
public class DictController {


    @Autowired
    private SysDictService sysDictService;

    @Autowired
    private SysDictItemService sysDictItemService;


    @ApiOperation(value = "分页查询数据字典", notes = "code/name模糊查询")
    @GetMapping("/list/{current}/{pageSize}")
    public PageResultVO<SysDict> pageList(@PathVariable("current") Long current,
                                          @PathVariable("pageSize") Long pageSize,
                                          String name,
                                          String code,
                                          String keyword,
                                          String order,
                                          String column) {
        PageResultVO<SysDict> sysDictPageResultVO = sysDictService.queryDictList(name, code, keyword, current,
                pageSize, order, column);
        return sysDictPageResultVO;
    }

    /**
     * 新建数据字典
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "新建数据字典", desc = "新建数据字典")
    @ApiOperation(value = "新增数据字典")
    @PostMapping("/save")
    public String save(@Validated @RequestBody DictInfoSaveVO dictInfoVO) {

        sysDictService.saveDit(dictInfoVO);
        return ResultConstants.SUCCESS;
    }

    @Log(module = ModuleEnum.SYS_SETTING, type = "修改数据字典", desc = "修改数据字典")
    @ApiOperation(value = "编辑数据字典", notes = "修改数据字典信息")
    @PutMapping("/update")
    public String update(@RequestBody DictInfoUpdateVO updateVO) {
        sysDictService.updateDit(updateVO);
        return ResultConstants.SUCCESS;
    }

    @Log(module = ModuleEnum.SYS_SETTING, type = "删除数据字典", desc = "删除数据字典")
    @ApiOperation(value = "主键删除数据字典 deleteDictById")
    @DeleteMapping("/del/{id}")
    public String deleteDictById(@PathVariable("id") Integer id) {
        sysDictService.deleteDit(id);
        return ResultConstants.SUCCESS;
    }


    @ApiOperation(value = "查询数据字典详情")
    @GetMapping("/detail/{id}")
    public SysDict deleteBatchDictById(@PathVariable Integer id) {

        return sysDictService.dictDetail(id);
    }


    /**
     * 新增字典项
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "新增数据字典项", desc = "新增数据字典项")
    @ApiOperation(value = "新增数据字典项")
    @PostMapping("/saveItem")
    public String saveDictItem(@Validated @RequestBody DictItemInsetVO dictItemInsetVo) {
        sysDictItemService.addDictItem(dictItemInsetVo);
        return ResultConstants.SUCCESS;
    }

    /**
     * 字典项详情
     */
    @ApiOperation(value = "字典项详情查询", notes = "id必传")
    @GetMapping("/itemDetail/{id}")
    public DictItemDetailVO itemDetail(@PathVariable("id") Integer id) {
        DictItemDetailVO dictItemDetailVO = new DictItemDetailVO();

        SysDictItem byId = sysDictItemService.getById(id);
        if (byId != null) {
            BeanUtils.copyProperties(byId, dictItemDetailVO);


        }

        return dictItemDetailVO;
    }


    /**
     * 字典项修改
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "修改数据字典项", desc = "修改数据字典项")
    @ApiOperation(value = "字典项修改")
    @PutMapping("/itemUpdate")
    public String deleteDictItemById(@Validated @RequestBody DictItemDetailVO detailVO) {
        sysDictItemService.updateDictItem(detailVO);
        return ResultConstants.SUCCESS;
    }

    /**
     * 字典项删除
     */
    @Log(module = ModuleEnum.SYS_SETTING, type = "删除数据字典项", desc = "删除数据字典项")
    @ApiOperation(value = "字典项删除")
    @DeleteMapping("/itemDel/{id}")
    public String itemDel(@PathVariable("id") Integer id) {
        sysDictItemService.deleteById(id);
        return ResultConstants.SUCCESS;
    }


    /**
     * 根据 dictId 查询所有字典项
     */
    @ApiOperation(value = "根据 dictId 查询所有字典项")
    @GetMapping("/itemList/{dictId}/{current}/{pageSize}")
    public PageResultVO<SysDictItem> getItemListByDictId(@PathVariable("dictId") Integer dictId,
                                                         @PathVariable("current") Long current,
                                                         @PathVariable("pageSize") Long pageSize,
                                                         String text,
                                                         String status,
                                                         String order,
                                                         String column) {
        return sysDictItemService.findSysItemList(dictId, text, status, current, pageSize, order, column);
    }

    /**
     * 刷新字典缓存
     */
    @ApiOperation(value = "刷新字典缓存")
    @GetMapping("/refresh")
    public String refresh() {
        CacheManager.refreshDictCache();
        return ResultConstants.SUCCESS;
    }

    /**
     * 获取所有字典项
     */
    @ApiOperation(value = "获取所有字典项")
    @GetMapping("/all")
    public Map<String, List<DictItemVO>> all() {
        Map<String, List<DictItemVO>> stringListMap = sysDictItemService.allDict();
        return stringListMap;

    }

    /**
     * 查询所有数据字典类型
     */
    @ApiOperation(value = "查询所有数据字典类型")
    @GetMapping("/types")
    public List<DictInfoUpdateVO> allDictType() {
        return sysDictItemService.allDictType();
    }

    /**
     * 查询所有数据字典项通过字典id
     */
    @ApiOperation(value = "查询所有数据字典项通过字典id")
    @GetMapping("/dictItem/{id}")
    public List<DictItemVO> allItemByType(@PathVariable("id") Integer id) {
        return sysDictItemService.allItemById(id);
    }

    /**
     * 查询所有数据字典项通过字典id
     */
    @ApiOperation(value = "查询所有数据字典项 通过字典编码 code")
    @GetMapping("/dictItemByCode/{code}")
    public List<DictItemVO> allItemByCode(@PathVariable("code") String code) {
        return sysDictItemService.allItemByCode(code);
    }
}

package com.lkt.tunnelFire.common.mybatisplus;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.parser.JsqlParserSupport;
import com.baomidou.mybatisplus.extension.plugins.inner.InnerInterceptor;
import com.lkt.tunnelFire.common.utils.ThreadLocalUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.MappedStatement;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public class DataScopeInterceptor extends JsqlParserSupport implements InnerInterceptor {

    private static final List<String> exclusionQuery = new ArrayList<>();


    private static final List<String> orgQuery = new ArrayList<>();

    static {
        orgQuery.add("deviceBaseList");
        orgQuery.add("deviceBaseListExport");
        orgQuery.add("spareDeviceList");
        orgQuery.add("spareExDeviceList");
        orgQuery.add("searchSpareDeviceInfo");
        orgQuery.add("searchSpareDeviceInfoExport");
        orgQuery.add("getTestSpareList");
        orgQuery.add("getTestSpareExportList");
        orgQuery.add("spareScheduleList");
        orgQuery.add("storageSafety");
        orgQuery.add("getStorageByList");
        orgQuery.add("getLifeWarning");
        orgQuery.add("getLifeWarningExport");
        orgQuery.add("globalQuestions");
        orgQuery.add("exportQuestions");
        orgQuery.add("globalContingencyList");
        orgQuery.add("globalContingencyListExport");
        orgQuery.add("globalContingencyList");
        orgQuery.add("getDeviceDocumentList");
        orgQuery.add("getDevicePapersList");
        orgQuery.add("globalDeviceFault");
        orgQuery.add("globalDeviceFaultExport");

        orgQuery.add("getInstrumentGlobalList");
        orgQuery.add("getInstrumentExportList");

        orgQuery.add("globalQuestions");
        orgQuery.add("exportQuestions");

        orgQuery.add("getSoftwareGlobalList");
        orgQuery.add("getSoftwareListExport");

        orgQuery.add("getSoftwareUpdateGlobalList");
        orgQuery.add("getSoftwareUpdateExportList");

        orgQuery.add("getSoftwareUpdateGlobalList");
        orgQuery.add("getSoftwareUpdateExportList");

        orgQuery.add("spareScheduleList");
        orgQuery.add("getTestSpareList");
        orgQuery.add("getTestSpareExportList");
        orgQuery.add("stockList");
        orgQuery.add("stockListExport");

        orgQuery.add("getSpareListByUnitAndModel");
        orgQuery.add("deviceBaseListAll");



    }

    static {
        exclusionQuery.add("searchSpareDeviceInfo");
        exclusionQuery.add("getAllOrgInfo");
        exclusionQuery.add("getAllStock");
        exclusionQuery.add("maxId");
        exclusionQuery.add("getAllUser");
        exclusionQuery.add("getAllOrg");
        exclusionQuery.add("getSparesByUserId");
        exclusionQuery.add("getCommonSpares");
        exclusionQuery.add("getSpareApplication");
        exclusionQuery.add("getSparesByUnitAndModel");
        exclusionQuery.add("globalDeviceFault");

        exclusionQuery.add("globalContingencyList");
        exclusionQuery.add("globalQuestions");
        exclusionQuery.add("getInstrumentGlobalList");

        exclusionQuery.add("spareAllotInList");
        exclusionQuery.add("spareBorrowInList");
        exclusionQuery.add("allSpareLifeWarning");

        exclusionQuery.add("getAllExperienceSpareDevice");
        exclusionQuery.add("getSpareGlobalListByUnitAndModel");

        exclusionQuery.add("deviceQuestionDetail");
        exclusionQuery.add("questionComment");
        exclusionQuery.add("detailInstrument");

        exclusionQuery.add("evaluationList");
        exclusionQuery.add("evaluationListByCreateTime");


        exclusionQuery.add("detailFault");
        exclusionQuery.add("detailPlan");

        exclusionQuery.add("getInstrumentListByExperience");
        exclusionQuery.add("allDeviceList");
        exclusionQuery.add("getSoftwareGlobalList");

        exclusionQuery.add("detailSoftware");
        exclusionQuery.add("softwareVersionList");
        exclusionQuery.add("selectDeviceAllotByIds");

        exclusionQuery.add("listScanCodeGlobalById");
        exclusionQuery.add("getByBorrowId");
        exclusionQuery.add("listSpareBorrowStatics");

        exclusionQuery.add("listByBorrowIdMapper");
        exclusionQuery.add("listBySpareIdsMapper");
        exclusionQuery.add("selectDeviceByIds");
        exclusionQuery.add("getSpareListByUnitAndModel");
        exclusionQuery.add("exportQuestions");
        exclusionQuery.add("getInstrumentExportList");

        exclusionQuery.add("getDeviceDocumentByUrl");

        exclusionQuery.add("getDeviceDocumentList");
        exclusionQuery.add("getDevicePapersList");
        exclusionQuery.add("getSoftwareListExport");
        exclusionQuery.add("getSoftwareUpdateGlobalList");
        exclusionQuery.add("getSoftwareUpdateExportList");
        exclusionQuery.add("globalDeviceFaultExport");
        exclusionQuery.add("globalContingencyListExport");
        exclusionQuery.add("pageAllotInDevice");
        exclusionQuery.add("pageBorrowInDevice");
        exclusionQuery.add("pageAllotInDeviceExport");
        exclusionQuery.add("pageBorrowInDeviceExport");
        exclusionQuery.add("getAllOrgEntity");
        exclusionQuery.add("getOrgDetail");
        exclusionQuery.add("getUsersByOrg");
        exclusionQuery.add("getGlobalSpareBaseByModel");

        //getGlobalSpareBaseById
        exclusionQuery.add("getGlobalSpareBaseById");
        //findUserByAccount
        exclusionQuery.add("findUserByAccount");
        //调拨借用操作页面查询全部备件
        exclusionQuery.add("pageAllSpare");
        exclusionQuery.add("getByPaperId");
        //查询本单位外所有备件列表
        exclusionQuery.add("spareDeviceListOthers");
        //查询借出备件
        exclusionQuery.add("pageLendOutDevice");
        exclusionQuery.add("getBorrowList");
        exclusionQuery.add("listByBorrowIds");
        exclusionQuery.add("getBorrowSpareListByIds");
        exclusionQuery.add("getSystemByDeviceIdAndName");

        exclusionQuery.add("getSystemByDeviceId");

        exclusionQuery.add("selectByDeviceName");

        exclusionQuery.add("getUnitByName");

        exclusionQuery.add("getUnitBySystemId");

        exclusionQuery.add("getSystemByDeviceIdAndNameLike");

        exclusionQuery.add("getUnitByNameLike");

        exclusionQuery.add("deviceBaseListAll");
        exclusionQuery.add("deviceBaseListExport");

        exclusionQuery.add("BusinessWarningRefMapper");
        exclusionQuery.add("listAllotBorrowUnReads");
        exclusionQuery.add("systemSituation");

        exclusionQuery.add("unitUsedCount");


        exclusionQuery.add("getAllotBySpareId");

        exclusionQuery.add("getTestBySpareId");
        exclusionQuery.add("listBySpareId");


    }

//    @Override
//    public void beforeQuery(Executor executor, MappedStatement ms, Object parameter, RowBounds rowBounds,
//                            ResultHandler resultHandler, BoundSql boundSql) {
//        PluginUtils.MPBoundSql mpBs = PluginUtils.mpBoundSql(boundSql);
//        String originalSql = boundSql.getSql();
//        String id = ms.getId();
//        //
//        originalSql = genOrgFilter(id,originalSql);
//        mpBs.sql(originalSql);
//
//        UserInfoVO currUserInfo = SysTokenUtil.getCurrUserInfo();
//
//
//
//        List<String> e = exclusionQuery.parallelStream().filter(id::contains).collect(Collectors.toList());
//        if(CollectionUtils.isNotEmpty(e)){
//            return;
//        }
//
//        //超级管理员
//        if (currUserInfo == null || currUserInfo.getIsSuperManager()) {
//            mpBs.sql(originalSql);
//            return;
//        }
//        //放開系統配置和文件
//        if (originalSql.contains("sys_file") || originalSql.contains("sys_config")) {
//            mpBs.sql(originalSql);
//            return;
//        }
//        //放过个人中心查询
//        if (originalSql.contains("FROM sys_user WHERE id=?  AND is_del=0")) {
//            mpBs.sql(originalSql);
//            return;
//        }
//        //放过角色列表查询
//        if (originalSql.contains("FROM sys_role") && originalSql.contains("AND (id IN")) {
//            mpBs.sql(originalSql);
//            return;
//        }
//        if (originalSql.contains("FROM sys_dict") || originalSql.contains("FROM sys_dict_item")
//                || originalSql.contains("sys_dict_tree")) {
//            mpBs.sql(originalSql);
//            return;
//        }
//        //货架货位放过
//        if(id.contains("StockRacksLocationMapper.selectById")
//                ||id.contains("StockRacksInfoMapper.selectById")
//                ||id.contains("StockInfoMapper.selectById")||id.contains("DeviceBaseInfoMapper.selectById")
//        ||id.contains("SpareUnitMapper.selectById")||id.contains("DeviceSystemMapper.selectById")
//                ||id.contains("SpareBaseInfoMapper.selectById")||id.contains("SpareDeviceInfoMapper.selectByMap")
//                ||
//        id.contains("SysUserMapper.selectById")||id.contains("SysOrgMapper.selectById")){
//            mpBs.sql(originalSql);
//            return;
//        }
//        //系统配置表可以全部查询
//        if (originalSql.contains("FROM sys_permission") || originalSql.contains("FROM sys_user_role") || originalSql.contains("FROM sys_role_permission")
//                || originalSql.contains("FROM sys_org")) {
//            List<Integer> userIds = currUserInfo.getUserIds();
//            List<Integer> upUserIds = currUserInfo.getUpUserIds();
//            List<Integer> list = new ArrayList<>();
//            if (userIds != null) {
//                list.addAll(userIds);
//            }
//            if (upUserIds != null) {
//                list.addAll(upUserIds);
//            }
//            if (list.size() > 0) {
//                originalSql = String.format("SELECT * FROM (%s) t WHERE t.create_by in " + genWhere(list), originalSql);
//            }
//            mpBs.sql(originalSql);
//            //            log.info(originalSql);
//            return;
//        }
//
//        //普通表查询
//        List<Integer> userIds = currUserInfo.getUserIds();
//        originalSql = String.format("SELECT * FROM (%s) t WHERE t.create_by in " + genWhere(userIds), originalSql);
//        //        log.info(originalSql);
//        mpBs.sql(originalSql);
//
//    }

    @Override
    public boolean willDoUpdate(Executor executor, MappedStatement ms, Object parameter) {

        return true;
    }

//    @Override
//    public void beforePrepare(StatementHandler sh, Connection connection, Integer transactionTimeout) {
//        PluginUtils.MPStatementHandler mpSh = PluginUtils.mpStatementHandler(sh);
//        MappedStatement ms = mpSh.mappedStatement();
//        SqlCommandType sct = ms.getSqlCommandType();
//        String id = ms.getId();
//        PluginUtils.MPBoundSql mpBs = mpSh.mPBoundSql();
//        //增删改调用 JSqlParser工具修改sql后执行
//        //        if (sct == SqlCommandType.INSERT || sct == SqlCommandType.UPDATE || sct == SqlCommandType.DELETE) {
//        //
//        //            String sql = mpBs.sql();
//        //            mpBs.parameterObject()
//        //            mpBs.sql(parserMulti(sql, null));
//        //        }
//
//        if (StringUtils.isNotBlank(id)) {
//            log.info("beforeUpdate  id {} ", id);
//            if (id.contains("SpareDeviceInfoMapper.updateById")) {
//                Map<Object, Object> para = (Map) mpBs.parameterObject();
//                if (para.size() == 1) {
//                    return;
//                }
//                Object o = para.get("param1");
//                if (o == null) {
//                    return;
//                }
//                SpareDeviceInfo param = (SpareDeviceInfo) o;
//                SpareLifeWarningService warningService = SpringUtil.getBean(SpareLifeWarningService.class);
//                SpareDeviceInfoService deviceInfoService = SpringUtil.getBean(SpareDeviceInfoService.class);
//                Integer id1 = param.getId();
//                SpareDeviceInfo old = deviceInfoService.getById(id1);
//                if (old != null) {
//                    SpareLifeWarning lifeWarning = warningService.getBySpareId(old.getId());
//                    //从上线到下线
//                    if (old.getStatus().equals(StockConstants.SPARE_STATUS_ONLINE)
//                            && !param.getStatus().equals(StockConstants.SPARE_STATUS_ONLINE)) {
//                        //开始计算上机时间
//                        Long lastOnlineTime = lifeWarning.getLastOnlineTime();
//                        if (lastOnlineTime != null) {
//                            Long onlineTime = lifeWarning.getOnlineTime();
//                            long off = SysUtils.nowUnix() - lastOnlineTime;
//                            if (onlineTime != null) {
//                                lifeWarning.setOnlineTime(off + onlineTime);
//                            } else {
//                                lifeWarning.setOnlineTime(off);
//                            }
//                        } else {
//                            long off = SysUtils.nowUnix() - lifeWarning.getCreateTime();
//                            lifeWarning.setOnlineTime(off);
//                        }
//                        warningService.updateById(lifeWarning);
//
//                    }
//                    //从下线到上线
//                    if (!old.getStatus().equals(StockConstants.SPARE_STATUS_ONLINE)
//                            && param.getStatus().equals(StockConstants.SPARE_STATUS_ONLINE)) {
//                        lifeWarning.setLastOnlineTime(SysUtils.nowUnix());
//                        warningService.updateById(lifeWarning);
//                    }
//
//
//                }
//            }
//        }

//    }

    private String genWhere(List<Integer> ids) {
        StringBuilder s = new StringBuilder();
        for (Integer id : ids) {
            s.append(id);
            s.append(",");
        }
        String str = s.toString();
        String substring = str.substring(0, str.length() - 1);
        return "(" + substring + ")";
    }


    private String genOrgFilter(String qid,String sql) {

        List<Integer> orgIds = ThreadLocalUtils.getOrgIds();

        List<String> e = orgQuery.parallelStream().filter(qid::contains).collect(Collectors.toList());



        boolean empty = CollectionUtils.isEmpty(orgIds);


        if(CollectionUtils.isEmpty(e)||empty){
            return sql;
        }


        StringBuilder stringBuffer=new StringBuilder(sql);

        int index=stringBuffer.indexOf("1=1");




        StringBuilder s = new StringBuilder();
        for (Integer id : orgIds) {
            s.append(id);
            s.append(",");
        }
        String str = s.toString();
        String substring = str.substring(0, str.length() - 1);
        String idd =  "(" + substring + ")";

        StringBuilder insert = stringBuffer.insert(index + 3, " and sys_user.org_id in " + idd);


        ThreadLocalUtils.remove();
        return insert.toString();
    }



}

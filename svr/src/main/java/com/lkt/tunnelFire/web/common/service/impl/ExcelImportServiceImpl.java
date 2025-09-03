package com.lkt.tunnelFire.web.common.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.lkt.tunnelFire.common.cache.CacheManager;
import com.lkt.tunnelFire.common.exception.BizException;
import com.lkt.tunnelFire.web.common.annotation.ExcelTempProperty;
import com.lkt.tunnelFire.web.common.config.excel.ExcelTemplate;
import com.lkt.tunnelFire.web.common.conn.ExcelParseTask;
import com.lkt.tunnelFire.web.common.dto.ExcelContentDTO;
import com.lkt.tunnelFire.web.common.exception.CommonExcEnum;
import com.lkt.tunnelFire.web.common.service.ExcelImportService;
import com.lkt.tunnelFire.web.dict.service.SysDictService;
import com.lkt.tunnelFire.web.dict.vo.DictItemVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 肖强
 * @since 2022-05-16
 */
@Slf4j
@Service
public class ExcelImportServiceImpl implements ExcelImportService {
    @Autowired
    private SysDictService sysDictService;


    @Override
    public List<List<String>> getHeadByTemplate(ExcelTemplate o) {

        List<List<String>> titles = new ArrayList<>();
        //获取指定类上申明的所有字段
        Field[] fields = o.getClass().getDeclaredFields();
        Class<?> superclass = o.getClass().getSuperclass();
        Field[] superFields = superclass.getDeclaredFields();

        for (Field field : superFields) {
            // 将目标属性设置为可以访问
            field.setAccessible(true);
            // 2、获取每次字段中包含CellProperty注解的字段。
            ExcelTempProperty cellProperty = field.getAnnotation(ExcelTempProperty.class);
            if (cellProperty != null) {
                String name = cellProperty.name();
                List<String> title = new ArrayList<>();
                title.add(name);
                titles.add(title);
            }
        }
        for (Field field : fields) {
            // 将目标属性设置为可以访问
            field.setAccessible(true);
            // 2、获取每次字段中包含CellProperty注解的字段。
            ExcelTempProperty cellProperty = field.getAnnotation(ExcelTempProperty.class);
            if (cellProperty != null) {
                String name = cellProperty.name();
                List<String> title = new ArrayList<>();
                title.add(name);
                titles.add(title);
            }
        }
        return titles;
    }

    @Override
    public Map<Integer, List<String>> getSelectList(ExcelTemplate o) {
        Map<Integer, List<String>> map = new HashMap<>();
        //获取指定类上申明的所有字段
        Field[] fields = o.getClass().getDeclaredFields();
        for (Field field : fields) {
            // 将目标属性设置为可以访问
            field.setAccessible(true);
            // 2、获取每次字段中包含CellProperty注解的字段。
            ExcelTempProperty cellProperty = field.getAnnotation(ExcelTempProperty.class);
            if (cellProperty != null) {

                int type = cellProperty.type();
                String code = cellProperty.code();
                int index = cellProperty.index();
                //字典类型
                if (type == 2) {
                    if (StringUtils.isEmpty(code)) {
                        continue;
                    }
                    List<DictItemVO> sysDictByCode = sysDictService.getSysDictByCode(code);
                    if (CollectionUtils.isEmpty(sysDictByCode)) {
                        continue;
                    }
                    List<String> items =
                            sysDictByCode.parallelStream().map(DictItemVO::getLabel).collect(Collectors.toList());
                    map.put(index, items);
                }
            }
        }
        return map;
    }

    @Override
    public <T> List<String> checkExcelContent(T data) {
        List<String> result = new ArrayList<>();
        //获取指定类上申明的所有字段
        try {
            Field[] fields = data.getClass().getDeclaredFields();

            for (Field field : fields) {
                field.setAccessible(true);// 将目标属性设置为可以访问
                // 2、获取每次字段中包含CellProperty注解的字段。
                ExcelTempProperty cellProperty = field.getAnnotation(ExcelTempProperty.class);
                if (cellProperty != null) {
                    String name = cellProperty.name();
                    int type = cellProperty.type();
                    boolean b = cellProperty.notNull();
                    if (b) {
                        Object o1 = field.get(data);
                        if (o1 == null || StringUtils.isEmpty(o1)) {
                            result.add(name + ":不能为空");
                            continue;
                        }
                    }
                    //1、长度校验 2、字典校验，3、机构校验 4、日期校验 5,用户信息校验 6区域校验(省市区）
                    switch (type) {
                        case 1:
                            int max = cellProperty.maxLength();
                            String value = (String) field.get(data);
                            if (!lengthCheck(value, max, !b)) {
                                result.add(name + ":长度不合法");
                            }
                            break;
                        case 2:
                            String code = cellProperty.code();
                            value = (String) field.get(data);
                            String codeCheck = codeCheck(value, code);
                            if (StringUtils.isEmpty(codeCheck)) {
                                result.add(name + ":值非法");
                            } else {
                                Method setMethod = getSetMethod(data.getClass(), field.getName());
                                setMethod.invoke(data, codeCheck);
                            }
                            break;
                        case 3: {
                            //机构校验
                            String orgName = (String) field.get(data);
                            String orgIdStr = CacheManager.getOrgIdByName(orgName);
                            if (orgIdStr != null) {
                                Method setMethod = getSetMethod(data.getClass(), field.getName());
                                Integer id = Integer.parseInt(orgIdStr);
                                setMethod.invoke(data, id + "");
                            } else {
                                result.add(name + ":机构 " + orgName + " 不存在");
                            }
                            break;
                        }

                        case 4:
                            String format = cellProperty.format();
                            String dateStr = (String) field.get(data);
                            SimpleDateFormat dateFormat = new SimpleDateFormat(format);
                            try {
                                DateTime parse1 = DateUtil.parse(dateStr);
                                if (ObjectUtil.isNotEmpty(parse1)) {
                                    Method setMethod = getSetMethod(data.getClass(), field.getName());
                                    setMethod.invoke(data, parse1.getTime() + "");
                                }
                            } catch (Exception e) {
                                log.error("时间格式校验失败");
                                result.add(name + ":时间格式校验失败合法格式为“2022/11/11或2022-11-11”");
                            }
                            break;
                        case 5:
                            //用户信息校验
                            String userName = (String) field.get(data);
                            String userIdByName = CacheManager.getUserIdByName(userName);
                            if (userIdByName != null) {
                                Method setMethod = getSetMethod(data.getClass(), field.getName());
                                Integer id = Integer.parseInt(userIdByName);
                                setMethod.invoke(data, id + "");
                            } else {
                                result.add(name + ":用户名称 " + userName + " 系统中不存在");
                            }
                            break;

                    }

                }
            }
        } catch (Exception e) {

        }
        return result;
    }

    @Override
    public <T> List<T> parse(MultipartFile file, Class<T> c) {
        ExcelContentDTO contentDTO = parseExcel(file);
        List<Map<Integer, String>> contents = contentDTO.getContent();
        List<T> result = new ArrayList<>();

        if (contents == null) {
            throw new BizException(CommonExcEnum.EXCEL_CONTENT_NULL.getWrapper());
        }
        if (contents.size() > 1000) {
            throw new BizException(CommonExcEnum.EXCEL_CONTENT_OVER.getWrapper());
        }
        try {
            for (Map<Integer, String> content : contents) {
                T t = c.newInstance();

                //获取指定类上申明的所有字段
                Field[] fields = t.getClass().getDeclaredFields();
                for (int i = 0; i < fields.length; i++) {
                    Field field = fields[i];
                    // 将目标属性设置为可以访问
                    field.setAccessible(true);
                    Method setMethod = getSetMethod(c, field.getName());
                    //去掉内容中的空格
                    int cl = i + 1;
                    if (content.get(cl) != null) {
                        setMethod.invoke(t, content.get(cl).trim());
                    } else {
                        setMethod.invoke(t, content.get(cl));
                    }
                }
                result.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * java反射bean的set方法
     *
     * @param objectClass objectClass
     * @param fieldName   fieldName
     * @return Method
     * @throws RuntimeException
     */
    public static Method getSetMethod(Class<?> objectClass, String fieldName) {
        try {
            Class<?>[] parameterTypes = new Class<?>[1];
            Field field = objectClass.getDeclaredField(fieldName);
            parameterTypes[0] = field.getType();
            StringBuilder sb = new StringBuilder();
            sb.append("set");
            sb.append(fieldName.substring(0, 1).toUpperCase(Locale.ROOT));
            sb.append(fieldName.substring(1));
            return objectClass.getMethod(sb.toString(), parameterTypes);
        } catch (NoSuchFieldException | NoSuchMethodException e) {
            throw new RuntimeException("Reflect error!");
        }
    }


    /**
     * parseExcel
     * 串行 处理 内存 可控
     *
     * @param file file
     * @return list
     */

    private ExcelContentDTO parseExcel(MultipartFile file) {
        ExcelParseTask excelParseTask = new ExcelParseTask(file, 0);
        return excelParseTask.call();
    }


    /**
     * 校验是否超长
     *
     * @param value cell内容
     * @param max   最大长度
     * @return bool
     */
    private boolean lengthCheck(String value, int max, boolean nullValid) {
        if (nullValid) {
            if (StringUtils.isEmpty(value)) {
                return true;
            }
        }
        if (StringUtils.isEmpty(value)) {
            return false;
        }
        return value.length() <= max;
    }

    /**
     * 验证cell内容是否合法
     */
    private String codeCheck(String value, String code) {
        return CacheManager.getDictCodeByLabel(code, value);
    }

}

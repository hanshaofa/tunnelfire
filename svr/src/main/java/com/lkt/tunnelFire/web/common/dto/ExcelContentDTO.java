package com.lkt.tunnelFire.web.common.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ExcelContentDTO {

    private Integer index;
    /**
     * 模板中的sheet名称
     */
    private String moduleName;
    /**
     * title
     */
    private Map<Integer, String> title;
    /**
     * 内容
     */
    private List<Map<Integer, String>> content;
}

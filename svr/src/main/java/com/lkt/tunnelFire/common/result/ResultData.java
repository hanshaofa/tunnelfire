package com.lkt.tunnelFire.common.result;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 返回结果
 */
@Data
public class ResultData<T> implements Serializable {

    @ApiModelProperty(value = "请求响应码", name = "code")
    private int code;

    @ApiModelProperty(value = "响应信息", name = "msg")
    private String msg;

    @ApiModelProperty(notes = "返回数据")
    private T data;
    @ApiModelProperty(value = "加密凭证", name = "token")
    private String token;



    /**
     * 获取状态码
     *
     * @param code 状态
     * @return
     */
    public static ResultData of(ErrorCode code) {

        ResultData data = new ResultData();
        data.code = code.getCode();
        data.msg = code.getMessage();

        return data;
    }


    /**
     * 默认失败
     *
     * @return
     */
    public static ResultData err() {
        return of(ErrorCode.FAIL);
    }


    /**
     * 默认成功
     *
     * @return
     */
    public static ResultData success() {
        return of(ErrorCode.SUCCESS);
    }

    /**
     * 成功后传入数据返回
     *
     * @param data
     * @return
     */
    public static ResultData of(Object data) {
        ResultData resultData = success();
        resultData.setData(data);
        return resultData;
    }

    /**
     * 登录成功后传入数据返回
     *
     * @param data  对象
     * @param token 加密凭证
     * @return
     */
    public static ResultData of(Object data, String token) {
        ResultData resultData = success();
        resultData.setData(data);
        resultData.setToken(token);

        return resultData;
    }


    public static ResultData of(int code, String msg) {
        ResultData resultData = success();
        resultData.setCode(code);
        resultData.setMsg(msg);

        return resultData;
    }

    public static ResultData of(int code, Object data, String token) {
        ResultData resultData = success();
        resultData.setCode(code);
        resultData.setMsg(token);
        resultData.setData(data);
        return resultData;
    }

    public static ResultData customize(String msg) {
        ResultData resultData = new ResultData();
        resultData.setCode(ErrorCode.CUSTOMIZE.getCode());
        resultData.setMsg(msg);
        return resultData;
    }


    /**
     * 枚举提示
     */
    public static ResultData info(StatusCode e) {
        ResultData r = new ResultData();
        r.setCode(e.getCode());
        r.setMsg(e.getMessage());
        return r;
    }
    /**
     * 枚举提示
     */
    public static ResultData info(ErrorCode e,Object data) {
        ResultData r = new ResultData();
        r.setCode(e.getCode());
        r.setMsg(e.getMessage());
        r.setData(data);
        return r;
    }
}

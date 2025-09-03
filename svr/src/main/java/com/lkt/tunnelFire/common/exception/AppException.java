package com.lkt.tunnelFire.common.exception;

/**
 * @description:
 * @author: lyj
 * @date: Created in 2021-12-16 10:26
 * @version:
 * @modified By:
 */
public class AppException extends RuntimeException {
    private static final long serialVersionUID = -8909342639087473585L;
    private static final String ERROR_CODE;
    private String errorMessage;

    public AppException(String errorMessage) {
        super(errorMessage);
        this.errorMessage = errorMessage;
    }

    public AppException(Exception exception) {
        super(exception);
        this.errorMessage = exception.getMessage();
    }

    public String getErrorCode() {
        return ERROR_CODE;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String getMessage() {
        return this.errorMessage;
    }

    static {
        //String port = String.valueOf(NetUtils.getServerPort());
        //String host = NetUtils.getLocalHost();
        StringBuilder code = new StringBuilder();
        //if (null != host) {
        //code.append(host.replace(".", "-")).append("-").append(port).reverse();
        //}

        ERROR_CODE = code.toString();
    }
}

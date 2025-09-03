package com.lkt.tunnelFire.web.common.service;

/**
 * @description:
 * @author: lyj
 * @date: Created in 2022-03-30 14:03
 * @version:
 * @modified By:
 */
public interface FileCoverService {

    String coverFile2Pdf(String var1, String var2) throws Exception;

    byte[] coverFile2Pdf(byte[] var1, String var2) throws Exception;

}

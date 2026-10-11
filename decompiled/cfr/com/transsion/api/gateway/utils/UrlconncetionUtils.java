/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class UrlconncetionUtils {
    private static final int COPY_BUF_SIZE = 8024;

    public static long copy(InputStream inputStream, OutputStream outputStream) {
        return UrlconncetionUtils.copy(inputStream, outputStream, 8024);
    }

    public static long copy(InputStream inputStream, OutputStream outputStream, int n8) {
        byte[] byArray = new byte[n8];
        long l8 = 0L;
        int n9;
        while ((n9 = inputStream.read(byArray)) > 0) {
            outputStream.write(byArray, 0, n9);
            long l9 = n9;
            l8 += l9;
        }
        return l8;
    }

    public static byte[] toBytes(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        UrlconncetionUtils.copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}


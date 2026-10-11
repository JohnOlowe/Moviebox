/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.utils.PushLogUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

public class l {
    public static long a(InputStream inputStream, OutputStream outputStream) {
        return l.b(inputStream, outputStream, 8024);
    }

    public static long b(InputStream inputStream, OutputStream outputStream, int n8) {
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

    public static byte[] c(String object, byte[] object2) {
        Object object3 = new URL((String)object);
        object = (HttpURLConnection)((URLConnection)FirebasePerfUrlConnection.instrument(((URL)object3).openConnection()));
        ((HttpURLConnection)object).setRequestMethod("POST");
        int n8 = 1;
        ((URLConnection)object).setDoOutput(n8 != 0);
        ((URLConnection)object).setDoInput(n8 != 0);
        n8 = 30000;
        ((URLConnection)object).setConnectTimeout(n8);
        ((URLConnection)object).setReadTimeout(n8);
        ((URLConnection)object).setRequestProperty("Content-Type", "application/json");
        ((URLConnection)object).setRequestProperty("User-Agent", "push");
        object3 = ((URLConnection)object).getOutputStream();
        ((OutputStream)object3).write((byte[])object2);
        ((OutputStream)object3).flush();
        object2 = PushLogUtils.LOG;
        object3 = new StringBuilder();
        String string2 = "response code:";
        ((StringBuilder)object3).append(string2);
        int n9 = ((HttpURLConnection)object).getResponseCode();
        ((StringBuilder)object3).append(n9);
        object3 = ((StringBuilder)object3).toString();
        ((ObjectLogUtils)object2).g(object3);
        int n10 = ((HttpURLConnection)object).getResponseCode();
        n8 = 400;
        if (n10 >= n8) {
            return null;
        }
        return l.d(((URLConnection)object).getInputStream());
    }

    public static byte[] d(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        l.a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}


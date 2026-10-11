/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.text.TextUtils;
import android.util.Base64;
import java.security.MessageDigest;

public class e0 {
    public static byte[] a(byte[] byArray) {
        if (byArray == null) {
            return null;
        }
        Object object = "SHA-256";
        try {
            object = MessageDigest.getInstance((String)object);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
        ((MessageDigest)object).reset();
        ((MessageDigest)object).update(byArray);
        return ((MessageDigest)object).digest();
    }

    public static String b(String object) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            object = Base64.decode((String)object, 0);
            String string2 = new String((byte[])object);
            return string2;
        }
        return null;
    }

    public static int c(String string2) {
        int n8 = e0.d(string2);
        if (n8 <= 0) {
            n8 = 1;
        }
        return n8;
    }

    public static int d(String object) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        int n8 = -1;
        if (bl) {
            return n8;
        }
        object = Integer.valueOf((String)object);
        try {
            n8 = (Integer)object;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return n8;
    }

    public static long e(String object) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        long l8 = -1;
        if (bl) {
            return l8;
        }
        object = Long.valueOf((String)object);
        try {
            l8 = (Long)object;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return l8;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class c {
    public static String a(String string2) {
        return c.b(string2, "SHA-256");
    }

    public static String b(String string2, String object) {
        object = MessageDigest.getInstance((String)object);
        byte[] byArray = string2.getBytes();
        ((MessageDigest)object).update(byArray);
        object = ((MessageDigest)object).digest();
        try {
            string2 = c.c((byte[])object);
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            int n8 = string2.hashCode();
            string2 = String.valueOf(n8);
        }
        return string2;
    }

    private static String c(byte[] byArray) {
        int n8;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i8 = 0; i8 < (n8 = byArray.length); ++i8) {
            int n9;
            n8 = byArray[i8] & 0xFF;
            String string2 = Integer.toHexString(n8);
            int n10 = string2.length();
            if (n10 == (n9 = 1)) {
                n10 = 48;
                stringBuilder.append((char)n10);
            }
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }
}


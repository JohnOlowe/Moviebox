/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class EncoderUtil {
    public static final String ALGORITHM_MD5 = "MD5";
    public static final String ALGORITHM_SHA_1 = "SHA-1";
    public static final String ALGORITHM_SHA_256 = "SHA-256";
    public static final String ALGORITHM_SHA_512 = "SHA-512";
    public static final String ALGORITHM__SHA_384 = "SHA-384";

    public static String EncoderByAlgorithm(String string2) {
        return EncoderUtil.EncoderByAlgorithm(string2, ALGORITHM_SHA_256);
    }

    public static String EncoderByAlgorithm(String string2, String object) {
        object = MessageDigest.getInstance((String)object);
        byte[] byArray = string2.getBytes();
        ((MessageDigest)object).update(byArray);
        object = ((MessageDigest)object).digest();
        try {
            string2 = EncoderUtil.bytesToHexString((byte[])object);
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            int n8 = string2.hashCode();
            string2 = String.valueOf(n8);
        }
        return string2;
    }

    private static String bytesToHexString(byte[] byArray) {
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String md5(String object) {
        int n8;
        int n9;
        Object object2;
        block5: {
            object2 = ALGORITHM_MD5;
            try {
                object2 = MessageDigest.getInstance((String)object2);
                object = ((String)object).getBytes();
                ((MessageDigest)object2).update((byte[])object);
                object = ((MessageDigest)object2).digest();
                object2 = new StringBuilder();
                n9 = ((Object)object).length;
                n8 = 0;
                break block5;
            }
            catch (NoSuchAlgorithmException noSuchAlgorithmException) {}
            noSuchAlgorithmException.printStackTrace();
            return "";
        }
        while (n8 < n9) {
            int n10;
            int n11;
            int n12 = object[n8] & 0xFF;
            String string2 = Integer.toHexString(n12);
            while ((n11 = string2.length()) < (n10 = 2)) {
                StringBuilder stringBuilder = new StringBuilder();
                String string3 = "0";
                stringBuilder.append(string3);
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
            }
            ((StringBuilder)object2).append(string2);
            ++n8;
        }
        return ((StringBuilder)object2).toString();
    }
}


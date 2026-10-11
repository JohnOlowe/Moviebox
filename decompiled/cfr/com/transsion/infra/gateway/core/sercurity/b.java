/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.sercurity;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class b {
    public static String a(String object, String string2) {
        int n8 = 2;
        object = Base64.decode((String)object, n8);
        int n9 = 12;
        byte[] byArray = new byte[n9];
        int n10 = ((Object)object).length - n9;
        byte[] byArray2 = new byte[n10];
        System.arraycopy(object, 0, byArray, 0, n9);
        System.arraycopy(object, n9, byArray2, 0, n10);
        object = b.b(string2, n8, byArray);
        object = ((Cipher)object).doFinal(byArray2);
        string2 = new String((byte[])object);
        return string2;
    }

    private static Cipher b(String object, int n8, byte[] byArray) {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        object = ((String)object).substring(0, 16);
        Charset charset = StandardCharsets.UTF_8;
        object = ((String)object).getBytes(charset);
        SecretKeySpec secretKeySpec = new SecretKeySpec((byte[])object, "AES");
        object = new GCMParameterSpec(128, byArray);
        cipher.init(n8, (Key)secretKeySpec, (AlgorithmParameterSpec)object);
        return cipher;
    }
}


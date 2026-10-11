/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.dns;

import android.util.Base64;
import com.transsion.api.gateway.GateWaySdk;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public abstract class a {
    public static String a(String object) {
        int n8 = 2;
        object = Base64.decode((String)object, n8);
        int n9 = 12;
        byte[] byArray = new byte[n9];
        int n10 = ((Object)object).length - n9;
        byte[] byArray2 = new byte[n10];
        System.arraycopy(object, 0, byArray, 0, n9);
        System.arraycopy(object, n9, byArray2, 0, n10);
        object = Cipher.getInstance("AES/GCM/NoPadding");
        Object object2 = GateWaySdk.getSecret().substring(0, 16);
        Charset charset = StandardCharsets.UTF_8;
        object2 = ((String)object2).getBytes(charset);
        SecretKeySpec secretKeySpec = new SecretKeySpec((byte[])object2, "AES");
        object2 = new GCMParameterSpec(128, byArray);
        ((Cipher)object).init(n8, (Key)secretKeySpec, (AlgorithmParameterSpec)object2);
        object = ((Cipher)object).doFinal(byArray2);
        String string2 = new String((byte[])object);
        return string2;
    }
}


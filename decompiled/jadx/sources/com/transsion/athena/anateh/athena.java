package com.transsion.athena.anateh;

import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.taaneh.aethna;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    private Cipher f51869a;

    /* renamed from: b  reason: collision with root package name */
    private Cipher f51870b;

    public athena(byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.f51869a = instance;
            instance.init(1, secretKeySpec, new IvParameterSpec(ehanat.f51924o));
            SecretKeySpec secretKeySpec2 = new SecretKeySpec(bArr, "AES");
            Cipher instance2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            this.f51870b = instance2;
            instance2.init(2, secretKeySpec2, new IvParameterSpec(ehanat.f51924o));
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
        }
    }

    public byte[] a(String str) {
        Cipher cipher = this.f51869a;
        if (cipher != null) {
            try {
                return cipher.doFinal(str.getBytes("UTF-8"));
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return null;
    }

    public byte[] b(byte[] bArr) {
        Cipher cipher = this.f51869a;
        if (cipher != null) {
            try {
                return cipher.doFinal(bArr);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return null;
    }

    public byte[] a(byte[] bArr) {
        Cipher cipher = this.f51870b;
        if (cipher != null) {
            try {
                return cipher.doFinal(bArr);
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return null;
    }
}

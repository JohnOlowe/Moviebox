/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.anateh;

import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.taaneh.aethna;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class athena {
    private Cipher a;
    private Cipher b;

    public athena(byte[] object) {
        Object object2 = "AES/CBC/PKCS5Padding";
        Object object3 = "AES";
        SecretKeySpec secretKeySpec = new SecretKeySpec((byte[])object, (String)object3);
        Cipher cipher = Cipher.getInstance((String)object2);
        this.a = cipher;
        byte[] byArray = ehanat.o;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(byArray);
        int n8 = 1;
        cipher.init(n8, (Key)secretKeySpec, ivParameterSpec);
        secretKeySpec = new SecretKeySpec((byte[])object, (String)object3);
        object = Cipher.getInstance((String)object2);
        this.b = object;
        object3 = ehanat.o;
        object2 = new IvParameterSpec((byte[])object3);
        int n9 = 2;
        try {
            ((Cipher)object).init(n9, (Key)secretKeySpec, (AlgorithmParameterSpec)object2);
        }
        catch (Exception exception) {
            object = Log.getStackTraceString(exception);
            aethna.b((String)object);
        }
    }

    public byte[] a(String object) {
        block4: {
            Cipher cipher = this.a;
            if (cipher != null) {
                String string2 = "UTF-8";
                object = ((String)object).getBytes(string2);
                try {
                    object = cipher.doFinal((byte[])object);
                    break block4;
                }
                catch (Exception exception) {
                    object = Log.getStackTraceString(exception);
                    aethna.b((String)object);
                }
            }
            object = null;
        }
        return object;
    }

    public byte[] a(byte[] object) {
        block3: {
            Cipher cipher = this.b;
            if (cipher != null) {
                try {
                    object = cipher.doFinal((byte[])object);
                    break block3;
                }
                catch (Exception exception) {
                    object = Log.getStackTraceString(exception);
                    aethna.b((String)object);
                }
            }
            object = null;
        }
        return object;
    }

    public byte[] b(byte[] object) {
        block3: {
            Cipher cipher = this.a;
            if (cipher != null) {
                try {
                    object = cipher.doFinal((byte[])object);
                    break block3;
                }
                catch (Exception exception) {
                    object = Log.getStackTraceString(exception);
                    aethna.b((String)object);
                }
            }
            object = null;
        }
        return object;
    }
}


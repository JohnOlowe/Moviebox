package com.transsion.push.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.transsion.api.gateway.utils.EncoderUtil;
import java.security.MessageDigest;

/* compiled from: source */
public class e0 {
    public static byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(EncoderUtil.ALGORITHM_SHA_256);
            instance.reset();
            instance.update(bArr);
            return instance.digest();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new String(Base64.decode(str, 0));
        }
        return null;
    }

    public static int c(String str) {
        int d11 = d(str);
        if (d11 <= 0) {
            return 1;
        }
        return d11;
    }

    public static int d(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    public static long e(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }
}

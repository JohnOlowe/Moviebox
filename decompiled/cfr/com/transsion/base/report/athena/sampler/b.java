/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena.sampler;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;

public final class b {
    public static final b a;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    public final boolean a(double d9, String object, String object2, int n8) {
        Intrinsics.h(object, "deviceId");
        Object object3 = "batchKey";
        Intrinsics.h(object2, (String)object3);
        double d10 = 0.0;
        double d11 = d9 == d10 ? 0 : (d9 < d10 ? -1 : 1);
        boolean bl = false;
        if (d11 <= 0) {
            return false;
        }
        double d12 = 100.0;
        d11 = d9 == d12 ? 0 : (d9 > d12 ? 1 : -1);
        boolean bl2 = true;
        if (d11 >= 0) {
            return bl2;
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append('-');
        ((StringBuilder)object3).append((String)object2);
        object = ((StringBuilder)object3).toString();
        object2 = MessageDigest.getInstance("MD5");
        object3 = Charsets.b;
        object = ((String)object).getBytes((Charset)object3);
        object3 = "getBytes(...)";
        Intrinsics.g(object, (String)object3);
        object = ((MessageDigest)object2).digest((byte[])object);
        int n9 = (object[0] & 0xFF) << 24;
        d11 = (object[bl2] & 0xFF) << 16;
        n9 |= d11;
        d11 = (object[2] & 0xFF) << 8;
        n9 |= d11;
        d11 = 3;
        int n10 = object[d11] & 0xFF | n9;
        n9 = -1 >>> 1;
        n10 = (n10 & n9) % n8;
        d9 /= d12;
        double d13 = n8;
        int n11 = MathKt.c(d9 *= d13);
        if (n10 < n11) {
            bl = bl2;
        }
        return bl;
    }
}


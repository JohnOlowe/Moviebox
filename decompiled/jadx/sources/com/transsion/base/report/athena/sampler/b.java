package com.transsion.base.report.athena.sampler;

import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f52310a = new b();

    private b() {
    }

    public final boolean a(double d11, String str, String str2, int i11) {
        Intrinsics.h(str, "deviceId");
        Intrinsics.h(str2, "batchKey");
        if (d11 <= 0.0d) {
            return false;
        }
        if (d11 >= 100.0d) {
            return true;
        }
        String str3 = str + '-' + str2;
        MessageDigest instance = MessageDigest.getInstance("MD5");
        byte[] bytes = str3.getBytes(Charsets.f74831b);
        Intrinsics.g(bytes, "getBytes(...)");
        byte[] digest = instance.digest(bytes);
        if ((((digest[3] & 255) | ((((digest[0] & 255) << 24) | ((digest[1] & 255) << 16)) | ((digest[2] & 255) << 8))) & 2147483647) % i11 < MathKt.c((d11 / 100.0d) * ((double) i11))) {
            return true;
        }
        return false;
    }
}

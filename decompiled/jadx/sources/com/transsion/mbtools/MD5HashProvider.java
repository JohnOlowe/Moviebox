package com.transsion.mbtools;

import java.security.MessageDigest;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;

/* compiled from: source */
public final class MD5HashProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final MD5HashProvider f55181a = new MD5HashProvider();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f55182b = LazyKt.b(MD5HashProvider$SYSTEM_SALT$2.INSTANCE);

    private MD5HashProvider() {
    }

    private final String b() {
        return (String) f55182b.getValue();
    }

    public final String a(String str) {
        Intrinsics.h(str, "content");
        MessageDigest instance = MessageDigest.getInstance("MD5");
        byte[] bytes = (b() + str).getBytes(Charsets.f74831b);
        Intrinsics.g(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] digest = instance.digest(bytes);
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.g(digest, "hashBytes");
        for (byte b11 : digest) {
            sb2.append(CharsKt.f((b11 & 255) >> 4, 16));
            sb2.append(CharsKt.f(b11 & 15, 16));
        }
        String sb3 = sb2.toString();
        Intrinsics.g(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}

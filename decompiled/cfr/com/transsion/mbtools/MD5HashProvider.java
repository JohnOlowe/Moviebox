/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import com.transsion.mbtools.MD5HashProvider$SYSTEM_SALT$2;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;

public final class MD5HashProvider {
    public static final MD5HashProvider a;
    private static final Lazy b;

    static {
        MD5HashProvider mD5HashProvider;
        a = mD5HashProvider = new MD5HashProvider();
        b = LazyKt.b(MD5HashProvider$SYSTEM_SALT$2.INSTANCE);
    }

    private MD5HashProvider() {
    }

    private final String b() {
        return (String)b.getValue();
    }

    public final String a(String object) {
        Intrinsics.h(object, "content");
        Object object2 = MessageDigest.getInstance("MD5");
        Object object3 = this.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        object3 = Charsets.b;
        object = ((String)object).getBytes((Charset)object3);
        Intrinsics.g(object, "this as java.lang.String).getBytes(charset)");
        object = ((MessageDigest)object2).digest((byte[])object);
        object2 = new StringBuilder();
        object3 = "hashBytes";
        Intrinsics.g(object, (String)object3);
        int n8 = ((Object)object).length;
        stringBuilder = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            Object object4 = object[i8];
            char c9 = (object4 & 0xFF) >> 4;
            int n9 = 16;
            c9 = CharsKt.f(c9, n9);
            ((StringBuilder)object2).append(c9);
            object4 = CharsKt.f(object4 & 0xF, n9);
            ((StringBuilder)object2).append((char)object4);
        }
        object = ((StringBuilder)object2).toString();
        Intrinsics.g(object, "StringBuilder().apply(builderAction).toString()");
        return object;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import android.os.Build;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

final class MD5HashProvider$SYSTEM_SALT$2
extends Lambda
implements Function0 {
    public static final MD5HashProvider$SYSTEM_SALT$2 INSTANCE;

    static {
        MD5HashProvider$SYSTEM_SALT$2 mD5HashProvider$SYSTEM_SALT$2;
        INSTANCE = mD5HashProvider$SYSTEM_SALT$2 = new MD5HashProvider$SYSTEM_SALT$2();
    }

    MD5HashProvider$SYSTEM_SALT$2() {
        super(0);
    }

    public final String invoke() {
        String string2 = Build.ID;
        Intrinsics.g(string2, "ID");
        string2 = string2.substring(0, 4);
        Intrinsics.g(string2, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        String string3 = Build.MANUFACTURER;
        Intrinsics.g(string3, "MANUFACTURER");
        char c9 = StringsKt.u1(string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(c9);
        return stringBuilder.toString();
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    public final String a(String string2) {
        Intrinsics.h(string2, "url");
        string2 = Uri.parse(string2).buildUpon().clearQuery().build().toString();
        Intrinsics.g(string2, "toString(...)");
        return string2;
    }
}


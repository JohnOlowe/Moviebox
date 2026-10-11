/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public abstract class d {
    private static long a;

    public static final void a(long l8, Function0 function0) {
        String string2 = "clickInvoke";
        Intrinsics.h(function0, string2);
        long l9 = SystemClock.elapsedRealtime();
        long l10 = a;
        l10 = l9 - l10;
        long l11 = l10 == l8 ? 0 : (l10 < l8 ? -1 : 1);
        if (l11 > 0) {
            a = l9;
            function0.invoke();
        }
    }

    public static /* synthetic */ void b(long l8, Function0 function0, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            l8 = 600L;
        }
        d.a(l8, function0);
    }
}


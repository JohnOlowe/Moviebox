/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.NetworkUtils;
import com.transsion.baselib.net.LaunchWithErrorHandlerKt$launchWithCatch$1;
import com.transsion.baselib.net.LaunchWithErrorHandlerKt$launchWithCatch$2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public abstract class LaunchWithErrorHandlerKt {
    public static final /* synthetic */ void a(Throwable throwable, String string2) {
        LaunchWithErrorHandlerKt.e(throwable, string2);
    }

    public static final t1 b(t0 t02, Function2 function2, Function2 function22) {
        Intrinsics.h(t02, "<this>");
        Intrinsics.h(function2, "block");
        StackTraceElement[] stackTraceElementArray = Thread.currentThread().getStackTrace();
        n0 n02 = u0.a(t02);
        i0 i02 = y0.b();
        LaunchWithErrorHandlerKt$launchWithCatch$1 launchWithErrorHandlerKt$launchWithCatch$1 = new LaunchWithErrorHandlerKt$launchWithCatch$1(function2, function22, stackTraceElementArray, t02, null);
        return i.d(n02, i02, null, launchWithErrorHandlerKt$launchWithCatch$1, 2, null);
    }

    public static final void c(n0 n02, Function2 function2, Function2 function22) {
        Intrinsics.h(n02, "<this>");
        Intrinsics.h(function2, "block");
        StackTraceElement[] stackTraceElementArray = Thread.currentThread().getStackTrace();
        i0 i02 = y0.b();
        LaunchWithErrorHandlerKt$launchWithCatch$2 launchWithErrorHandlerKt$launchWithCatch$2 = new LaunchWithErrorHandlerKt$launchWithCatch$2(function2, function22, stackTraceElementArray, null);
        i.d(n02, i02, null, launchWithErrorHandlerKt$launchWithCatch$2, 2, null);
    }

    public static /* synthetic */ void d(n0 n02, Function2 function2, Function2 function22, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function22 = null;
        }
        LaunchWithErrorHandlerKt.c(n02, function2, function22);
    }

    private static final void e(Throwable throwable, String string2) {
        boolean bl = NetworkUtils.n();
        String string3 = "  from: ";
        String string4 = "exception ";
        String string5 = "LaunchWithCatch";
        if (bl) {
            a$a a$a = a.a;
            String string6 = throwable.getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            stringBuilder.append(string6);
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            boolean bl2 = true;
            a$a.h(string5, string2, throwable, bl2);
        } else {
            a$a a$a = a.a;
            String string7 = throwable.getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            stringBuilder.append(string7);
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            boolean bl3 = false;
            string3 = null;
            a$a.h(string5, string2, throwable, false);
        }
    }
}


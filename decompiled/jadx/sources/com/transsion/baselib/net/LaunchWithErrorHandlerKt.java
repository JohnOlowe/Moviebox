package com.transsion.baselib.net;

import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.NetworkUtils;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public abstract class LaunchWithErrorHandlerKt {
    public static final t1 b(t0 t0Var, Function2 function2, Function2 function22) {
        Intrinsics.h(t0Var, "<this>");
        Intrinsics.h(function2, "block");
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        return k.d(u0.a(t0Var), y0.b(), (CoroutineStart) null, new LaunchWithErrorHandlerKt$launchWithCatch$1(function2, function22, stackTrace, t0Var, (Continuation<? super LaunchWithErrorHandlerKt$launchWithCatch$1>) null), 2, (Object) null);
    }

    public static final void c(n0 n0Var, Function2 function2, Function2 function22) {
        Intrinsics.h(n0Var, "<this>");
        Intrinsics.h(function2, "block");
        n0 n0Var2 = n0Var;
        t1 unused = k.d(n0Var2, y0.b(), (CoroutineStart) null, new LaunchWithErrorHandlerKt$launchWithCatch$2(function2, function22, Thread.currentThread().getStackTrace(), (Continuation<? super LaunchWithErrorHandlerKt$launchWithCatch$2>) null), 2, (Object) null);
    }

    public static /* synthetic */ void d(n0 n0Var, Function2 function2, Function2 function22, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function22 = null;
        }
        c(n0Var, function2, function22);
    }

    /* access modifiers changed from: private */
    public static final void e(Throwable th2, String str) {
        if (NetworkUtils.n()) {
            a.C0299a aVar = a.f27369a;
            String message = th2.getMessage();
            aVar.h("LaunchWithCatch", "exception " + message + "  from: " + str, th2, true);
            return;
        }
        a.C0299a aVar2 = a.f27369a;
        String message2 = th2.getMessage();
        aVar2.h("LaunchWithCatch", "exception " + message2 + "  from: " + str, th2, false);
    }
}

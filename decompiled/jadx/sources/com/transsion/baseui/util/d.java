package com.transsion.baseui.util;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    private static long f52703a;

    public static final void a(long j11, Function0 function0) {
        Intrinsics.h(function0, "clickInvoke");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f52703a > j11) {
            f52703a = elapsedRealtime;
            function0.invoke();
        }
    }

    public static /* synthetic */ void b(long j11, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 600;
        }
        a(j11, function0);
    }
}

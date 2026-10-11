/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import com.transsion.search_pugc.i;
import com.transsion.search_pugc.j$a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

public final class j {
    public static final j$a b;
    private static final Lazy c;
    private ExecutorService a;

    static {
        Object object;
        b = object = new j$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        i i8 = new i();
        c = LazyKt.a((LazyThreadSafetyMode)((Object)object), i8);
    }

    public j() {
        ExecutorService executorService;
        this.a = executorService = Executors.newFixedThreadPool(3);
    }

    public static /* synthetic */ j a() {
        return j.b();
    }

    private static final j b() {
        j j8 = new j();
        return j8;
    }

    public static final /* synthetic */ Lazy c() {
        return c;
    }

    public final void d(Runnable runnable2) {
        Intrinsics.h(runnable2, "runnable");
        ExecutorService executorService = this.a;
        if (executorService != null) {
            executorService.submit(runnable2);
        }
    }
}


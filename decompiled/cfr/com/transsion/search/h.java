/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search;

import com.transsion.search.g;
import com.transsion.search.h$a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

public final class h {
    public static final h$a b;
    private static final Lazy c;
    private ExecutorService a;

    static {
        Object object;
        b = object = new h$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        g g9 = new g();
        c = LazyKt.a((LazyThreadSafetyMode)((Object)object), g9);
    }

    public h() {
        ExecutorService executorService;
        this.a = executorService = Executors.newFixedThreadPool(3);
    }

    public static /* synthetic */ h a() {
        return h.b();
    }

    private static final h b() {
        h h9 = new h();
        return h9;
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


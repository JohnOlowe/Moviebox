/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.publish.o;
import com.transsion.publish.p$a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

public final class p {
    public static final p$a b;
    private static final Lazy c;
    private ExecutorService a;

    static {
        Object object;
        b = object = new p$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        o o8 = new o();
        c = LazyKt.a((LazyThreadSafetyMode)((Object)object), o8);
    }

    public p() {
        ExecutorService executorService;
        this.a = executorService = Executors.newFixedThreadPool(3);
    }

    public static /* synthetic */ p a() {
        return p.b();
    }

    private static final p b() {
        p p8 = new p();
        return p8;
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


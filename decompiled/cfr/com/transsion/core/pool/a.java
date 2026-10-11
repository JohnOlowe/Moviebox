/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import com.transsion.core.pool.TranssionPoolExecutor;
import com.transsion.core.pool.b;
import java.util.concurrent.ThreadPoolExecutor;

public class a
implements b {
    private static volatile a b;
    private ThreadPoolExecutor a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a b() {
        Object object = b;
        if (object != null) return b;
        object = a.class;
        synchronized (object) {
            try {
                a a9 = b;
                if (a9 != null) return b;
                a9 = b = (a9 = new a());
                TranssionPoolExecutor transsionPoolExecutor = TranssionPoolExecutor.c();
                a9.a = transsionPoolExecutor;
                return b;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public void a(Runnable runnable2) {
        ThreadPoolExecutor threadPoolExecutor = this.a;
        if (threadPoolExecutor != null) {
            boolean bl = threadPoolExecutor.isShutdown();
            if (bl) {
                threadPoolExecutor = this.a;
                threadPoolExecutor.prestartAllCoreThreads();
            }
            threadPoolExecutor = this.a;
            threadPoolExecutor.execute(runnable2);
        }
    }
}


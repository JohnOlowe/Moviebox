package com.transsion.core.pool;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: source */
public class a implements b {

    /* renamed from: b  reason: collision with root package name */
    private static volatile a f53225b;

    /* renamed from: a  reason: collision with root package name */
    private ThreadPoolExecutor f53226a;

    public static a b() {
        if (f53225b == null) {
            synchronized (a.class) {
                try {
                    if (f53225b == null) {
                        f53225b = new a();
                        f53225b.f53226a = TranssionPoolExecutor.c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f53225b;
    }

    public void a(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = this.f53226a;
        if (threadPoolExecutor != null) {
            if (threadPoolExecutor.isShutdown()) {
                this.f53226a.prestartAllCoreThreads();
            }
            this.f53226a.execute(runnable);
        }
    }
}

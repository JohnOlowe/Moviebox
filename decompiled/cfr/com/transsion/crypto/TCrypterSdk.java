/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.crypto;

import android.content.Context;
import com.transsion.crypto.TCrypterSdk$1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tk.a;

public class TCrypterSdk {
    private static ExecutorService a;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue<Runnable> synchronousQueue = new SynchronousQueue<Runnable>();
        ThreadPoolExecutor.CallerRunsPolicy callerRunsPolicy = new ThreadPoolExecutor.CallerRunsPolicy();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 4, (long)2, timeUnit, synchronousQueue, callerRunsPolicy);
        a = threadPoolExecutor;
    }

    public static String a(Context context, String string2) {
        return tk.a.a(context).b(string2);
    }

    public static void b(Context context) {
        ExecutorService executorService = a;
        TCrypterSdk$1 tCrypterSdk$1 = new TCrypterSdk$1(context);
        executorService.execute(tCrypterSdk$1);
    }

    public static void c(Context context, String string2, String string3) {
        tk.a.a(context).d(string2, string3);
    }
}


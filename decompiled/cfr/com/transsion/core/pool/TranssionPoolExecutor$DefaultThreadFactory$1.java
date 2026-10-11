/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import android.os.Process;
import android.os.StrictMode;
import com.transsion.core.pool.TranssionPoolExecutor$DefaultThreadFactory;
import com.transsion.core.pool.TranssionPoolExecutor$UncaughtThrowableStrategy;

class TranssionPoolExecutor$DefaultThreadFactory$1
extends Thread {
    final /* synthetic */ TranssionPoolExecutor$DefaultThreadFactory this$0;

    TranssionPoolExecutor$DefaultThreadFactory$1(TranssionPoolExecutor$DefaultThreadFactory defaultThreadFactory, Runnable runnable2, String string2) {
        this.this$0 = defaultThreadFactory;
        super(runnable2, string2);
    }

    public void run() {
        Process.setThreadPriority(10);
        Object object = this.this$0;
        boolean bl = TranssionPoolExecutor$DefaultThreadFactory.a((TranssionPoolExecutor$DefaultThreadFactory)object);
        if (bl) {
            object = new StrictMode.ThreadPolicy.Builder();
            object = ((StrictMode.ThreadPolicy.Builder)object).detectNetwork().penaltyDeath().build();
            StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)object);
        }
        try {
            super.run();
        }
        catch (Throwable throwable) {
            TranssionPoolExecutor$UncaughtThrowableStrategy transsionPoolExecutor$UncaughtThrowableStrategy = TranssionPoolExecutor$DefaultThreadFactory.b(this.this$0);
            transsionPoolExecutor$UncaughtThrowableStrategy.handle(throwable);
        }
    }
}


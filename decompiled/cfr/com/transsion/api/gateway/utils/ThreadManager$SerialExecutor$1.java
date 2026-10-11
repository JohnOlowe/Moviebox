/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import com.transsion.api.gateway.utils.ThreadManager$SerialExecutor;

public class ThreadManager$SerialExecutor$1
implements Runnable {
    public final /* synthetic */ ThreadManager$SerialExecutor this$0;
    public final /* synthetic */ Runnable val$r;

    public ThreadManager$SerialExecutor$1(ThreadManager$SerialExecutor threadManager$SerialExecutor, Runnable runnable2) {
        this.this$0 = threadManager$SerialExecutor;
        this.val$r = runnable2;
    }

    public void run() {
        try {
            Runnable runnable2 = this.val$r;
            runnable2.run();
            return;
        }
        finally {
            this.this$0.scheduleNext();
        }
    }
}


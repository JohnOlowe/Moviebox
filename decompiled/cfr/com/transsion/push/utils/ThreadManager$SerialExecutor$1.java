/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.push.utils.ThreadManager$SerialExecutor;

class ThreadManager$SerialExecutor$1
implements Runnable {
    final /* synthetic */ ThreadManager$SerialExecutor this$0;
    final /* synthetic */ Runnable val$r;

    ThreadManager$SerialExecutor$1(ThreadManager$SerialExecutor threadManager$SerialExecutor, Runnable runnable2) {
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
            this.this$0.a();
        }
    }
}


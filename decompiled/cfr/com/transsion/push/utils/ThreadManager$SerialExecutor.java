/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.push.utils.ThreadManager;
import com.transsion.push.utils.ThreadManager$SerialExecutor$1;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;

class ThreadManager$SerialExecutor
implements Executor {
    final Queue a;
    Runnable b;

    private ThreadManager$SerialExecutor() {
        LinkedList linkedList;
        this.a = linkedList = new LinkedList();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void a() {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        Object object = this.a;
                        object = object.poll();
                        this.b = object = (Runnable)object;
                        if (object == null) break block4;
                        object = ThreadManager.a();
                        Runnable runnable2 = this.b;
                        object.execute(runnable2);
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void execute(Runnable runnable2) {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        Queue queue = this.a;
                        ThreadManager$SerialExecutor$1 threadManager$SerialExecutor$1 = new ThreadManager$SerialExecutor$1(this, runnable2);
                        queue.offer(threadManager$SerialExecutor$1);
                        runnable2 = this.b;
                        if (runnable2 != null) break block4;
                        this.a();
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }
}


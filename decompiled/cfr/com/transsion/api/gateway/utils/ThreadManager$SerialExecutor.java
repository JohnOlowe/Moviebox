/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import com.transsion.api.gateway.utils.ThreadManager;
import com.transsion.api.gateway.utils.ThreadManager$1;
import com.transsion.api.gateway.utils.ThreadManager$SerialExecutor$1;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;

public class ThreadManager$SerialExecutor
implements Executor {
    public Runnable mActive;
    public final Queue mTasks;

    private ThreadManager$SerialExecutor() {
        LinkedList linkedList;
        this.mTasks = linkedList = new LinkedList();
    }

    public /* synthetic */ ThreadManager$SerialExecutor(ThreadManager$1 threadManager$1) {
        this();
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
                        Queue queue = this.mTasks;
                        ThreadManager$SerialExecutor$1 threadManager$SerialExecutor$1 = new ThreadManager$SerialExecutor$1(this, runnable2);
                        queue.offer(threadManager$SerialExecutor$1);
                        runnable2 = this.mActive;
                        if (runnable2 != null) break block4;
                        this.scheduleNext();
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
    public void scheduleNext() {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        Object object = this.mTasks;
                        object = object.poll();
                        this.mActive = object = (Runnable)object;
                        if (object == null) break block4;
                        object = ThreadManager.access$400();
                        Runnable runnable2 = this.mActive;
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
}


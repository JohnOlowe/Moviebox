/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadManager$GatewayThreadFactory
implements ThreadFactory {
    private static final AtomicInteger poolNumber;
    private final ThreadGroup group;
    private final String namePrefix;
    private final AtomicInteger threadNumber;

    static {
        AtomicInteger atomicInteger;
        poolNumber = atomicInteger = new AtomicInteger(1);
    }

    public ThreadManager$GatewayThreadFactory() {
        int n8 = 1;
        Object object = new AtomicInteger(n8);
        this.threadNumber = object;
        object = System.getSecurityManager();
        object = object != null ? ((SecurityManager)object).getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.group = object;
        object = new StringBuilder();
        ((StringBuilder)object).append("gateway-pool-");
        n8 = poolNumber.getAndIncrement();
        ((StringBuilder)object).append(n8);
        this.namePrefix = object = ((StringBuilder)object).toString();
    }

    public Thread newThread(Runnable runnable2) {
        int n8;
        Thread thread;
        ThreadGroup threadGroup = this.group;
        Object object = new StringBuilder();
        Object object2 = this.namePrefix;
        ((StringBuilder)object).append((String)object2);
        int n9 = this.threadNumber.getAndIncrement();
        ((StringBuilder)object).append(n9);
        String string2 = ((StringBuilder)object).toString();
        long l8 = 0L;
        object = thread;
        object2 = runnable2;
        thread = new Thread(threadGroup, runnable2, string2, l8);
        int n10 = thread.isDaemon();
        if (n10 != 0) {
            n10 = 0;
            runnable2 = null;
            thread.setDaemon(false);
        }
        if ((n10 = thread.getPriority()) != (n8 = 5)) {
            thread.setPriority(n8);
        }
        return thread;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

class ThreadManager$f
implements ThreadFactory {
    private static final AtomicInteger d;
    private final ThreadGroup a;
    private final AtomicInteger b;
    private final String c;

    static {
        AtomicInteger atomicInteger;
        d = atomicInteger = new AtomicInteger(1);
    }

    ThreadManager$f() {
        int n8 = 1;
        Object object = new AtomicInteger(n8);
        this.b = object;
        object = System.getSecurityManager();
        object = object != null ? ((SecurityManager)object).getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.a = object;
        object = new StringBuilder();
        ((StringBuilder)object).append("tpush-pool-");
        n8 = d.getAndIncrement();
        ((StringBuilder)object).append(n8);
        this.c = object = ((StringBuilder)object).toString();
    }

    public Thread newThread(Runnable runnable2) {
        int n8;
        Thread thread;
        ThreadGroup threadGroup = this.a;
        Object object = new StringBuilder();
        Object object2 = this.c;
        ((StringBuilder)object).append((String)object2);
        int n9 = this.b.getAndIncrement();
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


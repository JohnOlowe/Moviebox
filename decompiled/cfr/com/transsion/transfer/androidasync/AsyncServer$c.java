/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

class AsyncServer$c
implements ThreadFactory {
    private final ThreadGroup a;
    private final AtomicInteger b;
    private final String c;

    AsyncServer$c(String string2) {
        int n8 = 1;
        Object object = new AtomicInteger(n8);
        this.b = object;
        object = System.getSecurityManager();
        object = object != null ? ((SecurityManager)object).getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.a = object;
        this.c = string2;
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


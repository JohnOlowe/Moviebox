/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import java.util.concurrent.ThreadFactory;

class athena$aethna
implements ThreadFactory {
    private athena$aethna() {
    }

    public Thread newThread(Runnable runnable2) {
        Thread thread = new Thread(runnable2, "Athena Dispatcher");
        thread.setDaemon(false);
        return thread;
    }
}


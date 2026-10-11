/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer$Scheduled;
import java.util.Comparator;

class AsyncServer$Scheduler
implements Comparator {
    public static AsyncServer$Scheduler INSTANCE;

    static {
        AsyncServer$Scheduler asyncServer$Scheduler;
        INSTANCE = asyncServer$Scheduler = new AsyncServer$Scheduler();
    }

    private AsyncServer$Scheduler() {
    }

    public int compare(AsyncServer$Scheduled asyncServer$Scheduled, AsyncServer$Scheduled asyncServer$Scheduled2) {
        long l8 = asyncServer$Scheduled.time;
        long l9 = asyncServer$Scheduled2.time;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            return 0;
        }
        long l12 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l12 > 0) {
            return 1;
        }
        return -1;
    }
}


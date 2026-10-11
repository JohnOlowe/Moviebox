/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import com.transsion.startup.pref.anr.ANRWatchDog;

class ANRWatchDog$4
implements Runnable {
    final /* synthetic */ ANRWatchDog this$0;

    ANRWatchDog$4(ANRWatchDog aNRWatchDog) {
        this.this$0 = aNRWatchDog;
    }

    public void run() {
        ANRWatchDog.b(this.this$0, 0L);
        ANRWatchDog.a(this.this$0, false);
    }
}


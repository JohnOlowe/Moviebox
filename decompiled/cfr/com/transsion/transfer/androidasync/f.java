/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.x;

public final class f
implements Runnable {
    public final /* synthetic */ x a;

    public /* synthetic */ f(x x8) {
        this.a = x8;
    }

    public final void run() {
        AsyncServer.d(this.a);
    }
}


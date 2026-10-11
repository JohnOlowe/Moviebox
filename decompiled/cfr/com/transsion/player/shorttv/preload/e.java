/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import com.transsion.player.shorttv.preload.g;

public final class e
implements Runnable {
    public final /* synthetic */ g a;
    public final /* synthetic */ int b;

    public /* synthetic */ e(g g9, int n8) {
        this.a = g9;
        this.b = n8;
    }

    public final void run() {
        g g9 = this.a;
        int n8 = this.b;
        g.a(g9, n8);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.d;

public final class q
implements Runnable {
    public final /* synthetic */ d a;

    public /* synthetic */ q(d d9) {
        this.a = d9;
    }

    public final void run() {
        PlaybackInterceptionManager.l(this.a);
    }
}


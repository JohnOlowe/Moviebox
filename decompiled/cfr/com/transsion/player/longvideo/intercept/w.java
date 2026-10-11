/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.d;

public final class w
implements Runnable {
    public final /* synthetic */ d a;

    public /* synthetic */ w(d d9) {
        this.a = d9;
    }

    public final void run() {
        PlaybackInterceptionManager.n(this.a);
    }
}


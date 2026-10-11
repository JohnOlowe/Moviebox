/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.d;

public final class o
implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ PlaybackInterceptionManager b;

    public /* synthetic */ o(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        this.a = d9;
        this.b = playbackInterceptionManager;
    }

    public final void run() {
        d d9 = this.a;
        PlaybackInterceptionManager playbackInterceptionManager = this.b;
        PlaybackInterceptionManager.h(d9, playbackInterceptionManager);
    }
}


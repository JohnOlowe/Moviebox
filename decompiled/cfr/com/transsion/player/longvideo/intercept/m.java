/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.d;

public final class m
implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ PlaybackInterceptionManager b;

    public /* synthetic */ m(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        this.a = d9;
        this.b = playbackInterceptionManager;
    }

    public final void run() {
        d d9 = this.a;
        PlaybackInterceptionManager playbackInterceptionManager = this.b;
        PlaybackInterceptionManager.i(d9, playbackInterceptionManager);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$c;
import com.transsion.player.longvideo.intercept.d;

public final class a0
implements Runnable {
    public final /* synthetic */ PlaybackInterceptAdView a;
    public final /* synthetic */ d b;

    public /* synthetic */ a0(PlaybackInterceptAdView playbackInterceptAdView, d d9) {
        this.a = playbackInterceptAdView;
        this.b = d9;
    }

    public final void run() {
        PlaybackInterceptAdView playbackInterceptAdView = this.a;
        d d9 = this.b;
        PlaybackInterceptionManager$c.g(playbackInterceptAdView, d9);
    }
}


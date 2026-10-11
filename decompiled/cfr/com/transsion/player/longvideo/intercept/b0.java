/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$e;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView;
import com.transsion.player.longvideo.intercept.d;

public final class b0
implements Runnable {
    public final /* synthetic */ VideoContentInterceptView a;
    public final /* synthetic */ PlaybackInterceptAdView b;
    public final /* synthetic */ d c;
    public final /* synthetic */ PlaybackInterceptionManager d;

    public /* synthetic */ b0(VideoContentInterceptView videoContentInterceptView, PlaybackInterceptAdView playbackInterceptAdView, d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        this.a = videoContentInterceptView;
        this.b = playbackInterceptAdView;
        this.c = d9;
        this.d = playbackInterceptionManager;
    }

    public final void run() {
        VideoContentInterceptView videoContentInterceptView = this.a;
        PlaybackInterceptAdView playbackInterceptAdView = this.b;
        d d9 = this.c;
        PlaybackInterceptionManager playbackInterceptionManager = this.d;
        PlaybackInterceptionManager$e.g(videoContentInterceptView, playbackInterceptAdView, d9, playbackInterceptionManager);
    }
}


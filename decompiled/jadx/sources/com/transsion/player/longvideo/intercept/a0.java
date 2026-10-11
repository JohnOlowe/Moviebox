package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;

/* compiled from: source */
public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptAdView f56999a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f57000b;

    public /* synthetic */ a0(PlaybackInterceptAdView playbackInterceptAdView, d dVar) {
        this.f56999a = playbackInterceptAdView;
        this.f57000b = dVar;
    }

    public final void run() {
        PlaybackInterceptionManager.c.h(this.f56999a, this.f57000b);
    }
}

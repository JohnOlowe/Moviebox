package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;

/* compiled from: source */
public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptAdView f57063a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f57064b;

    public /* synthetic */ z(PlaybackInterceptAdView playbackInterceptAdView, d dVar) {
        this.f57063a = playbackInterceptAdView;
        this.f57064b = dVar;
    }

    public final void run() {
        PlaybackInterceptionManager.b.h(this.f57063a, this.f57064b);
    }
}

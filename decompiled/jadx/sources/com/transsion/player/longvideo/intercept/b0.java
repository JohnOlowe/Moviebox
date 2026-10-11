package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;

/* compiled from: source */
public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoContentInterceptView f57002a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptAdView f57003b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d f57004c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57005d;

    public /* synthetic */ b0(VideoContentInterceptView videoContentInterceptView, PlaybackInterceptAdView playbackInterceptAdView, d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57002a = videoContentInterceptView;
        this.f57003b = playbackInterceptAdView;
        this.f57004c = dVar;
        this.f57005d = playbackInterceptionManager;
    }

    public final void run() {
        PlaybackInterceptionManager.e.h(this.f57002a, this.f57003b, this.f57004c, this.f57005d);
    }
}

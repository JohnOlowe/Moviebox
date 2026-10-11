package com.transsion.player.longvideo.intercept;

/* compiled from: source */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f57047a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57048b;

    public /* synthetic */ n(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57047a = dVar;
        this.f57048b = playbackInterceptionManager;
    }

    public final void run() {
        PlaybackInterceptionManager.J(this.f57047a, this.f57048b);
    }
}

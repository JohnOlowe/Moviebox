package com.transsion.player.longvideo.intercept;

/* compiled from: source */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f57050a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57051b;

    public /* synthetic */ o(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57050a = dVar;
        this.f57051b = playbackInterceptionManager;
    }

    public final void run() {
        PlaybackInterceptionManager.K(this.f57050a, this.f57051b);
    }
}

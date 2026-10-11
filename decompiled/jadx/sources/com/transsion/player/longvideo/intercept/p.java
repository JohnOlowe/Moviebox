package com.transsion.player.longvideo.intercept;

/* compiled from: source */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f57053a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57054b;

    public /* synthetic */ p(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57053a = dVar;
        this.f57054b = playbackInterceptionManager;
    }

    public final void run() {
        PlaybackInterceptionManager.L(this.f57053a, this.f57054b);
    }
}

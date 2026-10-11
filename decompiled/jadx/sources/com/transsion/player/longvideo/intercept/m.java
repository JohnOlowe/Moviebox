package com.transsion.player.longvideo.intercept;

/* compiled from: source */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f57045a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackInterceptionManager f57046b;

    public /* synthetic */ m(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        this.f57045a = dVar;
        this.f57046b = playbackInterceptionManager;
    }

    public final void run() {
        PlaybackInterceptionManager.I(this.f57045a, this.f57046b);
    }
}

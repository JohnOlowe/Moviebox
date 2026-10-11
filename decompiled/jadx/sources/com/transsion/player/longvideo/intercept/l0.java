package com.transsion.player.longvideo.intercept;

import com.transsion.player.ui.longvideo.a;
import ho.j;

/* compiled from: source */
public final /* synthetic */ class l0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f57042a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f57043b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f57044c;

    public /* synthetic */ l0(j jVar, d dVar, a aVar) {
        this.f57042a = jVar;
        this.f57043b = dVar;
        this.f57044c = aVar;
    }

    public final void run() {
        VideoContentInterceptManager.m(this.f57042a, this.f57043b, this.f57044c);
    }
}

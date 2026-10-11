package com.transsion.player.longvideo.intercept;

import com.transsion.player.ui.longvideo.a;
import ho.j;

/* compiled from: source */
public final /* synthetic */ class k0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f57038a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f57039b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f57040c;

    public /* synthetic */ k0(j jVar, d dVar, a aVar) {
        this.f57038a = jVar;
        this.f57039b = dVar;
        this.f57040c = aVar;
    }

    public final void run() {
        VideoContentInterceptManager.l(this.f57038a, this.f57039b, this.f57040c);
    }
}

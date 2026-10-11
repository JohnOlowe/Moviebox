package com.transsion.audio.view;

/* compiled from: source */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FloatingMagnetView f52252a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f52253b;

    public /* synthetic */ c(FloatingMagnetView floatingMagnetView, boolean z10) {
        this.f52252a = floatingMagnetView;
        this.f52253b = z10;
    }

    public final void run() {
        this.f52252a.e(this.f52253b);
    }
}

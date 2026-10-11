package com.transsion.postdetail.ui.fragment;

/* compiled from: source */
public final /* synthetic */ class v5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoFragment f58729a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f58730b;

    public /* synthetic */ v5(VideoFragment videoFragment, int i11) {
        this.f58729a = videoFragment;
        this.f58730b = i11;
    }

    public final void run() {
        VideoFragment.scrollToPosition$lambda$31(this.f58729a, this.f58730b);
    }
}

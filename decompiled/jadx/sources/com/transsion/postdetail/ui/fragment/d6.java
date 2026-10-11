package com.transsion.postdetail.ui.fragment;

/* compiled from: source */
public final /* synthetic */ class d6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoFragment f58562a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Integer f58563b;

    public /* synthetic */ d6(VideoFragment videoFragment, Integer num) {
        this.f58562a = videoFragment;
        this.f58563b = num;
    }

    public final void run() {
        VideoFragment.observeRemoveVideo$lambda$18$lambda$17(this.f58562a, this.f58563b);
    }
}

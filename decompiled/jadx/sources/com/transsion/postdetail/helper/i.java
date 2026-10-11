package com.transsion.postdetail.helper;

import androidx.fragment.app.FragmentActivity;

/* compiled from: source */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f57764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ShortTvImmVideoHelper f57765b;

    public /* synthetic */ i(FragmentActivity fragmentActivity, ShortTvImmVideoHelper shortTvImmVideoHelper) {
        this.f57764a = fragmentActivity;
        this.f57765b = shortTvImmVideoHelper;
    }

    public final void run() {
        ShortTvImmVideoHelper.q(this.f57764a, this.f57765b);
    }
}

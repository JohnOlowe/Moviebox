package com.transsion.postdetail.helper;

import androidx.fragment.app.FragmentActivity;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f57756a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImmVideoHelper f57757b;

    public /* synthetic */ d(FragmentActivity fragmentActivity, ImmVideoHelper immVideoHelper) {
        this.f57756a = fragmentActivity;
        this.f57757b = immVideoHelper;
    }

    public final void run() {
        ImmVideoHelper.l(this.f57756a, this.f57757b);
    }
}

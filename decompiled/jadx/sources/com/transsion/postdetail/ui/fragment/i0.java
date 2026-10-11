package com.transsion.postdetail.ui.fragment;

import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalVideoDetailFragment f58615a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f58616b;

    public /* synthetic */ i0(LocalVideoDetailFragment localVideoDetailFragment, Ref.LongRef longRef) {
        this.f58615a = localVideoDetailFragment;
        this.f58616b = longRef;
    }

    public final void run() {
        LocalVideoDetailFragment.p3(this.f58615a, this.f58616b);
    }
}

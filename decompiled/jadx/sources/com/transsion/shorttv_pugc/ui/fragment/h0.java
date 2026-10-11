package com.transsion.shorttv_pugc.ui.fragment;

import androidx.recyclerview.widget.LinearLayoutManager;

/* compiled from: source */
public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f66473a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f66474b;

    public /* synthetic */ h0(LinearLayoutManager linearLayoutManager, int i11) {
        this.f66473a = linearLayoutManager;
        this.f66474b = i11;
    }

    public final void run() {
        ShotTvDialogListFragment.z0(this.f66473a, this.f66474b);
    }
}

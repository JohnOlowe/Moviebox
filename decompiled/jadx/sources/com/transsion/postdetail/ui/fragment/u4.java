package com.transsion.postdetail.ui.fragment;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class u4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f58721a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RoomPostNearbyFragment f58722b;

    public /* synthetic */ u4(View view, RoomPostNearbyFragment roomPostNearbyFragment) {
        this.f58721a = view;
        this.f58722b = roomPostNearbyFragment;
    }

    public final void run() {
        RoomPostNearbyFragment.addLocationHeaderView$lambda$11$lambda$10(this.f58721a, this.f58722b);
    }
}

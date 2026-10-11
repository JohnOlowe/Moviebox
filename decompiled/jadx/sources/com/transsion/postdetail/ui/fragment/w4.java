package com.transsion.postdetail.ui.fragment;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class w4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomPostNearbyFragment f58735a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f58736b;

    public /* synthetic */ w4(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        this.f58735a = roomPostNearbyFragment;
        this.f58736b = view;
    }

    public final void run() {
        RoomPostNearbyFragment.checkToShowEmptyView$lambda$16(this.f58735a, this.f58736b);
    }
}

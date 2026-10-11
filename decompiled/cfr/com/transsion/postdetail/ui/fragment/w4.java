/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment;

public final class w4
implements Runnable {
    public final /* synthetic */ RoomPostNearbyFragment a;
    public final /* synthetic */ View b;

    public /* synthetic */ w4(RoomPostNearbyFragment roomPostNearbyFragment, View view) {
        this.a = roomPostNearbyFragment;
        this.b = view;
    }

    public final void run() {
        RoomPostNearbyFragment roomPostNearbyFragment = this.a;
        View view = this.b;
        RoomPostNearbyFragment.E0(roomPostNearbyFragment, view);
    }
}


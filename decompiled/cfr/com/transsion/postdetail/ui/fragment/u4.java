/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment;

public final class u4
implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ RoomPostNearbyFragment b;

    public /* synthetic */ u4(View view, RoomPostNearbyFragment roomPostNearbyFragment) {
        this.a = view;
        this.b = roomPostNearbyFragment;
    }

    public final void run() {
        View view = this.a;
        RoomPostNearbyFragment roomPostNearbyFragment = this.b;
        RoomPostNearbyFragment.L0(view, roomPostNearbyFragment);
    }
}


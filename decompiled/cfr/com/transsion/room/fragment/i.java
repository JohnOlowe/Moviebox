/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.transsion.room.fragment.RoomDetailFragment;

public final class i
implements AppBarLayout$g {
    public final /* synthetic */ RoomDetailFragment a;

    public /* synthetic */ i(RoomDetailFragment roomDetailFragment) {
        this.a = roomDetailFragment;
    }

    public final void onOffsetChanged(AppBarLayout appBarLayout, int n8) {
        RoomDetailFragment.q0(this.a, appBarLayout, n8);
    }
}


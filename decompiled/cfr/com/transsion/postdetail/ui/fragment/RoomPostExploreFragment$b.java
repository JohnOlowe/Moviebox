/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import ak.q;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;

public final class RoomPostExploreFragment$b
implements q {
    final /* synthetic */ RoomPostExploreFragment a;

    RoomPostExploreFragment$b(RoomPostExploreFragment roomPostExploreFragment) {
        this.a = roomPostExploreFragment;
    }

    public void a(int n8) {
        RoomPostExploreFragment roomPostExploreFragment = this.a;
        int n9 = RoomPostExploreFragment.access$getCurExposurePosition$p(roomPostExploreFragment);
        if (n9 < n8) {
            roomPostExploreFragment = this.a;
            RoomPostExploreFragment.access$setCurExposurePosition$p(roomPostExploreFragment, n8);
        }
    }
}


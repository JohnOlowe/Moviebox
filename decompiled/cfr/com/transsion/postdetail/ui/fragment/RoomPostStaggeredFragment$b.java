/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import ak.q;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment;

public final class RoomPostStaggeredFragment$b
implements q {
    final /* synthetic */ RoomPostStaggeredFragment a;

    RoomPostStaggeredFragment$b(RoomPostStaggeredFragment roomPostStaggeredFragment) {
        this.a = roomPostStaggeredFragment;
    }

    public void a(int n8) {
        RoomPostStaggeredFragment roomPostStaggeredFragment = this.a;
        int n9 = RoomPostStaggeredFragment.access$getCurExposurePosition$p(roomPostStaggeredFragment);
        if (n9 < n8) {
            roomPostStaggeredFragment = this.a;
            RoomPostStaggeredFragment.access$setCurExposurePosition$p(roomPostStaggeredFragment, n8);
        }
    }
}


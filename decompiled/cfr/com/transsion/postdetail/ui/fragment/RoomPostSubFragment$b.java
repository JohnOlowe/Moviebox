/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import ak.q;
import com.transsion.postdetail.ui.fragment.RoomPostSubFragment;

public final class RoomPostSubFragment$b
implements q {
    final /* synthetic */ RoomPostSubFragment a;

    RoomPostSubFragment$b(RoomPostSubFragment roomPostSubFragment) {
        this.a = roomPostSubFragment;
    }

    public void a(int n8) {
        RoomPostSubFragment roomPostSubFragment = this.a;
        int n9 = RoomPostSubFragment.access$getCurExposurePosition$p(roomPostSubFragment);
        if (n9 < n8) {
            roomPostSubFragment = this.a;
            RoomPostSubFragment.access$setCurExposurePosition$p(roomPostSubFragment, n8);
        }
    }
}


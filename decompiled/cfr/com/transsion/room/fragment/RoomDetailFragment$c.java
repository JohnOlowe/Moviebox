/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.room.fragment.RoomDetailFragment;

public final class RoomDetailFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ RoomDetailFragment a;

    RoomDetailFragment$c(RoomDetailFragment roomDetailFragment) {
        this.a = roomDetailFragment;
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        RoomDetailFragment.A0(this.a, n8);
    }
}


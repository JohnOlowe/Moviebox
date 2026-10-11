/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import bq.q;
import com.transsion.room.fragment.RoomHomeFragment;

public final class RoomHomeFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ RoomHomeFragment a;

    RoomHomeFragment$c(RoomHomeFragment roomHomeFragment) {
        this.a = roomHomeFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = (q)this.a.getMViewBinding();
        if (object != null && (object = ((q)object).d) != null) {
            RoomHomeFragment roomHomeFragment;
            RoomHomeFragment roomHomeFragment2 = this.a;
            int n9 = RoomHomeFragment.R0(roomHomeFragment2);
            int n10 = 0;
            if (n8 == n9 && (n8 = (int)(RoomHomeFragment.S0(roomHomeFragment = this.a) ? 1 : 0)) != 0) {
                n8 = 1;
            } else {
                n8 = 0;
                roomHomeFragment = null;
            }
            if (n8 == 0) {
                n10 = 8;
            }
            ((View)object).setVisibility(n10);
        }
    }
}


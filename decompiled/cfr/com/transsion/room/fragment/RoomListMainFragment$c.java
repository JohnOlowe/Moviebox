/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import bq.s;
import com.transsion.room.fragment.RoomListMainFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class RoomListMainFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ RoomListMainFragment a;

    RoomListMainFragment$c(RoomListMainFragment roomListMainFragment) {
        this.a = roomListMainFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (s)this.a.getMViewBinding();
        if (object != null && (object = ((s)object).e) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (s)this.a.getMViewBinding();
        if (object != null && (object = ((s)object).e) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = (s)this.a.getMViewBinding();
        if (object != null && (object = ((s)object).e) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        RoomListMainFragment.d0(this.a, n8);
    }
}


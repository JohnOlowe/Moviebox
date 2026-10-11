/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.room.fragment.RoomBaseFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class RoomBaseFragment$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ RoomBaseFragment a;

    RoomBaseFragment$b(RoomBaseFragment roomBaseFragment) {
        this.a = roomBaseFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        MagicIndicator magicIndicator = this.a.u0();
        if (magicIndicator != null) {
            magicIndicator.onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        MagicIndicator magicIndicator = this.a.u0();
        if (magicIndicator != null) {
            magicIndicator.onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        MagicIndicator magicIndicator = this.a.u0();
        if (magicIndicator != null) {
            magicIndicator.onPageSelected(n8);
        }
        this.a.v0(n8);
        this.a.w0(n8);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class UGCDownloadedTabFragment$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ UGCDownloadedTabFragment a;

    UGCDownloadedTabFragment$b(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
        this.a = uGCDownloadedTabFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        this.a.s0(n8);
        MagicIndicator magicIndicator = this.a.r0();
        if (magicIndicator != null) {
            magicIndicator.onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        MagicIndicator magicIndicator = this.a.r0();
        if (magicIndicator != null) {
            magicIndicator.onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        MagicIndicator magicIndicator = this.a.r0();
        if (magicIndicator != null) {
            magicIndicator.onPageSelected(n8);
        }
        UGCDownloadedTabFragment.C0(this.a, n8);
        this.a.t0(n8);
    }
}


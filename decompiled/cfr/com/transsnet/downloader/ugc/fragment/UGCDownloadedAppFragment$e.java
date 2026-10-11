/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.p0;

public final class UGCDownloadedAppFragment$e
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ UGCDownloadedAppFragment a;

    UGCDownloadedAppFragment$e(UGCDownloadedAppFragment uGCDownloadedAppFragment) {
        this.a = uGCDownloadedAppFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (p0)this.a.getMViewBinding();
        if (object != null && (object = ((p0)object).d) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (p0)this.a.getMViewBinding();
        if (object != null && (object = ((p0)object).d) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = (p0)this.a.getMViewBinding();
        if (object != null && (object = ((p0)object).d) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        UGCDownloadedAppFragment.k0(this.a, n8);
    }
}


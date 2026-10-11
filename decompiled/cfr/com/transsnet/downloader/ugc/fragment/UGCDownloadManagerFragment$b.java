/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;
import py.o0;

public final class UGCDownloadManagerFragment$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ UGCDownloadManagerFragment a;

    UGCDownloadManagerFragment$b(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        this.a = uGCDownloadManagerFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (o0)this.a.getMViewBinding();
        if (object != null && (object = ((o0)object).f) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (o0)this.a.getMViewBinding();
        if (object != null && (object = ((o0)object).f) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = (o0)this.a.getMViewBinding();
        if (object != null && (object = ((o0)object).f) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        UGCDownloadManagerFragment.j0(this.a, n8);
    }
}


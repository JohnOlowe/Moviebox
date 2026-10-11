/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import fu.f;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class SubtitleSearchDownloadFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ SubtitleSearchDownloadFragment a;

    SubtitleSearchDownloadFragment$c(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        this.a = subtitleSearchDownloadFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (f)this.a.getMViewBinding();
        if (object != null && (object = ((f)object).e) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (f)this.a.getMViewBinding();
        if (object != null && (object = ((f)object).e) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = (f)this.a.getMViewBinding();
        if (object != null && (object = ((f)object).e) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        SubtitleSearchDownloadFragment.q0(this.a, n8);
    }
}


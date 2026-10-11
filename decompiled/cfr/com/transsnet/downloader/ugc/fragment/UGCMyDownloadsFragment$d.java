/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment;
import lg.a;
import lg.a$a;
import py.r0;

public final class UGCMyDownloadsFragment$d
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ r0 a;
    final /* synthetic */ UGCMyDownloadsFragment b;

    UGCMyDownloadsFragment$d(r0 r02, UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        this.a = r02;
        this.b = uGCMyDownloadsFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        this.a.b.onPageScrollStateChanged(n8);
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        this.a.b.onPageScrolled(n8, f9, n9);
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        this.a.b.onPageSelected(n8);
        UGCMyDownloadsFragment.e0(this.b, n8);
        a$a a$a = lg.a.a;
        String string2 = UGCMyDownloadsFragment.c0(this.b);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPageSelected: ");
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }
}


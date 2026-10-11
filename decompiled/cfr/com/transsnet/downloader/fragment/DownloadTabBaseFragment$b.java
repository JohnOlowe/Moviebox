/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsnet.downloader.fragment.DownloadTabBaseFragment;
import com.transsnet.downloader.widget.FileManagerTabTitleView;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class DownloadTabBaseFragment$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ DownloadTabBaseFragment a;

    DownloadTabBaseFragment$b(DownloadTabBaseFragment downloadTabBaseFragment) {
        this.a = downloadTabBaseFragment;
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
        FileManagerTabTitleView fileManagerTabTitleView;
        super.onPageSelected(n8);
        Object object = this.a.r0();
        if (object != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        this.a.y0(n8);
        object = this.a;
        ((DownloadTabBaseFragment)object).t0(n8);
        int n9 = 2;
        if (n8 == n9 && (fileManagerTabTitleView = this.a.l0()) != null) {
            n9 = 0;
            object = null;
            fileManagerTabTitleView.setDotVisibility(false);
        }
    }
}


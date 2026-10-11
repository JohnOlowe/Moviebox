/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;

public final class DownloadReDetectorShortTVFragment$b
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ DownloadReDetectorShortTVFragment a;

    DownloadReDetectorShortTVFragment$b(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        this.a = downloadReDetectorShortTVFragment;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
    }

    public void onTabSelected(TabLayout$Tab tabLayout$Tab) {
        DownloadReDetectorShortTVFragment.l1(this.a, tabLayout$Tab);
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
    }
}


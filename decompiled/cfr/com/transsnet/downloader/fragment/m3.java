/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator$TabConfigurationStrategy;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment;

public final class m3
implements TabLayoutMediator$TabConfigurationStrategy {
    public final /* synthetic */ DownloadReDetectorMultiFragment a;

    public /* synthetic */ m3(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        this.a = downloadReDetectorMultiFragment;
    }

    public final void onConfigureTab(TabLayout$Tab tabLayout$Tab, int n8) {
        DownloadReDetectorMultiFragment.P0(this.a, tabLayout$Tab, n8);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment;
import kotlin.jvm.internal.Intrinsics;

public final class TvDownloadWebLinkFragment$c
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ TvDownloadWebLinkFragment a;

    TvDownloadWebLinkFragment$c(TvDownloadWebLinkFragment tvDownloadWebLinkFragment) {
        this.a = tvDownloadWebLinkFragment;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
        Intrinsics.h(tabLayout$Tab, "tab");
    }

    public void onTabSelected(TabLayout$Tab tabLayout$Tab) {
        Intrinsics.h(tabLayout$Tab, "tab");
        TvDownloadWebLinkFragment tvDownloadWebLinkFragment = this.a;
        int n8 = tabLayout$Tab.getPosition();
        TvDownloadWebLinkFragment.c0(tvDownloadWebLinkFragment, n8);
        TvDownloadWebLinkFragment.e0(this.a, tabLayout$Tab, true);
        TvDownloadWebLinkFragment.d0(this.a);
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
        Intrinsics.h(tabLayout$Tab, "tab");
        TvDownloadWebLinkFragment.e0(this.a, tabLayout$Tab, false);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;

public final class ShortTVDownloadReFragment$b
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ ShortTVDownloadReFragment a;

    ShortTVDownloadReFragment$b(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        this.a = shortTVDownloadReFragment;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
    }

    public void onTabSelected(TabLayout$Tab tabLayout$Tab) {
        ShortTVDownloadReFragment.H0(this.a, tabLayout$Tab);
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
    }
}


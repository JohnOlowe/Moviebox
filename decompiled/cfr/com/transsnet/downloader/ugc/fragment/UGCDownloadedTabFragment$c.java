/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment;

public final class UGCDownloadedTabFragment$c
extends FragmentStateAdapter {
    final /* synthetic */ UGCDownloadedTabFragment a;

    UGCDownloadedTabFragment$c(UGCDownloadedTabFragment uGCDownloadedTabFragment) {
        this.a = uGCDownloadedTabFragment;
        super(uGCDownloadedTabFragment);
    }

    public Fragment createFragment(int n8) {
        return this.a.d0(n8);
    }

    public int getItemCount() {
        return UGCDownloadedTabFragment.B0(this.a).size();
    }
}


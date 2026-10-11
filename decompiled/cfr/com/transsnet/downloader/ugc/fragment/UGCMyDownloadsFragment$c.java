/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import ak.o;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment;

public final class UGCMyDownloadsFragment$c
extends FragmentStateAdapter {
    final /* synthetic */ UGCMyDownloadsFragment a;

    UGCMyDownloadsFragment$c(UGCMyDownloadsFragment uGCMyDownloadsFragment) {
        this.a = uGCMyDownloadsFragment;
        super(uGCMyDownloadsFragment);
    }

    public Fragment createFragment(int n8) {
        Object object;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                object = UGCDownloadingListFragment.o.a();
            } else {
                object = o.a;
                n8 = ((o)object).i() ? 1 : 0;
                if (n8 != 0) {
                    object = UGCDownloadedAppFragment.o;
                    String string2 = UGCMyDownloadsFragment.b0(this.a);
                    object = ((UGCDownloadedAppFragment$a)object).a(string2);
                } else {
                    object = UGCDownloadedTabFragment.n;
                    String string3 = UGCMyDownloadsFragment.b0(this.a);
                    object = ((UGCDownloadedTabFragment$a)object).a(string3);
                }
            }
        } else {
            object = UGCDownloadingListFragment.o.a();
        }
        return object;
    }

    public int getItemCount() {
        return UGCMyDownloadsFragment.d0(this.a).size();
    }
}


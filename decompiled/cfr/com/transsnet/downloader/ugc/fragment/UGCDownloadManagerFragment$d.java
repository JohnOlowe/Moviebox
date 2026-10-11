/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import ak.o;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedTabFragment$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment;
import hj.b;

public final class UGCDownloadManagerFragment$d
extends FragmentStateAdapter {
    final /* synthetic */ UGCDownloadManagerFragment a;
    final /* synthetic */ boolean b;

    UGCDownloadManagerFragment$d(UGCDownloadManagerFragment uGCDownloadManagerFragment, boolean bl) {
        this.a = uGCDownloadManagerFragment;
        this.b = bl;
        super(uGCDownloadManagerFragment);
    }

    public Fragment createFragment(int n8) {
        Object object;
        boolean n9 = this.b;
        if (n9 && n8 == 0) {
            object = UGCDownloadingListFragment.o.a();
        } else {
            object = this.a.getLogViewConfig();
            int n10 = 1;
            if (object == null || (n8 = (int)(((b)object).i() ? 1 : 0)) != n10) {
                object = this.a.getLogViewConfig();
                if (object != null) {
                    ((b)object).k(n10 != 0);
                }
                object = this.a;
                UGCDownloadManagerFragment.g0((UGCDownloadManagerFragment)object);
            }
            object = UGCDownloadManagerFragment.h0(this.a);
            Object object2 = o.a;
            boolean bl = ((o)object2).i();
            if (bl) {
                object2 = UGCDownloadedAppFragment.o;
                object = ((UGCDownloadedAppFragment$a)object2).a((String)object);
            } else {
                object2 = UGCDownloadedTabFragment.n;
                object = ((UGCDownloadedTabFragment$a)object2).a((String)object);
            }
        }
        return object;
    }

    public int getItemCount() {
        return UGCDownloadManagerFragment.i0(this.a).size();
    }
}


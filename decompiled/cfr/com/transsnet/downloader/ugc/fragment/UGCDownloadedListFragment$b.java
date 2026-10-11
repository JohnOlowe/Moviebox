/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.adapter.u0$b$a;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment;
import com.transsnet.downloader.viewmodel.DownloadViewModel;

public final class UGCDownloadedListFragment$b
implements u0$b {
    final /* synthetic */ UGCDownloadedListFragment a;

    UGCDownloadedListFragment$b(UGCDownloadedListFragment uGCDownloadedListFragment) {
        this.a = uGCDownloadedListFragment;
    }

    public void a(int n8, int n9) {
        n8 = 4;
        if (n9 == n8) {
            DownloadViewModel downloadViewModel = this.a.x0();
            n9 = 1;
            DownloadViewModel.N(downloadViewModel, false, n9, null);
        }
    }

    public void b(int n8, int n9, int n10, boolean bl) {
        u0$b$a.a(this, n8, n9, n10, bl);
    }
}


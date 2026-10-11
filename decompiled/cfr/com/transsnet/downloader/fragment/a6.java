/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadingListFragment;
import com.transsnet.downloader.fragment.DownloadingListFragment$b;

public final class a6
implements Runnable {
    public final /* synthetic */ DownloadingListFragment a;

    public /* synthetic */ a6(DownloadingListFragment downloadingListFragment) {
        this.a = downloadingListFragment;
    }

    public final void run() {
        DownloadingListFragment$b.i(this.a);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.transsnet.downloader.fragment.DownloadingListFragment;

public final class u5
implements View.OnClickListener {
    public final /* synthetic */ DownloadingListFragment a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u5(DownloadingListFragment downloadingListFragment, boolean bl, boolean bl2) {
        this.a = downloadingListFragment;
        this.b = bl;
        this.c = bl2;
    }

    public final void onClick(View view) {
        DownloadingListFragment downloadingListFragment = this.a;
        boolean bl = this.b;
        boolean bl2 = this.c;
        DownloadingListFragment.G0(downloadingListFragment, bl, bl2, view);
    }
}


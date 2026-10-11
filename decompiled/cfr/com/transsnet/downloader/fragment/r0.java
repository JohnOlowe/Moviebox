/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsnet.downloader.fragment.DownloadMultiListFragment;

public final class r0
implements View.OnClickListener {
    public final /* synthetic */ DownloadMultiListFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ r0(DownloadMultiListFragment downloadMultiListFragment, DefaultView defaultView) {
        this.a = downloadMultiListFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        DownloadMultiListFragment downloadMultiListFragment = this.a;
        DefaultView defaultView = this.b;
        DownloadMultiListFragment.H0(downloadMultiListFragment, defaultView, view);
    }
}


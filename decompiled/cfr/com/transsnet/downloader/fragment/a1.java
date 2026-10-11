/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.adapter.v0;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import p6.b;

public final class a1
implements b {
    public final /* synthetic */ DownloadPanelFragment a;
    public final /* synthetic */ v0 b;

    public /* synthetic */ a1(DownloadPanelFragment downloadPanelFragment, v0 v02) {
        this.a = downloadPanelFragment;
        this.b = v02;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        v0 v02 = this.b;
        DownloadPanelFragment.f0(downloadPanelFragment, v02, baseQuickAdapter, view, n8);
    }
}


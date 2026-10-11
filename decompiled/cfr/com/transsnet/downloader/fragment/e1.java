/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadPanelFragment;
import java.util.List;

public final class e1
implements Runnable {
    public final /* synthetic */ DownloadPanelFragment a;
    public final /* synthetic */ List b;

    public /* synthetic */ e1(DownloadPanelFragment downloadPanelFragment, List list2) {
        this.a = downloadPanelFragment;
        this.b = list2;
    }

    public final void run() {
        DownloadPanelFragment downloadPanelFragment = this.a;
        List list2 = this.b;
        DownloadPanelFragment.m0(downloadPanelFragment, list2);
    }
}


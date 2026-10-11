/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadedBaseFragment;

public final class j5
implements Runnable {
    public final /* synthetic */ DownloadedBaseFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ j5(DownloadedBaseFragment downloadedBaseFragment, int n8) {
        this.a = downloadedBaseFragment;
        this.b = n8;
    }

    public final void run() {
        DownloadedBaseFragment downloadedBaseFragment = this.a;
        int n8 = this.b;
        DownloadedBaseFragment.F0(downloadedBaseFragment, n8);
    }
}


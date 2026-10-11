/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import androidx.appcompat.widget.AppCompatImageView;
import com.transsnet.downloader.widget.DownloadPanelForYouFootView;

public final class o
implements Runnable {
    public final /* synthetic */ AppCompatImageView a;
    public final /* synthetic */ DownloadPanelForYouFootView b;

    public /* synthetic */ o(AppCompatImageView appCompatImageView, DownloadPanelForYouFootView downloadPanelForYouFootView) {
        this.a = appCompatImageView;
        this.b = downloadPanelForYouFootView;
    }

    public final void run() {
        AppCompatImageView appCompatImageView = this.a;
        DownloadPanelForYouFootView downloadPanelForYouFootView = this.b;
        DownloadPanelForYouFootView.j(appCompatImageView, downloadPanelForYouFootView);
    }
}


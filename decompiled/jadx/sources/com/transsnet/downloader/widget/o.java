package com.transsnet.downloader.widget;

import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: source */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f72167a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadPanelForYouFootView f72168b;

    public /* synthetic */ o(AppCompatImageView appCompatImageView, DownloadPanelForYouFootView downloadPanelForYouFootView) {
        this.f72167a = appCompatImageView;
        this.f72168b = downloadPanelForYouFootView;
    }

    public final void run() {
        DownloadPanelForYouFootView.x(this.f72167a, this.f72168b);
    }
}

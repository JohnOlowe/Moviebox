package com.transsnet.downloader.fragment;

import java.util.List;

/* compiled from: source */
public final /* synthetic */ class e1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadPanelFragment f71242a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f71243b;

    public /* synthetic */ e1(DownloadPanelFragment downloadPanelFragment, List list) {
        this.f71242a = downloadPanelFragment;
        this.f71243b = list;
    }

    public final void run() {
        DownloadPanelFragment.C1(this.f71242a, this.f71243b);
    }
}

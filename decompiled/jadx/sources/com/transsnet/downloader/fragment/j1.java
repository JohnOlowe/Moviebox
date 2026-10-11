package com.transsnet.downloader.fragment;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class j1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadPanelFragment f71294a;

    public /* synthetic */ j1(DownloadPanelFragment downloadPanelFragment) {
        this.f71294a = downloadPanelFragment;
    }

    public final Object invoke(Object obj) {
        return DownloadPanelFragment.p1(this.f71294a, (AddToDownloadEvent) obj);
    }
}

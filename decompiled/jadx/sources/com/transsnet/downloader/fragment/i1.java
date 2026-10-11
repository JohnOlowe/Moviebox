package com.transsnet.downloader.fragment;

import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadPanelFragment f71282a;

    public /* synthetic */ i1(DownloadPanelFragment downloadPanelFragment) {
        this.f71282a = downloadPanelFragment;
    }

    public final Object invoke(Object obj) {
        return DownloadPanelFragment.o1(this.f71282a, (DownloadRefreshEvent) obj);
    }
}

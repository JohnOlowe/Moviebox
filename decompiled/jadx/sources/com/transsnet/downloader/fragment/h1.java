package com.transsnet.downloader.fragment;

import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class h1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadPanelFragment f71272a;

    public /* synthetic */ h1(DownloadPanelFragment downloadPanelFragment) {
        this.f71272a = downloadPanelFragment;
    }

    public final Object invoke(Object obj) {
        return DownloadPanelFragment.n1(this.f71272a, (LocalVideoEvent) obj);
    }
}

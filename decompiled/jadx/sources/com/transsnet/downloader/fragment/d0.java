package com.transsnet.downloader.fragment;

import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadListBaseFragment f71226a;

    public /* synthetic */ d0(DownloadListBaseFragment downloadListBaseFragment) {
        this.f71226a = downloadListBaseFragment;
    }

    public final Object invoke(Object obj) {
        return DownloadListBaseFragment.w0(this.f71226a, (DownloadRefreshEvent) obj);
    }
}

package com.transsnet.downloader.ugc.fragment;

import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCDownloadManagerFragment f71774a;

    public /* synthetic */ f(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        this.f71774a = uGCDownloadManagerFragment;
    }

    public final Object invoke(Object obj) {
        return UGCDownloadManagerFragment.v0(this.f71774a, (DownloadRefreshEvent) obj);
    }
}

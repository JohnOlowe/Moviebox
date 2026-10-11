package com.transsnet.downloader.ugc.fragment;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCDownloadManagerFragment f71776a;

    public /* synthetic */ g(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        this.f71776a = uGCDownloadManagerFragment;
    }

    public final Object invoke(Object obj) {
        return UGCDownloadManagerFragment.w0(this.f71776a, (AddToDownloadEvent) obj);
    }
}

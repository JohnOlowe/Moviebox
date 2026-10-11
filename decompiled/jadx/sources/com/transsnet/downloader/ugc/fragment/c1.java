package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCTransferReceivedFragment f71769a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71770b;

    public /* synthetic */ c1(UGCTransferReceivedFragment uGCTransferReceivedFragment, DownloadBean downloadBean) {
        this.f71769a = uGCTransferReceivedFragment;
        this.f71770b = downloadBean;
    }

    public final Object invoke(Object obj) {
        return UGCTransferReceivedFragment.u1(this.f71769a, this.f71770b, ((Boolean) obj).booleanValue());
    }
}

package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class b1 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadMoreDialog f71765a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71766b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ UGCTransferReceivedFragment f71767c;

    public /* synthetic */ b1(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, UGCTransferReceivedFragment uGCTransferReceivedFragment) {
        this.f71765a = downloadMoreDialog;
        this.f71766b = downloadBean;
        this.f71767c = uGCTransferReceivedFragment;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return UGCTransferReceivedFragment.t1(this.f71765a, this.f71766b, this.f71767c, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
    }
}

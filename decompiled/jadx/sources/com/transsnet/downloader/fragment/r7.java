package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class r7 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferReceivedFragment f71376a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71377b;

    public /* synthetic */ r7(TransferReceivedFragment transferReceivedFragment, DownloadBean downloadBean) {
        this.f71376a = transferReceivedFragment;
        this.f71377b = downloadBean;
    }

    public final Object invoke(Object obj) {
        return TransferReceivedFragment.s1(this.f71376a, this.f71377b, ((Boolean) obj).booleanValue());
    }
}

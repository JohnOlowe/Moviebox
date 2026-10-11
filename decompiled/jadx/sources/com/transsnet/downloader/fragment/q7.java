package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class q7 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadMoreDialog f71363a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71364b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TransferReceivedFragment f71365c;

    public /* synthetic */ q7(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, TransferReceivedFragment transferReceivedFragment) {
        this.f71363a = downloadMoreDialog;
        this.f71364b = downloadBean;
        this.f71365c = transferReceivedFragment;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return TransferReceivedFragment.r1(this.f71363a, this.f71364b, this.f71365c, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
    }
}

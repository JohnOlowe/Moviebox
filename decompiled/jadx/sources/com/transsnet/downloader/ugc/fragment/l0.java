package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class l0 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadMoreDialog f71788a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71789b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ UGCLocalFileListFragment f71790c;

    public /* synthetic */ l0(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, UGCLocalFileListFragment uGCLocalFileListFragment) {
        this.f71788a = downloadMoreDialog;
        this.f71789b = downloadBean;
        this.f71790c = uGCLocalFileListFragment;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return UGCLocalFileListFragment.y1(this.f71788a, this.f71789b, this.f71790c, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
    }
}

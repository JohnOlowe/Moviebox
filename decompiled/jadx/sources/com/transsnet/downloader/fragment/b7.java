package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class b7 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadMoreDialog f71209a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71210b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LocalFileListFragment f71211c;

    public /* synthetic */ b7(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, LocalFileListFragment localFileListFragment) {
        this.f71209a = downloadMoreDialog;
        this.f71210b = downloadBean;
        this.f71211c = localFileListFragment;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return LocalFileListFragment.u1(this.f71209a, this.f71210b, this.f71211c, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
    }
}

package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c7 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalFileListFragment f71222a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71223b;

    public /* synthetic */ c7(LocalFileListFragment localFileListFragment, DownloadBean downloadBean) {
        this.f71222a = localFileListFragment;
        this.f71223b = downloadBean;
    }

    public final Object invoke(Object obj) {
        return LocalFileListFragment.v1(this.f71222a, this.f71223b, ((Boolean) obj).booleanValue());
    }
}

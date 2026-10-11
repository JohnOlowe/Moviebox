package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class m0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCLocalFileListFragment f71792a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71793b;

    public /* synthetic */ m0(UGCLocalFileListFragment uGCLocalFileListFragment, DownloadBean downloadBean) {
        this.f71792a = uGCLocalFileListFragment;
        this.f71793b = downloadBean;
    }

    public final Object invoke(Object obj) {
        return UGCLocalFileListFragment.z1(this.f71792a, this.f71793b, ((Boolean) obj).booleanValue());
    }
}

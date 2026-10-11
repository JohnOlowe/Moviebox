package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class n implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerImpl f71492a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71493b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function1 f71494c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f71495d;

    public /* synthetic */ n(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Function1 function1, String str) {
        this.f71492a = downloadManagerImpl;
        this.f71493b = downloadBean;
        this.f71494c = function1;
        this.f71495d = str;
    }

    public final Object invoke(Object obj) {
        return DownloadManagerImpl.I0(this.f71492a, this.f71493b, this.f71494c, this.f71495d, ((Boolean) obj).booleanValue());
    }
}

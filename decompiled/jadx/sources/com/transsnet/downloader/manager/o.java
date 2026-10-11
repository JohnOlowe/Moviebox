package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class o implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71496a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerImpl f71497b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f71498c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f71499d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Function1 f71500e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f71501f;

    public /* synthetic */ o(DownloadBean downloadBean, DownloadManagerImpl downloadManagerImpl, int i11, List list, Function1 function1, String str) {
        this.f71496a = downloadBean;
        this.f71497b = downloadManagerImpl;
        this.f71498c = i11;
        this.f71499d = list;
        this.f71500e = function1;
        this.f71501f = str;
    }

    public final Object invoke(Object obj) {
        return DownloadManagerImpl.M0(this.f71496a, this.f71497b, this.f71498c, this.f71499d, this.f71500e, this.f71501f, ((Boolean) obj).booleanValue());
    }
}

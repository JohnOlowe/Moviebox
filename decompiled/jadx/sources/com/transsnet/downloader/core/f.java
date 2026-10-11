package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl;
import kotlin.jvm.functions.Function0;
import oy.c;

/* compiled from: source */
public final /* synthetic */ class f implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.transsnet.downloader.core.thread.f f70700a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadTaskImpl f70701b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadRange f70702c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f70703d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ c f70704e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70705f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ DownloadRange f70706g;

    public /* synthetic */ f(com.transsnet.downloader.core.thread.f fVar, DownloadTaskImpl downloadTaskImpl, DownloadRange downloadRange, int i11, c cVar, DownloadBean downloadBean, DownloadRange downloadRange2) {
        this.f70700a = fVar;
        this.f70701b = downloadTaskImpl;
        this.f70702c = downloadRange;
        this.f70703d = i11;
        this.f70704e = cVar;
        this.f70705f = downloadBean;
        this.f70706g = downloadRange2;
    }

    public final Object invoke() {
        return DownloadTaskImpl.a.c(this.f70700a, this.f70701b, this.f70702c, this.f70703d, this.f70704e, this.f70705f, this.f70706g);
    }
}

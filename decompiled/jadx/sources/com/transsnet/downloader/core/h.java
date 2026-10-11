package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.thread.f;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class h implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f70707a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadTaskImpl2 f70708b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadRange f70709c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ DownloadRange f70710d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f70711e;

    public /* synthetic */ h(f fVar, DownloadTaskImpl2 downloadTaskImpl2, DownloadRange downloadRange, DownloadRange downloadRange2, int i11) {
        this.f70707a = fVar;
        this.f70708b = downloadTaskImpl2;
        this.f70709c = downloadRange;
        this.f70710d = downloadRange2;
        this.f70711e = i11;
    }

    public final Object invoke() {
        return DownloadTaskImpl2.c.c(this.f70707a, this.f70708b, this.f70709c, this.f70710d, this.f70711e);
    }
}

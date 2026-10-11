package com.transsnet.downloader.adapter;

import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class v implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f70636a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f70637b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f70638c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ DownloadedHolder f70639d;

    public /* synthetic */ v(int i11, long j11, int i12, DownloadedHolder downloadedHolder) {
        this.f70636a = i11;
        this.f70637b = j11;
        this.f70638c = i12;
        this.f70639d = downloadedHolder;
    }

    public final Object invoke() {
        return DownloadedHolder.Q(this.f70636a, this.f70637b, this.f70638c, this.f70639d);
    }
}

package com.transsnet.downloader.manager;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class m implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f71490a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerImpl f71491b;

    public /* synthetic */ m(Function1 function1, DownloadManagerImpl downloadManagerImpl) {
        this.f71490a = function1;
        this.f71491b = downloadManagerImpl;
    }

    public final Object invoke(Object obj) {
        return DownloadManagerImpl.J0(this.f71490a, this.f71491b, ((Boolean) obj).booleanValue());
    }
}

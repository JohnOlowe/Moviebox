package com.transsnet.downloader.util;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;
import my.b;

/* compiled from: source */
public final /* synthetic */ class w implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f71933b;

    public /* synthetic */ w(DownloadBean downloadBean, Function1 function1) {
        this.f71932a = downloadBean;
        this.f71933b = function1;
    }

    public final Object invoke(Object obj) {
        return LocalVideoNotExistUtil.l(this.f71932a, this.f71933b, (b) obj);
    }
}

package com.transsnet.downloader.util;

import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class q implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2 f71925a;

    public /* synthetic */ q(Function2 function2) {
        this.f71925a = function2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return DownloadUtil.N(this.f71925a, ((Long) obj).longValue(), ((Long) obj2).longValue());
    }
}

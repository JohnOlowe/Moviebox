package com.transsnet.downloader.util;

import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class o implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2 f71923a;

    public /* synthetic */ o(Function2 function2) {
        this.f71923a = function2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return DownloadUtil.L(this.f71923a, ((Long) obj).longValue(), ((Long) obj2).longValue());
    }
}

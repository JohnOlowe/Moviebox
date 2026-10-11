package com.transsnet.downloader.util;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class l implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f71920a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f71921b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function1 f71922c;

    public /* synthetic */ l(List list, int i11, Function1 function1) {
        this.f71920a = list;
        this.f71921b = i11;
        this.f71922c = function1;
    }

    public final Object invoke(Object obj) {
        return DownloadTransferUtils.f(this.f71920a, this.f71921b, this.f71922c, (Map) obj);
    }
}

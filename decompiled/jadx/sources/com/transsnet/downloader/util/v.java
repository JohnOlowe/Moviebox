package com.transsnet.downloader.util;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class v implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f71930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f71931b;

    public /* synthetic */ v(List list, String str) {
        this.f71930a = list;
        this.f71931b = str;
    }

    public final Object invoke(Object obj) {
        return LocalVideoNotExistUtil.t(this.f71930a, this.f71931b, (String) obj);
    }
}

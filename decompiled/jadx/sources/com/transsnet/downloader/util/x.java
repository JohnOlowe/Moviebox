package com.transsnet.downloader.util;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class x implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f71934a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f71935b;

    public /* synthetic */ x(boolean z10, int i11) {
        this.f71934a = z10;
        this.f71935b = i11;
    }

    public final Object invoke(Object obj) {
        return LocalVideoNotExistUtil.o(this.f71934a, this.f71935b, ((Boolean) obj).booleanValue());
    }
}

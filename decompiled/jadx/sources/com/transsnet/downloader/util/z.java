package com.transsnet.downloader.util;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class z implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f71943a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f71944b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f71945c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f71946d;

    public /* synthetic */ z(String str, String str2, boolean z10, int i11) {
        this.f71943a = str;
        this.f71944b = str2;
        this.f71945c = z10;
        this.f71946d = i11;
    }

    public final Object invoke(Object obj) {
        return LocalVideoNotExistUtil$showErrorDialog$1.h(this.f71943a, this.f71944b, this.f71945c, this.f71946d, (String) obj);
    }
}

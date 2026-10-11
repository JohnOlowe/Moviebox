package com.transsion.baselib.db.member;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f52329a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f52330b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f52331c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f52332d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f52333e;

    public /* synthetic */ b(g gVar, String str, int i11, int i12, boolean z10) {
        this.f52329a = gVar;
        this.f52330b = str;
        this.f52331c = i11;
        this.f52332d = i12;
        this.f52333e = z10;
    }

    public final Object invoke(Object obj) {
        return this.f52329a.s(this.f52330b, this.f52331c, this.f52332d, this.f52333e, (Continuation) obj);
    }
}

package com.transsion.baselib.db.member;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f52334a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f52335b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f52336c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f52337d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f52338e;

    public /* synthetic */ c(g gVar, String str, int i11, int i12, boolean z10) {
        this.f52334a = gVar;
        this.f52335b = str;
        this.f52336c = i11;
        this.f52337d = i12;
        this.f52338e = z10;
    }

    public final Object invoke(Object obj) {
        return this.f52334a.q(this.f52335b, this.f52336c, this.f52337d, this.f52338e, (Continuation) obj);
    }
}

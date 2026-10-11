package com.transsion.ad.db.scene;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f51458a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51459b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f51460c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f51461d;

    public /* synthetic */ b(g gVar, String str, String str2, long j11) {
        this.f51458a = gVar;
        this.f51459b = str;
        this.f51460c = str2;
        this.f51461d = j11;
    }

    public final Object invoke(Object obj) {
        return this.f51458a.r(this.f51459b, this.f51460c, this.f51461d, (Continuation) obj);
    }
}

package com.transsion.ad.monopoly;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f51483a;

    public /* synthetic */ a(Function1 function1) {
        this.f51483a = function1;
    }

    public final Object invoke(Object obj) {
        return MonopolyAdManager.d(this.f51483a, ((Boolean) obj).booleanValue());
    }
}

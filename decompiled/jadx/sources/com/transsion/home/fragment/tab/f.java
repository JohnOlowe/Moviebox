package com.transsion.home.fragment.tab;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseHomeSubFragment f54524a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f54525b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f54526c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f54527d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Function0 f54528e;

    public /* synthetic */ f(BaseHomeSubFragment baseHomeSubFragment, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Ref.IntRef intRef, Function0 function0) {
        this.f54524a = baseHomeSubFragment;
        this.f54525b = booleanRef;
        this.f54526c = objectRef;
        this.f54527d = intRef;
        this.f54528e = function0;
    }

    public final Object invoke(Object obj) {
        return HomePreferencesUiHelperKt.i(this.f54524a, this.f54525b, this.f54526c, this.f54527d, this.f54528e, (Pair) obj);
    }
}

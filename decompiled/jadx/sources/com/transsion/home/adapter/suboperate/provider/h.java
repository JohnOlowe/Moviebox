package com.transsion.home.adapter.suboperate.provider;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class h implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f53703a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f53704b;

    public /* synthetic */ h(Ref.ObjectRef objectRef, Function1 function1) {
        this.f53703a = objectRef;
        this.f53704b = function1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return i.M(this.f53703a, this.f53704b, (BiddingIntermediateMaterialBean) obj, ((Integer) obj2).intValue());
    }
}

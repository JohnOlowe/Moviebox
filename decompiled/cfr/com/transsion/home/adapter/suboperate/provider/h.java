/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.home.adapter.suboperate.provider.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class h
implements Function2 {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ h(Ref$ObjectRef ref$ObjectRef, Function1 function1) {
        this.a = ref$ObjectRef;
        this.b = function1;
    }

    public final Object invoke(Object object, Object object2) {
        Ref$ObjectRef ref$ObjectRef = this.a;
        Function1 function1 = this.b;
        object = (BiddingIntermediateMaterialBean)object;
        int n8 = (Integer)object2;
        return i.z(ref$ObjectRef, function1, (BiddingIntermediateMaterialBean)object, n8);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import com.transsion.ad.MBAd$a;
import com.transsion.ad.monopoly.MonopolyAdManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MBAd$initAd$2$1$sdkMb$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ MBAd$a $params;
    int label;

    MBAd$initAd$2$1$sdkMb$1(MBAd$a mBAd$a, Continuation continuation) {
        this.$params = mBAd$a;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MBAd$a mBAd$a = this.$params;
        object = new MBAd$initAd$2$1$sdkMb$1(mBAd$a, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MBAd$initAd$2$1$sdkMb$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MBAd$initAd$2$1$sdkMb$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            MonopolyAdManager monopolyAdManager = MonopolyAdManager.a;
            object = this.$params.b();
            this.label = n9;
            int n10 = 2;
            object = MonopolyAdManager.c(monopolyAdManager, (String)object, null, this, n10, null);
            if (object != object2) return "\u5305\u65ad\u5e7f\u544a\u521d\u59cb\u5316\u5b8c\u6210";
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return "\u5305\u65ad\u5e7f\u544a\u521d\u59cb\u5316\u5b8c\u6210";
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


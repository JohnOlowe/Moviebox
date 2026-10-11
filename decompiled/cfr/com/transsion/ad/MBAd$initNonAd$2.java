/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import com.transsion.ad.monopoly.MonopolyAdManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MBAd$initNonAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $adConfigUrl;
    int label;

    MBAd$initNonAd$2(String string2, Continuation continuation) {
        this.$adConfigUrl = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$adConfigUrl;
        object = new MBAd$initNonAd$2(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MBAd$initNonAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MBAd$initNonAd$2)object).invokeSuspend(object2);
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
            object = this.$adConfigUrl;
            this.label = n9;
            int n10 = 2;
            object = MonopolyAdManager.c(monopolyAdManager, (String)object, null, this, n10, null);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


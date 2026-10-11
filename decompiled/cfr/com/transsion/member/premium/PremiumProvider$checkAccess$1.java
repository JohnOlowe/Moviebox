/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.member.premium.PremiumProvider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PremiumProvider$checkAccess$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PremiumProvider this$0;

    PremiumProvider$checkAccess$1(PremiumProvider premiumProvider, Continuation continuation) {
        this.this$0 = premiumProvider;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.q(null, null, this);
    }
}


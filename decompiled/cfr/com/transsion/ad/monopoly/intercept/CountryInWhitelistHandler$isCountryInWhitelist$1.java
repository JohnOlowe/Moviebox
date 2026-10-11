/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class CountryInWhitelistHandler$isCountryInWhitelist$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CountryInWhitelistHandler this$0;

    CountryInWhitelistHandler$isCountryInWhitelist$1(CountryInWhitelistHandler countryInWhitelistHandler, Continuation continuation) {
        this.this$0 = countryInWhitelistHandler;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return CountryInWhitelistHandler.g(this.this$0, null, null, this);
    }
}


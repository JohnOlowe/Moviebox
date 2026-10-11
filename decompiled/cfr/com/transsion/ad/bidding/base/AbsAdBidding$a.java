/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j0$a;
import oi.b$a;

public final class AbsAdBidding$a
extends AbstractCoroutineContextElement
implements j0 {
    final /* synthetic */ AbsAdBidding a;

    public AbsAdBidding$a(j0$a j0$a, AbsAdBidding absAdBidding) {
        this.a = absAdBidding;
        super(j0$a);
    }

    public void o(CoroutineContext object, Throwable throwable) {
        AbsAdBidding absAdBidding = this.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("biddingScope coroutine failed: ");
        ((StringBuilder)object).append(throwable);
        String string2 = ((StringBuilder)object).toString();
        b$a.c(absAdBidding, 6, string2, null, false, 12, null);
    }
}


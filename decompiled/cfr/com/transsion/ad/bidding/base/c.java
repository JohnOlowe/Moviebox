/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;

public final class c
implements Runnable {
    public final /* synthetic */ String a;

    public /* synthetic */ c(String string2) {
        this.a = string2;
    }

    public final void run() {
        AbsAdBidding.C(this.a);
    }
}


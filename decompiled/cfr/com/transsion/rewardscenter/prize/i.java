/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import com.transsion.rewardscenter.prize.PrizeListView;

public final class i
implements Runnable {
    public final /* synthetic */ PrizeListView a;

    public /* synthetic */ i(PrizeListView prizeListView) {
        this.a = prizeListView;
    }

    public final void run() {
        PrizeListView.h(this.a);
    }
}


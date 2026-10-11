/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView;

public final class e
implements Runnable {
    public final /* synthetic */ BiddingFloatingIrregularAnimationView a;
    public final /* synthetic */ float b;

    public /* synthetic */ e(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f9) {
        this.a = biddingFloatingIrregularAnimationView;
        this.b = f9;
    }

    public final void run() {
        BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView = this.a;
        float f9 = this.b;
        BiddingFloatingIrregularAnimationView.b(biddingFloatingIrregularAnimationView, f9);
    }
}


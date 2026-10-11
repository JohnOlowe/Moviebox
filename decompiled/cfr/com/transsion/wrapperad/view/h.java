/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.view.View;
import com.transsion.wrapperad.view.BiddingFloatingIrregularView;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ BiddingFloatingIrregularView a;

    public /* synthetic */ h(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        this.a = biddingFloatingIrregularView;
    }

    public final void onClick(View view) {
        BiddingFloatingIrregularView.b(this.a, view);
    }
}


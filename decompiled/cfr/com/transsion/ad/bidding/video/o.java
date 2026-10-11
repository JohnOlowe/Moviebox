/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import android.view.View;
import com.transsion.ad.bidding.video.BiddingCloseAdDialog;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ BiddingCloseAdDialog a;

    public /* synthetic */ o(BiddingCloseAdDialog biddingCloseAdDialog) {
        this.a = biddingCloseAdDialog;
    }

    public final void onClick(View view) {
        BiddingCloseAdDialog.Y(this.a, view);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import android.view.View;
import com.transsion.ad.bidding.video.BiddingCloseAdDialog;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ BiddingCloseAdDialog a;

    public /* synthetic */ n(BiddingCloseAdDialog biddingCloseAdDialog) {
        this.a = biddingCloseAdDialog;
    }

    public final void onClick(View view) {
        BiddingCloseAdDialog.X(this.a, view);
    }
}


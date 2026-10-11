/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.lottery;

import android.view.View;
import com.transsnet.downloader.lottery.LotteryTipView;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ LotteryTipView a;

    public /* synthetic */ a(LotteryTipView lotteryTipView) {
        this.a = lotteryTipView;
    }

    public final void onClick(View view) {
        LotteryTipView.b(this.a, view);
    }
}


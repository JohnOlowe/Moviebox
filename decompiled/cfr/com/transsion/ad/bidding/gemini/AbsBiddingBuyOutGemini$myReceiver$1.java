/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.gemini;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import kotlin.jvm.internal.Intrinsics;

public final class AbsBiddingBuyOutGemini$myReceiver$1
extends BroadcastReceiver {
    final /* synthetic */ AbsBiddingBuyOutGemini a;

    AbsBiddingBuyOutGemini$myReceiver$1(AbsBiddingBuyOutGemini absBiddingBuyOutGemini) {
        this.a = absBiddingBuyOutGemini;
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(intent, "intent");
        AbsBiddingBuyOutGemini.a(this.a, context, intent);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.view.View;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ AbsBiddingActivity a;

    public /* synthetic */ m(AbsBiddingActivity absBiddingActivity) {
        this.a = absBiddingActivity;
    }

    public final Object invoke(Object object) {
        AbsBiddingActivity absBiddingActivity = this.a;
        object = (View)object;
        return AbsBiddingActivity.U(absBiddingActivity, (View)object);
    }
}


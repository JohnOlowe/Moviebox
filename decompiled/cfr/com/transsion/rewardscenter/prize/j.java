/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.view.View;
import com.transsion.rewardscenter.prize.PrizeButtonState;
import com.transsion.rewardscenter.prize.k;
import com.transsion.rewardscenterapi.DrawResult;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ PrizeButtonState a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ k c;
    public final /* synthetic */ DrawResult d;

    public /* synthetic */ j(PrizeButtonState prizeButtonState, Context context, k k8, DrawResult drawResult) {
        this.a = prizeButtonState;
        this.b = context;
        this.c = k8;
        this.d = drawResult;
    }

    public final Object invoke(Object object) {
        PrizeButtonState prizeButtonState = this.a;
        Context context = this.b;
        k k8 = this.c;
        DrawResult drawResult = this.d;
        object = (View)object;
        return k.y(prizeButtonState, context, k8, drawResult, (View)object);
    }
}


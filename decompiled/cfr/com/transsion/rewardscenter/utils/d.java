/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import android.app.AlertDialog;
import android.view.View;
import com.transsion.rewardscenter.utils.f;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import wp.a;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ AlertDialog a;
    public final /* synthetic */ a b;
    public final /* synthetic */ TopUpType c;
    public final /* synthetic */ SkuPoint d;

    public /* synthetic */ d(AlertDialog alertDialog, a a9, TopUpType topUpType, SkuPoint skuPoint) {
        this.a = alertDialog;
        this.b = a9;
        this.c = topUpType;
        this.d = skuPoint;
    }

    public final void onClick(View view) {
        AlertDialog alertDialog = this.a;
        a a9 = this.b;
        TopUpType topUpType = this.c;
        SkuPoint skuPoint = this.d;
        f.b(alertDialog, a9, topUpType, skuPoint, view);
    }
}


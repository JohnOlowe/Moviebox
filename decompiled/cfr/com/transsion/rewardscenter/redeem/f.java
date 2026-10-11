/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import android.view.View;
import com.transsion.rewardscenter.redeem.SkuItemProvider;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenterapi.SkuPoint;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ SkuItemProvider b;
    public final /* synthetic */ e c;
    public final /* synthetic */ SkuPoint d;

    public /* synthetic */ f(boolean bl, SkuItemProvider skuItemProvider, e e9, SkuPoint skuPoint) {
        this.a = bl;
        this.b = skuItemProvider;
        this.c = e9;
        this.d = skuPoint;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        SkuItemProvider skuItemProvider = this.b;
        e e9 = this.c;
        SkuPoint skuPoint = this.d;
        object = (View)object;
        return SkuItemProvider.y(bl, skuItemProvider, e9, skuPoint, (View)object);
    }
}


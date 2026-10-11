/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenter.redeem.SkuItemProvider;
import com.transsion.rewardscenter.redeem.SkuItemProvider$redeem$1$1;
import com.transsion.rewardscenterapi.RedeemProductResult;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ SkuItemProvider a;

    public /* synthetic */ h(SkuItemProvider skuItemProvider) {
        this.a = skuItemProvider;
    }

    public final Object invoke(Object object) {
        SkuItemProvider skuItemProvider = this.a;
        object = (RedeemProductResult)object;
        return SkuItemProvider$redeem$1$1.d(skuItemProvider, (RedeemProductResult)object);
    }
}


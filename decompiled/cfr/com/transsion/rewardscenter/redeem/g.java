/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import com.transsion.rewardscenter.redeem.SkuItemProvider;
import com.transsion.rewardscenter.redeem.SkuItemProvider$redeem$1$1;
import kotlin.jvm.functions.Function2;

public final class g
implements Function2 {
    public final /* synthetic */ SkuItemProvider a;

    public /* synthetic */ g(SkuItemProvider skuItemProvider) {
        this.a = skuItemProvider;
    }

    public final Object invoke(Object object, Object object2) {
        SkuItemProvider skuItemProvider = this.a;
        object = (String)object;
        object2 = (String)object2;
        return SkuItemProvider$redeem$1$1.a(skuItemProvider, (String)object, (String)object2);
    }
}


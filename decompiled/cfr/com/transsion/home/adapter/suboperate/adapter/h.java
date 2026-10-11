/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$a;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ AdMaterialList a;
    public final /* synthetic */ AdPlans b;

    public /* synthetic */ h(AdMaterialList adMaterialList2, AdPlans adPlans2) {
        this.a = adMaterialList2;
        this.b = adPlans2;
    }

    public final Object invoke(Object object) {
        AdMaterialList adMaterialList2 = this.a;
        AdPlans adPlans2 = this.b;
        object = (View)object;
        return SubBannerChildPagerAdapter$a.g(adMaterialList2, adPlans2, (View)object);
    }
}


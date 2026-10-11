package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class h implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdMaterialList f53600a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdPlans f53601b;

    public /* synthetic */ h(AdMaterialList adMaterialList, AdPlans adPlans) {
        this.f53600a = adMaterialList;
        this.f53601b = adPlans;
    }

    public final Object invoke(Object obj) {
        return SubBannerChildPagerAdapter.a.j(this.f53600a, this.f53601b, (View) obj);
    }
}

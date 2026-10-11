package com.transsion.rewardscenter.redeem;

import android.view.View;
import com.transsion.rewardscenterapi.SkuPoint;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f59880a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SkuItemProvider f59881b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e f59882c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SkuPoint f59883d;

    public /* synthetic */ f(boolean z10, SkuItemProvider skuItemProvider, e eVar, SkuPoint skuPoint) {
        this.f59880a = z10;
        this.f59881b = skuItemProvider;
        this.f59882c = eVar;
        this.f59883d = skuPoint;
    }

    public final Object invoke(Object obj) {
        return SkuItemProvider.B(this.f59880a, this.f59881b, this.f59882c, this.f59883d, (View) obj);
    }
}

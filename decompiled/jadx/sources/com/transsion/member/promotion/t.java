package com.transsion.member.promotion;

import androidx.fragment.app.FragmentActivity;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class t implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f55621a;

    public /* synthetic */ t(Function1 function1) {
        this.f55621a = function1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return PromotionManager.z(this.f55621a, (FragmentActivity) obj, (SkuPromotionItem) obj2);
    }
}

package com.transsion.member.promotion;

import androidx.fragment.app.FragmentActivity;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class s implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f55619a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0 f55620b;

    public /* synthetic */ s(Function1 function1, Function0 function0) {
        this.f55619a = function1;
        this.f55620b = function0;
    }

    public final Object invoke(Object obj, Object obj2) {
        return PromotionManager.B(this.f55619a, this.f55620b, (FragmentActivity) obj, (SkuPromotionItem) obj2);
    }
}

package com.transsion.member.view;

import android.view.View;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function4;

/* compiled from: source */
public final /* synthetic */ class k implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemberBasicView f55782a;

    public /* synthetic */ k(MemberBasicView memberBasicView) {
        this.f55782a = memberBasicView;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return MemberBasicView.s(this.f55782a, (MemberPriceItem) obj, (SkuPromotionItem) obj2, ((Boolean) obj3).booleanValue(), (View) obj4);
    }
}

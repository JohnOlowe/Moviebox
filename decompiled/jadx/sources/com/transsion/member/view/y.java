package com.transsion.member.view;

import android.view.View;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function4;

/* compiled from: source */
public final /* synthetic */ class y implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemberProView f55796a;

    public /* synthetic */ y(MemberProView memberProView) {
        this.f55796a = memberProView;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return MemberProView.u(this.f55796a, (MemberPriceItem) obj, (SkuPromotionItem) obj2, ((Boolean) obj3).booleanValue(), (View) obj4);
    }
}

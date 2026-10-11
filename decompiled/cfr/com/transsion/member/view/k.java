/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.MemberBasicView;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function4;

public final class k
implements Function4 {
    public final /* synthetic */ MemberBasicView a;

    public /* synthetic */ k(MemberBasicView memberBasicView) {
        this.a = memberBasicView;
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        MemberBasicView memberBasicView = this.a;
        object = (MemberPriceItem)object;
        object2 = (SkuPromotionItem)object2;
        boolean bl = (Boolean)object3;
        object4 = (View)object4;
        return MemberBasicView.g(memberBasicView, (MemberPriceItem)object, (SkuPromotionItem)object2, bl, (View)object4);
    }
}


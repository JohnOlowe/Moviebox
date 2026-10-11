/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberBasicView;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ MemberBasicView a;

    public /* synthetic */ l(MemberBasicView memberBasicView) {
        this.a = memberBasicView;
    }

    public final Object invoke(Object object) {
        MemberBasicView memberBasicView = this.a;
        object = (SkuPromotionItem)object;
        return MemberBasicView.b(memberBasicView, (SkuPromotionItem)object);
    }
}


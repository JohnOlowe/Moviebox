/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.MemberProView;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function4;

public final class y
implements Function4 {
    public final /* synthetic */ MemberProView a;

    public /* synthetic */ y(MemberProView memberProView) {
        this.a = memberProView;
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        MemberProView memberProView = this.a;
        object = (MemberPriceItem)object;
        object2 = (SkuPromotionItem)object2;
        boolean bl = (Boolean)object3;
        object4 = (View)object4;
        return MemberProView.a(memberProView, (MemberPriceItem)object, (SkuPromotionItem)object2, bl, (View)object4);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberProView;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ MemberProView a;

    public /* synthetic */ z(MemberProView memberProView) {
        this.a = memberProView;
    }

    public final Object invoke(Object object) {
        MemberProView memberProView = this.a;
        object = (SkuPromotionItem)object;
        return MemberProView.d(memberProView, (SkuPromotionItem)object);
    }
}


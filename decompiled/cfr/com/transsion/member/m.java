/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.view.View;
import com.transsion.member.MemberFragment;
import com.transsion.memberapi.SkuItem;
import kotlin.jvm.functions.Function2;

public final class m
implements Function2 {
    public final /* synthetic */ MemberFragment a;

    public /* synthetic */ m(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public final Object invoke(Object object, Object object2) {
        MemberFragment memberFragment = this.a;
        object = (SkuItem)object;
        object2 = (View)object2;
        return MemberFragment.r0(memberFragment, (SkuItem)object, (View)object2);
    }
}


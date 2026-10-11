/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberFragment;
import com.transsion.member.bean.RedeemResult;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ MemberFragment a;

    public /* synthetic */ w(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public final Object invoke(Object object) {
        MemberFragment memberFragment = this.a;
        object = (RedeemResult)object;
        return MemberFragment.y0(memberFragment, (RedeemResult)object);
    }
}


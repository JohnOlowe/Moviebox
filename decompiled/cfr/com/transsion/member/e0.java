/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberPremiumFragment;
import com.transsion.memberapi.MemberDetail;
import kotlin.jvm.functions.Function1;

public final class e0
implements Function1 {
    public final /* synthetic */ MemberPremiumFragment a;

    public /* synthetic */ e0(MemberPremiumFragment memberPremiumFragment) {
        this.a = memberPremiumFragment;
    }

    public final Object invoke(Object object) {
        MemberPremiumFragment memberPremiumFragment = this.a;
        object = (MemberDetail)object;
        return MemberPremiumFragment.q0(memberPremiumFragment, (MemberDetail)object);
    }
}


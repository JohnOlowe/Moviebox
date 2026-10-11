/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberFragment;
import com.transsion.memberapi.MemberDetail;
import kotlin.jvm.functions.Function1;

public final class u
implements Function1 {
    public final /* synthetic */ MemberFragment a;

    public /* synthetic */ u(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public final Object invoke(Object object) {
        MemberFragment memberFragment = this.a;
        object = (MemberDetail)object;
        return MemberFragment.k0(memberFragment, (MemberDetail)object);
    }
}


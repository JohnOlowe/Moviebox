/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ MemberFragment a;

    public /* synthetic */ y(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public final Object invoke(Object object) {
        MemberFragment memberFragment = this.a;
        object = (Pair)object;
        return MemberFragment.p0(memberFragment, (Pair)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberFragment;
import kotlin.jvm.functions.Function1;
import zm.d;

public final class x
implements Function1 {
    public final /* synthetic */ MemberFragment a;

    public /* synthetic */ x(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public final Object invoke(Object object) {
        MemberFragment memberFragment = this.a;
        object = (d)object;
        return MemberFragment.v0(memberFragment, (d)object);
    }
}


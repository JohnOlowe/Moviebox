/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberFragment;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ MemberFragment a;
    public final /* synthetic */ String b;

    public /* synthetic */ o(MemberFragment memberFragment, String string2) {
        this.a = memberFragment;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        MemberFragment memberFragment = this.a;
        String string2 = this.b;
        object = (String)object;
        return MemberFragment.t0(memberFragment, string2, (String)object);
    }
}


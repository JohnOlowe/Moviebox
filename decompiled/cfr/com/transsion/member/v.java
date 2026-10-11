/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberFragment;
import com.transsion.memberapi.SkuData;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ MemberFragment a;

    public /* synthetic */ v(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public final Object invoke(Object object) {
        MemberFragment memberFragment = this.a;
        object = (SkuData)object;
        return MemberFragment.l0(memberFragment, (SkuData)object);
    }
}


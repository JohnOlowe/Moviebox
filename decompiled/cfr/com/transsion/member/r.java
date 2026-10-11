/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.view.View;
import com.transsion.member.MemberFragment;
import kotlin.jvm.functions.Function1;

public final class r
implements Function1 {
    public final /* synthetic */ MemberFragment a;

    public /* synthetic */ r(MemberFragment memberFragment) {
        this.a = memberFragment;
    }

    public final Object invoke(Object object) {
        MemberFragment memberFragment = this.a;
        object = (View)object;
        return MemberFragment.j0(memberFragment, (View)object);
    }
}


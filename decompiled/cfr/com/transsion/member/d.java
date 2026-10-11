/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberActivity;
import com.transsion.member.MemberActivity$b;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ MemberActivity a;

    public /* synthetic */ d(MemberActivity memberActivity) {
        this.a = memberActivity;
    }

    public final Object invoke(Object object) {
        MemberActivity memberActivity = this.a;
        object = (Throwable)object;
        return MemberActivity$b.f(memberActivity, (Throwable)object);
    }
}


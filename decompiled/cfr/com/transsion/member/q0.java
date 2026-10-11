/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberProvider;
import com.transsion.memberapi.TaskRewards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class q0
implements Function1 {
    public final /* synthetic */ MemberProvider a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ q0(MemberProvider memberProvider, Function0 function0) {
        this.a = memberProvider;
        this.b = function0;
    }

    public final Object invoke(Object object) {
        MemberProvider memberProvider = this.a;
        Function0 function0 = this.b;
        object = (TaskRewards)object;
        return MemberProvider.I(memberProvider, function0, (TaskRewards)object);
    }
}


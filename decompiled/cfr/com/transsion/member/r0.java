/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberProvider;
import com.transsion.member.MemberProvider$checkShowAdState$1;
import com.transsion.memberapi.MemberCheckResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class r0
implements Function1 {
    public final /* synthetic */ MemberProvider a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ r0(MemberProvider memberProvider, Function0 function0) {
        this.a = memberProvider;
        this.b = function0;
    }

    public final Object invoke(Object object) {
        MemberProvider memberProvider = this.a;
        Function0 function0 = this.b;
        object = (MemberCheckResult)object;
        return MemberProvider$checkShowAdState$1.a(memberProvider, function0, (MemberCheckResult)object);
    }
}


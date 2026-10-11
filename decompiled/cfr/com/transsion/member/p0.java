/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.MemberProvider;
import kotlin.jvm.functions.Function2;

public final class p0
implements Function2 {
    public final /* synthetic */ Function2 a;

    public /* synthetic */ p0(Function2 function2) {
        this.a = function2;
    }

    public final Object invoke(Object object, Object object2) {
        Function2 function2 = this.a;
        object = (String)object;
        object2 = (String)object2;
        return MemberProvider.J(function2, (String)object, (String)object2);
    }
}


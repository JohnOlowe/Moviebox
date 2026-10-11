/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import com.transsion.baselib.db.member.MemberResolutionBean;
import com.transsion.baselib.db.member.g;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class e
implements Function1 {
    public final /* synthetic */ g a;
    public final /* synthetic */ MemberResolutionBean b;

    public /* synthetic */ e(g g9, MemberResolutionBean memberResolutionBean) {
        this.a = g9;
        this.b = memberResolutionBean;
    }

    public final Object invoke(Object object) {
        g g9 = this.a;
        MemberResolutionBean memberResolutionBean = this.b;
        object = (b)object;
        return g.i(g9, memberResolutionBean, (b)object);
    }
}


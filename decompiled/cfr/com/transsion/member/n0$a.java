/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.lifecycle.b0;
import com.transsion.member.bean.request.MemberPromoCodeRes;
import com.transsion.member.n0;
import com.transsion.member.y0;
import sg.a;

public final class n0$a
extends a {
    final /* synthetic */ n0 d;

    n0$a(n0 n02) {
        this.d = n02;
    }

    public void a(String string2, String string3) {
        b0 b02 = n0.d(this.d);
        y0 y02 = new y0(false, string2, string3, null);
        b02.q(y02);
    }

    public void e(MemberPromoCodeRes memberPromoCodeRes) {
        super.c(memberPromoCodeRes);
        b0 b02 = n0.d(this.d);
        y0 y02 = new y0(true, null, null, memberPromoCodeRes);
        b02.q(y02);
    }
}


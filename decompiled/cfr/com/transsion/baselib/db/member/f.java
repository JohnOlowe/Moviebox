/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import com.transsion.baselib.db.member.g;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class f
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ f(boolean bl, String string2, int n8, int n9) {
        this.a = bl;
        this.b = string2;
        this.c = n8;
        this.d = n9;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        String string2 = this.b;
        int n8 = this.c;
        int n9 = this.d;
        object = (b)object;
        return g.j(bl, string2, n8, n9, (b)object);
    }
}


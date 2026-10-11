/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import com.transsion.baselib.db.member.g;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class a
implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(String string2, int n8, int n9) {
        this.a = string2;
        this.b = n8;
        this.c = n9;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        int n8 = this.b;
        int n9 = this.c;
        object = (b)object;
        return g.h(string2, n8, n9, (b)object);
    }
}


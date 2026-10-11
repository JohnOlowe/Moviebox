/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import com.transsion.baselib.db.member.g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ g a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ b(g g9, String string2, int n8, int n9, boolean bl) {
        this.a = g9;
        this.b = string2;
        this.c = n8;
        this.d = n9;
        this.e = bl;
    }

    public final Object invoke(Object object) {
        g g9 = this.a;
        String string2 = this.b;
        int n8 = this.c;
        int n9 = this.d;
        boolean bl = this.e;
        Object object2 = object;
        object2 = (Continuation)object;
        return g.k(g9, string2, n8, n9, bl, (Continuation)object2);
    }
}


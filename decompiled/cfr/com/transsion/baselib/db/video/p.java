/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.q;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class p
implements Function1 {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ p(long l8, int n8, String string2) {
        this.a = l8;
        this.b = n8;
        this.c = string2;
    }

    public final Object invoke(Object object) {
        long l8 = this.a;
        int n8 = this.b;
        String string2 = this.c;
        object = (b)object;
        return q.k(l8, n8, string2, (b)object);
    }
}


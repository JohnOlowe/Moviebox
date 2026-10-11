/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.n0;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class y
implements Function1 {
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ y(long l8, String string2, String string3) {
        this.a = l8;
        this.b = string2;
        this.c = string3;
    }

    public final Object invoke(Object object) {
        long l8 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        object = (b)object;
        return n0.x(l8, string2, string3, (b)object);
    }
}


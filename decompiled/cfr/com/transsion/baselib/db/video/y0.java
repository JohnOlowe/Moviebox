/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.d1;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class y0
implements Function1 {
    public final /* synthetic */ d1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public /* synthetic */ y0(d1 d12, int n8, int n9, String string2) {
        this.a = d12;
        this.b = n8;
        this.c = n9;
        this.d = string2;
    }

    public final Object invoke(Object object) {
        d1 d12 = this.a;
        int n8 = this.b;
        int n9 = this.c;
        String string2 = this.d;
        object = (b)object;
        return d1.v(d12, n8, n9, string2, (b)object);
    }
}


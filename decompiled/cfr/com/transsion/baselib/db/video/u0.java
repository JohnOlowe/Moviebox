/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.d1;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class u0
implements Function1 {
    public final /* synthetic */ d1 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ u0(d1 d12, String string2, int n8, int n9) {
        this.a = d12;
        this.b = string2;
        this.c = n8;
        this.d = n9;
    }

    public final Object invoke(Object object) {
        d1 d12 = this.a;
        String string2 = this.b;
        int n8 = this.c;
        int n9 = this.d;
        object = (b)object;
        return d1.q(d12, string2, n8, n9, (b)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.d1;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class v0
implements Function1 {
    public final /* synthetic */ d1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ v0(d1 d12, int n8, int n9, int n10) {
        this.a = d12;
        this.b = n8;
        this.c = n9;
        this.d = n10;
    }

    public final Object invoke(Object object) {
        d1 d12 = this.a;
        int n8 = this.b;
        int n9 = this.c;
        int n10 = this.d;
        object = (b)object;
        return d1.x(d12, n8, n9, n10, (b)object);
    }
}


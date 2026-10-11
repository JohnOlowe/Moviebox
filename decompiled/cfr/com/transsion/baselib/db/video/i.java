/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.q;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class i
implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ i(int n8, int n9) {
        this.a = n8;
        this.b = n9;
    }

    public final Object invoke(Object object) {
        int n8 = this.a;
        int n9 = this.b;
        object = (b)object;
        return q.l(n8, n9, (b)object);
    }
}


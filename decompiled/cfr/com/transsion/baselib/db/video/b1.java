/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.d1;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class b1
implements Function1 {
    public final /* synthetic */ d1 a;
    public final /* synthetic */ String b;

    public /* synthetic */ b1(d1 d12, String string2) {
        this.a = d12;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        d1 d12 = this.a;
        String string2 = this.b;
        object = (b)object;
        return d1.A(d12, string2, (b)object);
    }
}


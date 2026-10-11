/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.q;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class k
implements Function1 {
    public final /* synthetic */ String a;

    public /* synthetic */ k(String string2) {
        this.a = string2;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        object = (b)object;
        return q.p(string2, (b)object);
    }
}


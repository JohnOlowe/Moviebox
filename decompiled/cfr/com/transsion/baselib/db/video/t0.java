/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.d1;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class t0
implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public /* synthetic */ t0(String string2, String string3) {
        this.a = string2;
        this.b = string3;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        String string3 = this.b;
        object = (b)object;
        return d1.r(string2, string3, (b)object);
    }
}


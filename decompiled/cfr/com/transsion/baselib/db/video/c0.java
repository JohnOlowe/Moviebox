/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.n0;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class c0
implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ c0(String string2, String string3, String string4) {
        this.a = string2;
        this.b = string3;
        this.c = string4;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        String string3 = this.b;
        String string4 = this.c;
        object = (b)object;
        return n0.I(string2, string3, string4, (b)object);
    }
}


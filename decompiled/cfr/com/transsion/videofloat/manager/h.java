/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.manager.i;
import kotlin.jvm.functions.Function1;
import sx.a;

public final class h
implements Function1 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ i b;
    public final /* synthetic */ px.a c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ a e;

    public /* synthetic */ h(Function1 function1, i i8, px.a a9, boolean bl, a a10) {
        this.a = function1;
        this.b = i8;
        this.c = a9;
        this.d = bl;
        this.e = a10;
    }

    public final Object invoke(Object object) {
        Function1 function1 = this.a;
        i i8 = this.b;
        px.a a9 = this.c;
        boolean bl = this.d;
        a a10 = this.e;
        boolean bl2 = (Boolean)object;
        return i.h(function1, i8, a9, bl, a10, bl2);
    }
}


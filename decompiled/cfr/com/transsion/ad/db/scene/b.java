/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import com.transsion.ad.db.scene.g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ g a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;

    public /* synthetic */ b(g g9, String string2, String string3, long l8) {
        this.a = g9;
        this.b = string2;
        this.c = string3;
        this.d = l8;
    }

    public final Object invoke(Object object) {
        g g9 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        long l8 = this.d;
        Object object2 = object;
        object2 = (Continuation)object;
        return g.i(g9, string2, string3, l8, (Continuation)object2);
    }
}


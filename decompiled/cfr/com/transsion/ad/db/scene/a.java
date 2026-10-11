/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import com.transsion.ad.db.scene.g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ g a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ a(g g9, String string2, String string3, long l8, long l9, int n8) {
        this.a = g9;
        this.b = string2;
        this.c = string3;
        this.d = l8;
        this.e = l9;
        this.f = n8;
    }

    public final Object invoke(Object object) {
        g g9 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        long l8 = this.d;
        long l9 = this.e;
        int n8 = this.f;
        Object object2 = object;
        object2 = (Continuation)object;
        return g.j(g9, string2, string3, l8, l9, n8, (Continuation)object2);
    }
}


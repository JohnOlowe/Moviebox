/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import com.transsion.ad.db.scene.g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ g a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ d(g g9, String string2, String string3) {
        this.a = g9;
        this.b = string2;
        this.c = string3;
    }

    public final Object invoke(Object object) {
        g g9 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        object = (Continuation)object;
        return g.g(g9, string2, string3, (Continuation)object);
    }
}


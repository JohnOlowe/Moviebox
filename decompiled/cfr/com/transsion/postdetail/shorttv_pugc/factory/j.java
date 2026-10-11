/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import com.transsion.postdetail.shorttv_pugc.factory.i;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import st.a;
import yj.c;

public final class j
implements a {
    private final Lazy a;

    public j() {
        Object object = new i();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ c b() {
        return j.d();
    }

    private final c c() {
        return (c)this.a.getValue();
    }

    private static final c d() {
        return (c)yj.a.a.a(c.class);
    }

    public void a(long l8) {
        c c9 = this.c();
        if (c9 != null) {
            c9.a(l8);
        }
    }
}


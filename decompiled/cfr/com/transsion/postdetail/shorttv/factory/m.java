/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import com.transsion.postdetail.shorttv.factory.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import qs.a;
import yj.c;

public final class m
implements a {
    private final Lazy a;

    public m() {
        Object object = new l();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ c c() {
        return m.e();
    }

    private final c d() {
        return (c)this.a.getValue();
    }

    private static final c e() {
        return (c)yj.a.a.a(c.class);
    }

    public void a(long l8) {
        c c9 = this.d();
        if (c9 != null) {
            c9.a(l8);
        }
    }

    public void b(long l8) {
        c c9 = this.d();
        if (c9 != null) {
            c9.b(l8);
        }
    }
}


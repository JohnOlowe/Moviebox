/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import com.transsion.moviedetail.preload.d;
import com.transsion.moviedetail.preload.f;
import com.transsion.moviedetail.preload.g$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import qm.a;
import qm.e;

public final class g
extends a {
    public static final g$a a;
    private static final Lazy b;

    static {
        Object object = new g$a(null);
        a = object;
        object = new f();
        b = LazyKt.b((Function0)object);
    }

    public g() {
        e e9 = e.a;
        d d9 = new d();
        e9.e(d9);
    }

    public static /* synthetic */ g b() {
        return g.d();
    }

    public static final /* synthetic */ Lazy c() {
        return b;
    }

    private static final g d() {
        g g9 = new g();
        return g9;
    }
}


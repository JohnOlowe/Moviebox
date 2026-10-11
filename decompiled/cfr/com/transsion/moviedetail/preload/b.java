/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import androidx.lifecycle.b0;
import com.transsion.moviedetail.preload.a;
import com.transsion.moviedetail.preload.b$a;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sg.d;
import zg.c;

public final class b
extends qm.b {
    private String f;
    private Integer g;
    private boolean h;
    private final Lazy i;

    public b(String object, Integer object2, boolean bl) {
        Intrinsics.h(object, "subjectId");
        this.f = object;
        this.g = object2;
        this.h = bl;
        object = LazyThreadSafetyMode.NONE;
        object2 = new a();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), (Function0)object2);
        this.i = object;
    }

    public /* synthetic */ b(String string2, Integer n8, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            n8 = null;
        }
        if ((n9 &= 4) != 0) {
            bl = false;
        }
        this(string2, n8, bl);
    }

    public static /* synthetic */ fn.a k() {
        return b.n();
    }

    private final fn.a l() {
        return (fn.a)this.i.getValue();
    }

    private static final fn.a n() {
        return (fn.a)c.e.a().h(fn.a.class);
    }

    public void h(b0 object) {
        object = this.l();
        Object object2 = vg.a.a.a();
        String string2 = this.f;
        Integer n8 = this.g;
        object = object.g((String)object2, string2, n8);
        object2 = d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new b$a(this);
        ((j)object).subscribe((o)object2);
    }

    public final boolean m() {
        return this.h;
    }

    public final void o(boolean bl) {
        this.h = bl;
    }

    public final void p(Integer n8) {
        this.g = n8;
    }

    public final void q(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.f = string2;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.google.gson.JsonObject;
import com.transsion.moviedetail.staff.a;
import com.transsion.moviedetail.staff.a$a;
import com.transsion.moviedetail.staff.x;
import com.transsion.moviedetail.staff.y$a;
import com.transsion.moviedetail.staff.y$b;
import com.transsion.moviedetail.staff.y$c;
import com.transsion.moviedetail.staff.y$d;
import com.transsion.moviedetail.staff.y$e;
import com.transsion.moviedetail.staff.y$f;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import lz.h;
import sg.d;

public final class y
extends t0 {
    private final b0 a;
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final Lazy f;
    private int g;
    private boolean h;
    private c i;

    public y() {
        int n8;
        Object object = new b0();
        this.a = object;
        object = new b0();
        this.b = object;
        object = new b0();
        this.c = object;
        object = new b0();
        this.d = object;
        object = new b0();
        this.e = object;
        object = new x();
        this.f = object = LazyKt.b((Function0)object);
        this.g = n8 = 1;
        this.h = n8;
    }

    public static /* synthetic */ a b() {
        return y.x();
    }

    public static final /* synthetic */ c c(y y8) {
        return y8.i;
    }

    public static final /* synthetic */ a d(y y8) {
        return y8.r();
    }

    public static final /* synthetic */ b0 e(y y8) {
        return y8.e;
    }

    public static final /* synthetic */ b0 f(y y8) {
        return y8.a;
    }

    public static final /* synthetic */ b0 g(y y8) {
        return y8.b;
    }

    public static final /* synthetic */ b0 h(y y8) {
        return y8.c;
    }

    public static final /* synthetic */ b0 i(y y8) {
        return y8.d;
    }

    public static final /* synthetic */ int j(y y8) {
        return y8.g;
    }

    public static final /* synthetic */ void k(y y8, c c9) {
        y8.i = c9;
    }

    public static final /* synthetic */ void l(y y8, boolean bl) {
        y8.h = bl;
    }

    public static final /* synthetic */ void m(y y8, int n8) {
        y8.g = n8;
    }

    private final a r() {
        return (a)this.f.getValue();
    }

    private static final a x() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final void n() {
        this.c.q(null);
    }

    public final void o(String object) {
        if (object == null) {
            return;
        }
        object = a$a.b(this.r(), (String)object, null, 2, null);
        Object object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new y$a(this);
        ((j)object).subscribe((o)object2);
    }

    public final void p(String object) {
        if (object == null) {
            return;
        }
        object = a$a.a(this.r(), (String)object, null, 2, null);
        Object object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new y$b(this);
        ((j)object).subscribe((o)object2);
    }

    public final void q(String object, int n8) {
        c c9;
        int n9;
        if (object != null && (n9 = this.h) != 0 && ((c9 = this.i) == null || (n9 = c9.isDisposed()) != 0)) {
            n9 = this.g;
            int n10 = 1;
            if (n9 > n10) {
                n9 = (n9 + -2) * 60;
                n10 = ++n8 + n9;
                n8 = n10 + 59;
            }
            a a9 = this.r();
            int n11 = 16;
            int n12 = 1;
            object = a$a.c(a9, (String)object, n10, n8, n12, null, n11, null);
            Object object2 = sg.d.a.c();
            object = ((j)object).f((n)object2);
            object2 = new y$c(this);
            ((j)object).subscribe((o)object2);
        }
    }

    public final LiveData s() {
        return this.e;
    }

    public final LiveData t() {
        return this.a;
    }

    public final LiveData u() {
        return this.b;
    }

    public final LiveData v() {
        return this.c;
    }

    public final LiveData w() {
        return this.d;
    }

    public final void y(String object, int n8) {
        if (object == null) {
            return;
        }
        Object object2 = new JsonObject();
        ((JsonObject)object2).addProperty("staffId", (String)object);
        object = n8;
        ((JsonObject)object2).addProperty("action", (Number)object);
        object = j.t(object2);
        y$d y$d = new y$d((JsonObject)object2);
        object = ((j)object).u(y$d);
        object2 = new y$e(this);
        object = ((j)object).n((h)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new y$f(this, n8);
        ((j)object).subscribe((o)object2);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.k$a;
import com.transsion.transfer.impl.k$b;
import com.transsion.transfer.impl.k$c;
import iv.h;
import iv.h$a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

public final class k
extends b {
    private final b0 b;
    private final b0 c;
    private final jv.b d;
    private final jv.b e;
    private final b0 f;
    private g g;
    private final g h;
    private final Function4 i;
    private final k$c j;

    public k(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new jv.b();
        this.e = object = new jv.b();
        this.f = object = new b0();
        this.h = object = new k$b(this);
        this.i = object = new k$a(this);
        this.j = object = new k$c(this);
    }

    public static final /* synthetic */ b0 c(k k8) {
        return k8.c;
    }

    public static final /* synthetic */ b0 d(k k8) {
        return k8.f;
    }

    public static final /* synthetic */ b0 e(k k8) {
        return k8.b;
    }

    public static final /* synthetic */ String f(k k8) {
        return k8.q();
    }

    public static final /* synthetic */ g g(k k8) {
        return k8.g;
    }

    public static final /* synthetic */ jv.b h(k k8) {
        return k8.e;
    }

    public static final /* synthetic */ jv.b i(k k8) {
        return k8.d;
    }

    private final String q() {
        String string2 = Build.MODEL;
        Intrinsics.g(string2, "MODEL");
        return string2;
    }

    public final void A() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.j;
        object.a((i)object2);
        object2 = this.i;
        object.b((Function4)object2);
        object.open();
        kv.b.a.r();
    }

    public final void B(g g9) {
        this.g = g9;
    }

    public final void C() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.j;
        object.a((i)object2);
        object2 = this.i;
        object.b((Function4)object2);
        object.d();
    }

    public final boolean j() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.j;
        object.a((i)object2);
        object2 = this.i;
        object.b((Function4)object2);
        return ((Collection)object.c()).isEmpty() ^ true;
    }

    public final LiveData k() {
        return this.c;
    }

    public final List l() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.j;
        object.a((i)object2);
        object2 = this.i;
        object.b((Function4)object2);
        return object.c();
    }

    public final List m() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.j;
        object.a((i)object2);
        object2 = this.i;
        object.b((Function4)object2);
        return object.i();
    }

    public final LiveData n() {
        return this.f;
    }

    public final LiveData o() {
        return this.b;
    }

    protected void onCleared() {
        super.onCleared();
        h$a h$a = iv.h.s;
        Object object = this.b();
        object = h$a.b((Context)object);
        Object object2 = this.j;
        object.g((i)object2);
        object = this.b();
        object = h$a.b((Context)object);
        object2 = this.i;
        object.h((Function4)object2);
        object = this.b();
        h$a.b((Context)object).e(null);
    }

    public final String p() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.j;
        object.a((i)object2);
        object2 = this.i;
        object.b((Function4)object2);
        object = object.i();
        object2 = new StringBuilder();
        String string2 = "getCurClientName: getCurClientName:";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(object);
        object2 = object;
        object2 = (Collection)object;
        boolean bl = object2.isEmpty();
        if (!bl) {
            bl = false;
            object2 = null;
            object = (String)object.get(0);
        } else {
            object = null;
        }
        return object;
    }

    public final Function4 r() {
        return this.i;
    }

    public final int s() {
        return mv.b.a.f().size();
    }

    public final String t() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.i;
        object.b((Function4)object2);
        return object.j();
    }

    public final LiveData u() {
        return this.e;
    }

    public final LiveData v() {
        return this.d;
    }

    public final int w() {
        mv.b b9 = mv.b.a;
        int n8 = b9.g().size();
        int n9 = b9.h().size();
        return n8 + n9;
    }

    public final void x() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.j;
        object.a((i)object2);
        object2 = this.i;
        object.b((Function4)object2);
    }

    public final boolean y() {
        Object object = iv.h.s;
        Object object2 = this.b();
        object = ((h$a)object).b((Context)object2);
        object2 = this.h;
        object.e((g)object2);
        object2 = this.i;
        object.b((Function4)object2);
        return object.isRunning();
    }

    public final void z(int n8) {
        Object object = iv.h.s;
        Object object2 = this.b();
        object2 = ((h$a)object).b((Context)object2).c();
        Object object3 = new StringBuilder();
        String string2 = "notifyClientCMD: clientIps:";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(object2);
        object3 = object2;
        object3 = (Collection)object2;
        boolean bl = object3.isEmpty();
        if (!bl) {
            object3 = this.b();
            object = ((h$a)object).b((Context)object3);
            object3 = this.h;
            object.e((g)object3);
            object3 = this.j;
            object.a((i)object3);
            object3 = this.i;
            object.b((Function4)object3);
            bl = false;
            object3 = null;
            object2 = (String)object2.get(0);
            object.f((String)object2, n8);
        }
    }
}


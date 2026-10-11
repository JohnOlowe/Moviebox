/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.transsion.member.e;
import com.transsion.member.f$a;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sg.d;
import vm.a;
import vm.a$a;
import zg.c;

public final class f
extends b {
    private final Lazy b;
    private final b0 c;

    public f(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new e();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
    }

    public static /* synthetic */ a c() {
        return f.h();
    }

    public static final /* synthetic */ b0 d(f f9) {
        return f9.c;
    }

    private final a g() {
        return (a)this.b.getValue();
    }

    private static final a h() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final void e() {
        j j8 = a$a.m(this.g(), null, null, 3, null);
        Object object = d.a.c();
        j8 = j8.f((n)object);
        object = new f$a(this);
        j8.subscribe((o)object);
    }

    public final LiveData f() {
        return this.c;
    }
}


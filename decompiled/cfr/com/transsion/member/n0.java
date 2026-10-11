/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.transsion.member.bean.request.MemberPromoCodeReq;
import com.transsion.member.m0;
import com.transsion.member.n0$a;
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

public final class n0
extends b {
    private final Lazy b;
    private final b0 c;

    public n0(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new m0();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
    }

    public static /* synthetic */ a c() {
        return n0.g();
    }

    public static final /* synthetic */ b0 d(n0 n02) {
        return n02.c;
    }

    private final a f() {
        return (a)this.b.getValue();
    }

    private static final a g() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final LiveData e() {
        return this.c;
    }

    public final void h(String object) {
        Intrinsics.h(object, "code");
        Object object2 = this.f();
        MemberPromoCodeReq memberPromoCodeReq = new MemberPromoCodeReq((String)object);
        object = a$a.l((a)object2, null, memberPromoCodeReq, 1, null);
        object2 = d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new n0$a(this);
        ((j)object).subscribe((o)object2);
    }
}


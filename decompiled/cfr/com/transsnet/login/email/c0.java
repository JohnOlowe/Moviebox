/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t0;
import com.tencent.mmkv.MMKV;
import com.transsnet.login.email.a;
import com.transsnet.login.email.b0;
import com.transsnet.login.email.c0$a;
import com.transsnet.login.email.c0$b;
import com.transsnet.login.email.c0$c;
import com.transsnet.login.email.c0$d;
import com.transsnet.login.email.c0$e;
import com.transsnet.login.email.c0$f;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import org.json.JSONObject;
import sg.d;
import vy.f;
import zg.c;

public final class c0
extends t0 {
    private final Lazy a;
    private final androidx.lifecycle.b0 b;
    private final androidx.lifecycle.b0 c;
    private final androidx.lifecycle.b0 d;

    public c0() {
        Object object = new b0();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = new androidx.lifecycle.b0();
        this.c = object = new androidx.lifecycle.b0();
        this.d = object = new androidx.lifecycle.b0();
    }

    public static /* synthetic */ a b() {
        return c0.l();
    }

    public static final /* synthetic */ androidx.lifecycle.b0 c(c0 c02) {
        return c02.b;
    }

    public static final /* synthetic */ androidx.lifecycle.b0 d(c0 c02) {
        return c02.c;
    }

    public static final /* synthetic */ a e(c0 c02) {
        return c02.k();
    }

    public static /* synthetic */ void i(c0 c02, String string2, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 1;
        }
        c02.h(string2, n8);
    }

    private final a k() {
        return (a)this.a.getValue();
    }

    private static final a l() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final void f(String object) {
        Intrinsics.h(object, "email");
        Object object2 = j.t(object);
        c0$a c0$a = new c0$a((String)object);
        object = ((j)object2).u(c0$a);
        object2 = new c0$b(this);
        object = ((j)object).n((h)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new c0$c(this);
        ((j)object).subscribe((o)object2);
    }

    public final LiveData g() {
        return this.b;
    }

    public final void h(String string2, int n8) {
        long l8;
        long l9;
        Intrinsics.h(string2, "email");
        Object object = f.a.b();
        long l10 = 0L;
        long l11 = ((MMKV)object).getLong(string2, l10);
        long l12 = SystemClock.elapsedRealtime() - l11;
        long l13 = l10 == l12 ? 0 : (l10 < l12 ? -1 : 1);
        if (l13 <= 0 && (l13 = (l9 = l12 - (l8 = 60000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            this.c.q(string2);
            return;
        }
        object = new JSONObject();
        ((JSONObject)object).put("mail", string2);
        ((JSONObject)object).put("type", n8);
        ((JSONObject)object).put("authType", 1);
        j j8 = j.t(object);
        c0$d c0$d = new c0$d((JSONObject)object);
        j8 = j8.u(c0$d);
        object = new c0$e(this);
        j8 = j8.n((h)object);
        object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new c0$f(this, string2);
        j8.subscribe((o)object);
    }

    public final LiveData j() {
        return this.c;
    }
}


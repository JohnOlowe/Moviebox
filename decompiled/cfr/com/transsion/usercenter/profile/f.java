/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.b$a;
import com.transsion.usercenter.profile.e;
import com.transsion.usercenter.profile.f$a;
import com.transsion.usercenter.profile.f$b;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import sg.d;
import zg.c;

public final class f
extends t0 {
    public static final f$a d;
    private static boolean e;
    private final b0 a;
    private final b0 b;
    private final Lazy c;

    static {
        f$a f$a;
        d = f$a = new f$a(null);
    }

    public f() {
        Object object = new b0();
        this.a = object;
        object = new b0();
        this.b = object;
        object = new e();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b b() {
        return f.i();
    }

    public static final /* synthetic */ void c(boolean bl) {
        e = bl;
    }

    private final b f() {
        return (b)this.c.getValue();
    }

    private static final b i() {
        return (b)zg.c.e.a().h(b.class);
    }

    public final void d() {
        int n8 = e ? 1 : 0;
        if (n8 != 0) {
            return;
        }
        n8 = 1;
        e = n8;
        j j8 = b$a.a(this.f(), null, n8, null);
        Object object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new f$b(this);
        j8.subscribe((o)object);
    }

    public final void e() {
        b0 b02 = this.a;
        Integer n8 = 0;
        b02.q(n8);
    }

    public final b0 g() {
        return this.b;
    }

    public final b0 h() {
        return this.a;
    }
}


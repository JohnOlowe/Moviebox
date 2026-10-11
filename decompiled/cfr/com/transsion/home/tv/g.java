/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.home.tv.f;
import com.transsion.home.tv.g$a;
import com.transsion.home.tv.g$b;
import com.transsion.home.tv.g$c;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ql.a;
import sg.d;
import zg.c;

public final class g
extends t0 {
    public static final g$a f;
    public static final int g;
    private final b0 a;
    private final b0 b;
    private boolean c;
    private String d;
    private final Lazy e;

    static {
        g$a g$a;
        f = g$a = new g$a(null);
        g = 8;
    }

    public g() {
        Object object = new b0();
        this.a = object;
        object = new b0();
        this.b = object;
        this.c = true;
        object = new f();
        this.e = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a b() {
        return com.transsion.home.tv.g.m();
    }

    public static final /* synthetic */ void c(g g9, String string2) {
        g9.d = string2;
    }

    private final void d(String object, String string2) {
        object = this.g().d(string2, 20, (String)object);
        Object object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new g$b(this, string2);
        ((j)object).subscribe((o)object2);
    }

    private final a g() {
        return (a)this.e.getValue();
    }

    private static final a m() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final b0 e() {
        return this.a;
    }

    public final b0 f() {
        return this.b;
    }

    public final boolean h() {
        int n8;
        String string2 = this.d;
        int n9 = 1;
        if (string2 != null && (n8 = string2.length()) != 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n9;
        }
        return (n8 ^ n9) != 0;
    }

    public final boolean i() {
        return this.c;
    }

    public final void j(String string2) {
        Intrinsics.h(string2, "channelId");
        j j8 = this.g().b(string2);
        Object object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new g$c(string2, this);
        j8.subscribe((o)object);
    }

    public final void k(String string2) {
        int n8;
        Intrinsics.h(string2, "countryCode");
        String string3 = this.d;
        if (string3 != null && (n8 = string3.length()) != 0) {
            this.c = false;
            this.d(string2, string3);
            return;
        }
        lg.a.a.x("TvLiveDetailViewModel", "loadMoreChannelList: nextPage is null, stop", false);
    }

    public final void l(String string2) {
        Intrinsics.h(string2, "countryCode");
        this.c = true;
        this.d = null;
        this.d(string2, "1");
    }
}


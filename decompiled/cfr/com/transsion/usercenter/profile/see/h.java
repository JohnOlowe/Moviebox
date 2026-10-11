/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.b$a;
import com.transsion.usercenter.profile.see.g;
import com.transsion.usercenter.profile.see.h$a;
import com.transsion.usercenter.profile.see.h$b;
import com.transsnet.downloader.viewmodel.a0;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import sg.d;
import zg.c;

public final class h
extends androidx.lifecycle.b {
    private final Lazy b;
    private int c;
    private int d;
    private ArrayList e;
    private final b0 f;
    private final b0 g;
    private final b0 h;

    public h(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = LazyThreadSafetyMode.NONE;
        g g9 = new g();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), g9);
        this.b = object;
        this.c = 1;
        this.d = 10;
        super();
        this.e = object;
        super();
        this.f = object;
        super();
        this.g = object;
        super();
        this.h = object;
    }

    public static /* synthetic */ b c() {
        return com.transsion.usercenter.profile.see.h.p();
    }

    public static final /* synthetic */ String d(h h9, long l8) {
        return h9.j(l8);
    }

    public static final /* synthetic */ b0 e(h h9) {
        return h9.h;
    }

    public static final /* synthetic */ ArrayList f(h h9) {
        return h9.e;
    }

    public static final /* synthetic */ b0 g(h h9) {
        return h9.f;
    }

    public static final /* synthetic */ void h(h h9, int n8) {
        h9.c = n8;
    }

    public static final /* synthetic */ void i(h h9, int n8) {
        h9.d = n8;
    }

    private final String j(long l8) {
        a0 a02 = a0.a;
        long l9 = 1000;
        return a02.z(l8 *= l9);
    }

    private final b m() {
        return (b)this.b.getValue();
    }

    private static final b p() {
        return (b)zg.c.e.a().h(b.class);
    }

    public final LiveData k() {
        return this.h;
    }

    public final LiveData l() {
        return this.g;
    }

    public final LiveData n() {
        return this.f;
    }

    public final void o(String object, int n8) {
        Intrinsics.h(object, "userId");
        b b9 = this.m();
        int n9 = this.c;
        int n10 = this.d;
        object = b$a.i(b9, (String)object, n9, n10, n8, null, 16, null);
        Object object2 = new h$a(this);
        object = ((j)object).n((lz.h)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new h$b(this);
        ((j)object).subscribe((o)object2);
    }

    public final void q(String string2, int n8) {
        Intrinsics.h(string2, "userId");
        this.c = 1;
        this.d = 10;
        this.e.clear();
        this.o(string2, n8);
    }
}


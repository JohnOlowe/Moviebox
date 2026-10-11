/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.content.Context;
import android.content.Intent;
import com.transsion.sunflower.FSNConfig;
import com.transsion.sunflower.FSNManager;
import com.transsion.sunflower.R$mipmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    private final Context a;
    private Function1 b;
    private Function1 c;
    private Function0 d;
    private Function0 e;
    private FSNConfig f;
    private int g;
    private boolean h;
    private Intent i;

    public d(Context context) {
        int n8;
        Intrinsics.h(context, "ctx");
        this.a = context;
        this.g = n8 = R$mipmap.ic_launcher;
    }

    public final FSNManager a() {
        return FSNManager.f.b(this);
    }

    public final FSNConfig b() {
        return this.f;
    }

    public final Context c() {
        return this.a;
    }

    public final int d() {
        return this.g;
    }

    public final Function1 e() {
        return this.b;
    }

    public final Function1 f() {
        return this.c;
    }

    public final Function0 g() {
        return this.e;
    }

    public final Intent h() {
        return this.i;
    }

    public final Function0 i() {
        return this.d;
    }

    public final boolean j() {
        return this.h;
    }

    public final void k(Function0 function0) {
        this.d = function0;
    }

    public final void l(FSNConfig fSNConfig) {
        this.f = fSNConfig;
    }

    public final void m(boolean bl) {
        this.h = bl;
    }

    public final void n(int n8) {
        this.g = n8;
    }

    public final void o(Function1 function1) {
        this.b = function1;
    }

    public final void p(Function1 function1) {
        this.c = function1;
    }

    public final void q(Function0 function0) {
        this.e = function0;
    }

    public final void r(Intent intent) {
        this.i = intent;
    }
}


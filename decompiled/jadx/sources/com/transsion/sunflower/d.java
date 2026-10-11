package com.transsion.sunflower;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Context f67200a;

    /* renamed from: b  reason: collision with root package name */
    private Function1 f67201b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f67202c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f67203d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f67204e;

    /* renamed from: f  reason: collision with root package name */
    private FSNConfig f67205f;

    /* renamed from: g  reason: collision with root package name */
    private int f67206g = R$mipmap.ic_launcher;

    /* renamed from: h  reason: collision with root package name */
    private boolean f67207h;

    /* renamed from: i  reason: collision with root package name */
    private Intent f67208i;

    public d(Context context) {
        Intrinsics.h(context, "ctx");
        this.f67200a = context;
    }

    public final FSNManager a() {
        return FSNManager.f67187f.b(this);
    }

    public final FSNConfig b() {
        return this.f67205f;
    }

    public final Context c() {
        return this.f67200a;
    }

    public final int d() {
        return this.f67206g;
    }

    public final Function1 e() {
        return this.f67201b;
    }

    public final Function1 f() {
        return this.f67202c;
    }

    public final Function0 g() {
        return this.f67204e;
    }

    public final Intent h() {
        return this.f67208i;
    }

    public final Function0 i() {
        return this.f67203d;
    }

    public final boolean j() {
        return this.f67207h;
    }

    public final void k(Function0 function0) {
        this.f67203d = function0;
    }

    public final void l(FSNConfig fSNConfig) {
        this.f67205f = fSNConfig;
    }

    public final void m(boolean z10) {
        this.f67207h = z10;
    }

    public final void n(int i11) {
        this.f67206g = i11;
    }

    public final void o(Function1 function1) {
        this.f67201b = function1;
    }

    public final void p(Function1 function1) {
        this.f67202c = function1;
    }

    public final void q(Function0 function0) {
        this.f67204e = function0;
    }

    public final void r(Intent intent) {
        this.f67208i = intent;
    }
}

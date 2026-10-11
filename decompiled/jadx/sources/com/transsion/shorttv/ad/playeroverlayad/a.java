package com.transsion.shorttv.ad.playeroverlayad;

import com.transsion.shorttv.ad.AdLoadState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private AdLoadState f64930a = AdLoadState.IDLE;

    /* renamed from: b  reason: collision with root package name */
    private e f64931b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f64932c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f64933d;

    public final void a() {
        this.f64930a = AdLoadState.DESTROYED;
        e eVar = this.f64931b;
        if (eVar != null) {
            eVar.f();
        }
        this.f64931b = null;
        this.f64932c = false;
    }

    public final e b() {
        return this.f64931b;
    }

    public final AdLoadState c() {
        return this.f64930a;
    }

    public final boolean d() {
        return this.f64933d;
    }

    public final boolean e() {
        return this.f64932c;
    }

    public final void f(e eVar) {
        this.f64931b = eVar;
    }

    public final void g(AdLoadState adLoadState) {
        Intrinsics.h(adLoadState, "<set-?>");
        this.f64930a = adLoadState;
    }

    public final void h(boolean z10) {
        this.f64933d = z10;
    }

    public final void i(boolean z10) {
        this.f64932c = z10;
    }
}

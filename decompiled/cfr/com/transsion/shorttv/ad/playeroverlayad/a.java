/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.playeroverlayad.e;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    private AdLoadState a;
    private e b;
    private boolean c;
    private boolean d;

    public a() {
        AdLoadState adLoadState;
        this.a = adLoadState = AdLoadState.IDLE;
    }

    public final void a() {
        Object object = AdLoadState.DESTROYED;
        this.a = object;
        object = this.b;
        if (object != null) {
            ((e)object).f();
        }
        this.b = null;
        this.c = false;
    }

    public final e b() {
        return this.b;
    }

    public final AdLoadState c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.c;
    }

    public final void f(e e9) {
        this.b = e9;
    }

    public final void g(AdLoadState adLoadState) {
        Intrinsics.h((Object)adLoadState, "<set-?>");
        this.a = adLoadState;
    }

    public final void h(boolean bl) {
        this.d = bl;
    }

    public final void i(boolean bl) {
        this.c = bl;
    }
}


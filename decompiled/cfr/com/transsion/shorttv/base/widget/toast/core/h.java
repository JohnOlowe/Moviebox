/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget.toast.core;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.transsion.shorttv.base.widget.toast.core.g;
import hs.a;
import hs.b;
import hs.c;
import kotlin.jvm.internal.Intrinsics;

public final class h {
    public static final h a;
    private static Application b;
    private static gs.b c;
    private static gs.c d;

    static {
        h h9;
        a = h9 = new h();
    }

    private h() {
    }

    public static /* synthetic */ void b(h h9, Application application, gs.c c9, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            c9 = d;
        }
        h9.a(application, c9);
    }

    public final void a(Application object, gs.c c9) {
        b = object;
        object = c;
        if (object == null) {
            object = new g();
            this.e((gs.b)object);
        }
        if (c9 == null) {
            c9 = new a();
        }
        a.f(c9);
    }

    public final void c(int n8, int n9, int n10) {
        this.d(n8, n9, n10, 0.0f, 0.0f);
    }

    public final void d(int n8, int n9, int n10, float f9, float f10) {
        gs.b b9 = c;
        Intrinsics.e(b9);
        gs.c c9 = d;
        Intrinsics.e(c9);
        b b10 = new b(c9, n8, n9, n10, f9, f10);
        b9.b(b10);
    }

    public final void e(gs.b b9) {
        c = b9;
        Intrinsics.e(b9);
        Application application = b;
        b9.registerStrategy(application);
    }

    public final void f(gs.c c9) {
        d = c9;
        gs.b b9 = c;
        Intrinsics.e(b9);
        b9.b(c9);
    }

    public final void g(int n8) {
        if (n8 <= 0) {
            return;
        }
        gs.c c9 = d;
        c c10 = new c(n8, c9);
        this.f(c10);
    }

    public final void h(int n8) {
        Object object = b;
        Intrinsics.e(object);
        object = ((Context)object).getResources();
        object = ((Resources)object).getText(n8);
        try {
            this.i((CharSequence)object);
        }
        catch (Resources.NotFoundException notFoundException) {
            String string2 = String.valueOf(n8);
            this.i(string2);
        }
    }

    public final void i(CharSequence charSequence) {
        int n8;
        if (charSequence != null && (n8 = charSequence.length()) != 0) {
            gs.b b9 = c;
            Intrinsics.e(b9);
            b9.a(charSequence);
        }
    }
}


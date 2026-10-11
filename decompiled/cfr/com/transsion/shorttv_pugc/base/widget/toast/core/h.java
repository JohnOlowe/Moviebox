/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.transsion.shorttv_pugc.base.widget.toast.core.g;
import kotlin.jvm.internal.Intrinsics;
import lt.b;
import mt.a;
import mt.c;

public final class h {
    public static final h a;
    private static Application b;
    private static b c;
    private static lt.c d;

    static {
        h h9;
        a = h9 = new h();
    }

    private h() {
    }

    public static /* synthetic */ void b(h h9, Application application, lt.c c9, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            c9 = d;
        }
        h9.a(application, c9);
    }

    public final void a(Application object, lt.c c9) {
        b = object;
        object = c;
        if (object == null) {
            object = new g();
            this.e((b)object);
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
        b b9 = c;
        Intrinsics.e(b9);
        lt.c c9 = d;
        Intrinsics.e(c9);
        mt.b b10 = new mt.b(c9, n8, n9, n10, f9, f10);
        b9.b(b10);
    }

    public final void e(b b9) {
        c = b9;
        Intrinsics.e(b9);
        Application application = b;
        b9.registerStrategy(application);
    }

    public final void f(lt.c c9) {
        d = c9;
        b b9 = c;
        Intrinsics.e(b9);
        b9.b(c9);
    }

    public final void g(int n8) {
        if (n8 <= 0) {
            return;
        }
        lt.c c9 = d;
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
            b b9 = c;
            Intrinsics.e(b9);
            b9.a(charSequence);
        }
    }
}


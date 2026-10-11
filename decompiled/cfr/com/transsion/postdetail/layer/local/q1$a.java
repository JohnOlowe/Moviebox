/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mmkv.MMKV;
import com.transsion.postdetail.layer.local.l1;
import com.transsion.postdetail.layer.local.m1;
import com.transsion.postdetail.layer.local.n1;
import com.transsion.postdetail.layer.local.o1;
import com.transsion.postdetail.layer.local.p1;
import com.transsion.postdetail.layer.local.q1;
import ho.j;
import ho.l;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class q1$a {
    private q1$a() {
    }

    public /* synthetic */ q1$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void a(Function0 function0) {
        q1$a.i(function0);
    }

    public static /* synthetic */ void b(View view, Function0 function0, View view2) {
        q1$a.h(view, function0, view2);
    }

    public static /* synthetic */ void c(View view) {
        q1$a.m(view);
    }

    public static /* synthetic */ Unit d(View view) {
        return q1$a.g(view);
    }

    public static /* synthetic */ void e(Function0 function0) {
        q1$a.j(function0);
    }

    private static final Unit g(View view) {
        q1.b.l(view);
        return Unit.a;
    }

    private static final void h(View view, Function0 function0, View object) {
        q1.b.l(view);
        object = new o1(function0);
        view.removeCallbacks((Runnable)object);
    }

    private static final void i(Function0 function0) {
        function0.invoke();
    }

    private static final void j(Function0 function0) {
        function0.invoke();
    }

    private final void l(View view) {
        ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.setDuration(300L);
        viewPropertyAnimator.alpha(0.0f);
        p1 p12 = new p1(view);
        viewPropertyAnimator.withEndAction(p12).start();
    }

    private static final void m(View view) {
        c.g(view);
    }

    public final void f(j object) {
        Object object2 = this.k();
        boolean bl = false;
        Object object3 = null;
        String string2 = "video_show_guide";
        boolean bl2 = ((MMKV)object2).getBoolean(string2, false);
        if (bl2) {
            return;
        }
        if (object != null && (object2 = ((j)object).i) != null && (object2 = ((l)object2).p) != null) {
            object2 = ((View)object2).getParent();
        } else {
            bl2 = false;
            object2 = null;
        }
        if (object2 == null) {
            return;
        }
        object = ((j)object).i.p.inflate();
        if (object != null) {
            object2 = q1.b.k();
            bl = true;
            ((MMKV)object2).putBoolean(string2, bl);
            object2 = new l1((View)object);
            object3 = new m1((View)object, (Function0)object2);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
            object3 = new n1((Function0)object2);
            long l8 = 3000L;
            ((View)object).postDelayed((Runnable)object3, l8);
        }
    }

    public final MMKV k() {
        return (MMKV)q1.b().getValue();
    }
}


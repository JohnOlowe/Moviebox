/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.appcompat.widget.x;
import androidx.core.view.d2;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv_pugc.utils.c;
import com.transsion.shorttv_pugc.utils.d;
import com.transsion.shorttv_pugc.utils.e$a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class e {
    public static final e$a c;
    private static final Lazy d;
    private List a;
    private int b;

    static {
        Object object = new e$a(null);
        c = object;
        object = new c();
        d = LazyKt.b((Function0)object);
    }

    public e() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
    }

    public static /* synthetic */ void a(FragmentActivity fragmentActivity, e e9) {
        e.f(fragmentActivity, e9);
    }

    public static /* synthetic */ e b() {
        return e.g();
    }

    public static final /* synthetic */ Lazy c() {
        return d;
    }

    private static final void f(FragmentActivity object, e object2) {
        float f9;
        int n8;
        int n9;
        int n10;
        boolean n102 = ((Activity)object).isFinishing();
        if (n102) {
            return;
        }
        if ((object = ((Activity)object).getWindow()) != null && (object = ((Window)object).getDecorView()) != null && (object = ((View)object).getRootWindowInsets()) != null) {
            object = d2.a((WindowInsets)object);
        } else {
            n10 = 0;
            object = null;
        }
        if (object != null && (n9 = x.a((Insets)object)) <= (n8 = a0.a(f9 = 40.0f))) {
            ((e)object2).b = n10 = x.a((Insets)object);
            a$a a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("on get navigation gesture height = ");
            ((StringBuilder)object2).append(n10);
            String string2 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "ImmVideoHelper", string2, false, 4, null);
            return;
        }
        a$a.f(lg.a.a, "ImmVideoHelper", "is open navigation bar 2", false, 4, null);
    }

    private static final e g() {
        e e9 = new e();
        return e9;
    }

    public final List d() {
        return this.a;
    }

    public final void e(FragmentActivity fragmentActivity) {
        Object object = "activity";
        Intrinsics.h(fragmentActivity, (String)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 < n9) {
            this.b = 0;
            return;
        }
        n8 = com.blankj.utilcode.util.d.a();
        if (n8 > (n9 = 50)) {
            a$a.f(lg.a.a, "ImmVideoHelper", "is open navigation bar", false, 4, null);
            this.b = 0;
            return;
        }
        object = fragmentActivity.getWindow();
        if (object != null) {
            object = ((Window)object).getDecorView();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            d d9 = new d(fragmentActivity, this);
            ((View)object).post(d9);
        }
    }
}


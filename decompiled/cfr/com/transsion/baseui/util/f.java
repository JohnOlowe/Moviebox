/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.transsion.baseui.util.e;
import com.transsion.baseui.util.f$a;
import kotlin.jvm.internal.Intrinsics;

public abstract class f
implements View.OnClickListener {
    public static final f$a c;
    public static final int d;
    private int a;
    private final Handler b;

    static {
        f$a f$a;
        c = f$a = new f$a(null);
        d = 8;
    }

    protected f() {
        Handler handler;
        Looper looper = Looper.getMainLooper();
        this.b = handler = new Handler(looper);
    }

    public static /* synthetic */ void a(f f9, View view) {
        f.b(f9, view);
    }

    private static final void b(f f9, View view) {
        int n8 = f9.a;
        int n9 = 1;
        if (n8 == n9) {
            f9.d(view);
        } else {
            n9 = 2;
            if (n8 >= n9) {
                f9.c(view);
            }
        }
        f9.b.removeCallbacksAndMessages(null);
        f9.a = 0;
    }

    public abstract void c(View var1);

    public abstract void d(View var1);

    public void onClick(View view) {
        Object object = "v";
        Intrinsics.h(view, (String)object);
        int n8 = this.a;
        int n9 = 1;
        this.a = n8 += n9;
        if (n8 > n9) {
            return;
        }
        object = this.b;
        e e9 = new e(this, view);
        ((Handler)object).postDelayed(e9, 300L);
    }
}


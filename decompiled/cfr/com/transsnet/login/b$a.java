/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import android.os.Handler;
import com.blankj.utilcode.util.ThreadUtils;
import com.transsnet.login.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import uh.b;

public final class b$a {
    private b$a() {
    }

    public /* synthetic */ b$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void a(int n8) {
        b$a.c(n8);
    }

    private static final void c(int n8) {
        b.a.d(n8);
    }

    public final void b(int n8) {
        Handler handler = ThreadUtils.g();
        a a9 = new a(n8);
        handler.postDelayed(a9, 500L);
    }
}


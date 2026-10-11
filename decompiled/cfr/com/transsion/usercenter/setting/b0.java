/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import com.transsion.usercenter.setting.a0;
import io.reactivex.rxjava3.disposables.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class b0
extends b {
    private final androidx.lifecycle.b0 b;
    private final androidx.lifecycle.b0 c;
    private final androidx.lifecycle.b0 d;
    private final Lazy e;
    private c f;

    public b0(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new androidx.lifecycle.b0();
        this.c = object = new androidx.lifecycle.b0();
        this.d = object = new androidx.lifecycle.b0();
        object = new a0();
        this.e = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ yw.c c() {
        return b0.d();
    }

    private static final yw.c d() {
        yw.c c9 = new yw.c();
        return c9;
    }

    private final void e() {
        boolean bl;
        c c9 = this.f;
        if (c9 != null && !(bl = c9.isDisposed()) && (c9 = this.f) != null) {
            c9.dispose();
        }
    }

    public final LiveData f() {
        return this.b;
    }

    public final LiveData g() {
        return this.c;
    }

    public final LiveData h() {
        return this.d;
    }

    protected void onCleared() {
        super.onCleared();
        this.e();
    }
}


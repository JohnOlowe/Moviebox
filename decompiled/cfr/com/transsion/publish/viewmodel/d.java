/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.transsion.publish.viewmodel.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends b {
    private final Lazy b;
    private b0 c;
    private final b0 d;

    public d(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new c();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        Boolean bl = Boolean.FALSE;
        this.d = object = new b0(bl);
    }

    public static /* synthetic */ kp.b c() {
        return com.transsion.publish.viewmodel.d.d();
    }

    private static final kp.b d() {
        kp.b b9 = new kp.b();
        return b9;
    }
}


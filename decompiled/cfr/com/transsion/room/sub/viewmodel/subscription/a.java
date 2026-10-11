/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.transsion.room.sub.viewmodel.subscription.a$a;
import kotlin.jvm.internal.Intrinsics;
import zg.c;

public final class a
extends b {
    public static final a$a e;
    private String b;
    private final lq.a c;
    private final b0 d;

    static {
        a$a a$a;
        e = a$a = new a$a(null);
    }

    public a(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = "";
        this.c = object = (lq.a)zg.c.e.a().h(lq.a.class);
        this.d = object = new b0();
    }
}


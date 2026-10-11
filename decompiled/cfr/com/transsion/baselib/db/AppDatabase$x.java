/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$x
extends c {
    AppDatabase$x() {
        super(31, 32);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE NON_AD_PLANS ADD adPlanUpdateTime TEXT");
        d9.E("ALTER TABLE NON_AD_PLANS ADD sort INTEGER");
    }
}


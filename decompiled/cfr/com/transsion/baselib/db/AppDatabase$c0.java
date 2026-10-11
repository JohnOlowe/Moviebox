/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$c0
extends c {
    AppDatabase$c0() {
        super(36, 37);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE NON_AD_PLANS ADD adShowLevel TEXT");
        d9.E("ALTER TABLE NON_AD_PLANS ADD filterClientVersion TEXT");
        d9.E("ALTER TABLE NON_AD_PLANS ADD adPlanCreateTime TEXT");
        d9.E("ALTER TABLE NON_AD_PLANS ADD appStarDesc TEXT");
        d9.E("ALTER TABLE NON_AD_PLANS ADD appSizeDesc TEXT");
    }
}


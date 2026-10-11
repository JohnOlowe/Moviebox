/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class ShortTvDatabase$a
extends c {
    ShortTvDatabase$a() {
        super(1, 2);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "db");
        d9.E("CREATE TABLE IF NOT EXISTS `short_tv_ad_unlock_state` (`subjectId` TEXT NOT NULL, `unlockedEps` TEXT NOT NULL, PRIMARY KEY(`subjectId`))");
    }
}


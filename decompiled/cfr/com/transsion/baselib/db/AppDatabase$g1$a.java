/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import androidx.room.RoomDatabase$b;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class AppDatabase$g1$a
extends RoomDatabase$b {
    AppDatabase$g1$a() {
    }

    public void a(d object) {
        Intrinsics.h(object, "db");
        super.a((d)object);
        a$a a$a = a.a;
        object = object.getPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onCreate db_name is=");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "database", string2, false, 4, null);
    }
}


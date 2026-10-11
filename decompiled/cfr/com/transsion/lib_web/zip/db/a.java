/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import com.transsion.lib_web.zip.db.a$a;
import com.transsion.lib_web.zip.db.a$b;
import com.transsion.lib_web.zip.db.a$c;
import com.transsion.lib_web.zip.db.a$d;
import kotlin.jvm.internal.Intrinsics;

public final class a
implements pm.a {
    public static final a$d e;
    private final RoomDatabase a;
    private final g b;
    private final e c;
    private final e d;

    static {
        a$d a$d;
        e = a$d = new a$d(null);
    }

    public a(RoomDatabase object) {
        Intrinsics.h(object, "__db");
        this.a = object;
        this.b = object = new a$a();
        this.c = object = new a$b();
        this.d = object = new a$c();
    }
}


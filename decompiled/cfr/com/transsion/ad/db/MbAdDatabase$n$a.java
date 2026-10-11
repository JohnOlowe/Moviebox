/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import a4.d;
import androidx.room.RoomDatabase$b;
import com.transsion.ad.db.MbAdDatabase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import oi.a;

public final class MbAdDatabase$n$a
extends RoomDatabase$b {
    MbAdDatabase$n$a() {
    }

    public void a(d object) {
        Intrinsics.h(object, "db");
        super.a((d)object);
        a a9 = a.a;
        String string2 = Reflection.b(MbAdDatabase.class).g();
        object = object.getPath();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> getInstance() --> buildDatabase() --> onCreate() --> db.path = ");
        charSequence.append((String)object);
        charSequence = charSequence.toString();
        a.c(a9, (String)charSequence, 0, false, 6, null);
    }

    public void e(d object) {
        Intrinsics.h(object, "db");
        super.e((d)object);
        a a9 = a.a;
        object = Reflection.b(MbAdDatabase.class).g();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> getInstance() --> buildDatabase() --> onOpen()");
        String string2 = stringBuilder.toString();
        a.c(a9, string2, 0, false, 6, null);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.db;

import a4.d;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.db.PushDatabase$b;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class PushDatabase$a
extends c {
    PushDatabase$a() {
        super(1, 2);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        Object object = PushDatabase.p;
        String string2 = "msg_standard";
        String string3 = "push_time";
        boolean bl = PushDatabase$b.a((PushDatabase$b)object, d9, string2, string3);
        if (!bl) {
            object = "ALTER TABLE msg_standard ADD COLUMN push_time TEXT";
            d9.E((String)object);
        }
    }
}


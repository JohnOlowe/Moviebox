/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.db;

import androidx.room.RoomDatabase;
import com.transsion.mpush.core.db.PushDatabase$a;
import com.transsion.mpush.core.db.PushDatabase$b;
import mn.a;
import mn.j;

public abstract class PushDatabase
extends RoomDatabase {
    public static final PushDatabase$b p;
    private static final PushDatabase$a q;
    private static volatile PushDatabase r;

    static {
        Object object = new PushDatabase$b(null);
        p = object;
        q = object = new PushDatabase$a();
    }

    public static final /* synthetic */ PushDatabase g0() {
        return r;
    }

    public static final /* synthetic */ PushDatabase$a h0() {
        return q;
    }

    public static final /* synthetic */ void i0(PushDatabase pushDatabase) {
        r = pushDatabase;
    }

    public abstract a j0();

    public abstract j k0();
}


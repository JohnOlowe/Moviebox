/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.RoomDatabase;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import com.transsion.shorttv.db.ShortTvDatabase$a;
import com.transsion.shorttv.db.ShortTvDatabase$b;
import com.transsion.shorttv.db.ShortTvFavoriteDao;
import y3.c;

public abstract class ShortTvDatabase
extends RoomDatabase {
    public static final ShortTvDatabase$b p;
    private static final c q;
    private static volatile ShortTvDatabase r;

    static {
        Object object = new ShortTvDatabase$b(null);
        p = object;
        q = object = new ShortTvDatabase$a();
    }

    public static final /* synthetic */ ShortTvDatabase g0() {
        return r;
    }

    public static final /* synthetic */ c h0() {
        return q;
    }

    public static final /* synthetic */ void i0(ShortTvDatabase shortTvDatabase) {
        r = shortTvDatabase;
    }

    public abstract ShortTvAdUnlockDao j0();

    public abstract ShortTvFavoriteDao k0();
}


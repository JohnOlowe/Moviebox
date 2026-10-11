/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.transsion.baselib.db.video.IShortTvFavoriteStateDao;
import com.transsion.baselib.db.video.IShortTvFavoriteStateDao$DefaultImpls;
import com.transsion.baselib.db.video.ShortTvFavoriteState;
import com.transsion.baselib.db.video.a;
import com.transsion.baselib.db.video.b;
import com.transsion.baselib.db.video.c;
import com.transsion.baselib.db.video.d$a;
import com.transsion.baselib.db.video.d$b;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class d
implements IShortTvFavoriteStateDao {
    private final RoomDatabase a;
    private final g b;
    private final e c;

    public d(RoomDatabase object) {
        this.a = object;
        this.b = object = new d$a(this);
        this.c = object = new d$b(this);
    }

    public static /* synthetic */ Unit e(d d9, ShortTvFavoriteState shortTvFavoriteState, z3.b b9) {
        return d9.i(shortTvFavoriteState, b9);
    }

    public static /* synthetic */ Unit f(d d9, ShortTvFavoriteState shortTvFavoriteState, z3.b b9) {
        return d9.k(shortTvFavoriteState, b9);
    }

    public static /* synthetic */ ShortTvFavoriteState g(String string2, z3.b b9) {
        return d.j(string2, b9);
    }

    public static List h() {
        return Collections.emptyList();
    }

    private /* synthetic */ Unit i(ShortTvFavoriteState shortTvFavoriteState, z3.b b9) {
        this.b.d(b9, shortTvFavoriteState);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ ShortTvFavoriteState j(String string2, z3.b autoCloseable) {
        Throwable throwable2;
        block11: {
            boolean bl;
            String string3;
            block10: {
                string3 = "SELECT * FROM ShortTvFavoriteState WHERE subjectId=?";
                autoCloseable = autoCloseable.D0(string3);
                bl = true;
                if (string2 == null) {
                    try {
                        autoCloseable.g(bl ? 1 : 0);
                        break block10;
                    }
                    catch (Throwable throwable2) {
                        break block11;
                    }
                }
                autoCloseable.j(bl ? 1 : 0, string2);
            }
            string2 = "subjectId";
            int n8 = k.d((z3.e)autoCloseable, string2);
            String string4 = "favoriteNum";
            int n9 = k.d((z3.e)autoCloseable, string4);
            String string5 = "hasFavorite";
            int n10 = k.d((z3.e)autoCloseable, string5);
            String string6 = "favoriteTime";
            int n11 = k.d((z3.e)autoCloseable, string6);
            boolean bl2 = autoCloseable.A0();
            Object object = null;
            if (bl2) {
                ShortTvFavoriteState shortTvFavoriteState = new ShortTvFavoriteState();
                boolean bl3 = autoCloseable.isNull(n8);
                if (bl3) {
                    n8 = 0;
                    string2 = null;
                } else {
                    string2 = autoCloseable.n0(n8);
                }
                shortTvFavoriteState.setSubjectId(string2);
                n8 = autoCloseable.isNull(n9) ? 1 : 0;
                if (n8 != 0) {
                    n8 = 0;
                    string2 = null;
                } else {
                    string2 = autoCloseable.n0(n9);
                }
                shortTvFavoriteState.setFavoriteNum(string2);
                long l8 = autoCloseable.getLong(n10);
                n8 = (int)l8;
                if (n8 == 0) {
                    bl = false;
                    string3 = null;
                }
                shortTvFavoriteState.setHasFavorite(bl);
                n8 = autoCloseable.isNull(n11) ? 1 : 0;
                if (n8 == 0) {
                    object = autoCloseable.n0(n11);
                }
                shortTvFavoriteState.setFavoriteTime((String)object);
                object = shortTvFavoriteState;
            }
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit k(ShortTvFavoriteState shortTvFavoriteState, z3.b b9) {
        this.c.c(b9, shortTvFavoriteState);
        return Unit.a;
    }

    public Object a(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        b b9 = new b(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, b9, continuation);
    }

    public Object b(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation) {
        shortTvFavoriteState.getClass();
        RoomDatabase roomDatabase = this.a;
        a a9 = new a(this, shortTvFavoriteState);
        return androidx.room.util.b.f(roomDatabase, false, true, a9, continuation);
    }

    public Object c(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation) {
        shortTvFavoriteState.getClass();
        RoomDatabase roomDatabase = this.a;
        c c9 = new c(this, shortTvFavoriteState);
        return androidx.room.util.b.f(roomDatabase, false, true, c9, continuation);
    }

    public Object d(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation) {
        return IShortTvFavoriteStateDao$DefaultImpls.a(this, shortTvFavoriteState, continuation);
    }
}


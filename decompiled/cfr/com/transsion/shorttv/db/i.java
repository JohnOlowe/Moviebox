/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.util.k;
import com.transsion.shorttv.db.ShortTvFavoriteDao;
import com.transsion.shorttv.db.ShortTvFavoriteDao$DefaultImpls;
import com.transsion.shorttv.db.ShortTvFavoriteStateBean;
import com.transsion.shorttv.db.f;
import com.transsion.shorttv.db.g;
import com.transsion.shorttv.db.h;
import com.transsion.shorttv.db.i$a;
import com.transsion.shorttv.db.i$b;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z3.b;

public final class i
implements ShortTvFavoriteDao {
    private final RoomDatabase a;
    private final androidx.room.g b;
    private final e c;

    public i(RoomDatabase object) {
        this.a = object;
        this.b = object = new i$a(this);
        this.c = object = new i$b(this);
    }

    public static /* synthetic */ Unit e(i i8, ShortTvFavoriteStateBean shortTvFavoriteStateBean, b b9) {
        return i8.i(shortTvFavoriteStateBean, b9);
    }

    public static /* synthetic */ Unit f(i i8, ShortTvFavoriteStateBean shortTvFavoriteStateBean, b b9) {
        return i8.k(shortTvFavoriteStateBean, b9);
    }

    public static /* synthetic */ ShortTvFavoriteStateBean g(String string2, b b9) {
        return i.j(string2, b9);
    }

    public static List h() {
        return Collections.emptyList();
    }

    private /* synthetic */ Unit i(ShortTvFavoriteStateBean shortTvFavoriteStateBean, b b9) {
        this.b.d(b9, shortTvFavoriteStateBean);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ ShortTvFavoriteStateBean j(String string2, b autoCloseable) {
        Throwable throwable2;
        block11: {
            boolean bl;
            String string3;
            block10: {
                string3 = "SELECT * FROM short_tv_favorite_state WHERE subjectId=?";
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
            Object object = "hasFavorite";
            int n10 = k.d((z3.e)autoCloseable, (String)object);
            String string5 = "favoriteTime";
            int n11 = k.d((z3.e)autoCloseable, string5);
            boolean bl2 = autoCloseable.A0();
            Object object2 = null;
            if (bl2) {
                bl2 = autoCloseable.isNull(n8);
                if (bl2) {
                    n8 = 0;
                    string2 = null;
                } else {
                    string2 = autoCloseable.n0(n8);
                }
                bl2 = autoCloseable.isNull(n9);
                if (bl2) {
                    n9 = 0;
                    string4 = null;
                } else {
                    string4 = autoCloseable.n0(n9);
                }
                long l8 = autoCloseable.getLong(n10);
                n10 = (int)l8;
                if (n10 == 0) {
                    bl = false;
                    string3 = null;
                }
                n10 = autoCloseable.isNull(n11) ? 1 : 0;
                if (n10 == 0) {
                    object2 = autoCloseable.n0(n11);
                }
                object2 = object = new ShortTvFavoriteStateBean(string2, string4, bl, (String)object2);
            }
            autoCloseable.close();
            return object2;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit k(ShortTvFavoriteStateBean shortTvFavoriteStateBean, b b9) {
        this.c.c(b9, shortTvFavoriteStateBean);
        return Unit.a;
    }

    public Object a(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        f f9 = new f(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, f9, continuation);
    }

    public Object b(ShortTvFavoriteStateBean shortTvFavoriteStateBean, Continuation continuation) {
        shortTvFavoriteStateBean.getClass();
        RoomDatabase roomDatabase = this.a;
        g g9 = new g(this, shortTvFavoriteStateBean);
        return androidx.room.util.b.f(roomDatabase, false, true, g9, continuation);
    }

    public Object c(ShortTvFavoriteStateBean shortTvFavoriteStateBean, Continuation continuation) {
        shortTvFavoriteStateBean.getClass();
        RoomDatabase roomDatabase = this.a;
        h h9 = new h(this, shortTvFavoriteStateBean);
        return androidx.room.util.b.f(roomDatabase, false, true, h9, continuation);
    }

    public Object d(ShortTvFavoriteStateBean shortTvFavoriteStateBean, Continuation continuation) {
        return ShortTvFavoriteDao$DefaultImpls.a(this, shortTvFavoriteStateBean, continuation);
    }
}


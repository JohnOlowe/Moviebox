/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import androidx.room.RoomDatabase;
import androidx.room.g;
import androidx.room.util.k;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import com.transsion.shorttv.db.ShortTvAdUnlockDao$DefaultImpls;
import com.transsion.shorttv.db.a;
import com.transsion.shorttv.db.b;
import com.transsion.shorttv.db.c;
import com.transsion.shorttv.db.d$a;
import com.transsion.shorttv.db.d$b;
import com.transsion.shorttv.db.e;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class d
implements ShortTvAdUnlockDao {
    private final RoomDatabase a;
    private final g b;
    private final androidx.room.e c;

    public d(RoomDatabase object) {
        this.a = object;
        this.b = object = new d$a(this);
        this.c = object = new d$b(this);
    }

    public static /* synthetic */ Unit e(d d9, e e9, z3.b b9) {
        return d9.k(e9, b9);
    }

    public static /* synthetic */ e f(String string2, z3.b b9) {
        return d.j(string2, b9);
    }

    public static /* synthetic */ Unit g(d d9, e e9, z3.b b9) {
        return d9.i(e9, b9);
    }

    public static List h() {
        return Collections.emptyList();
    }

    private /* synthetic */ Unit i(e e9, z3.b b9) {
        this.b.d(b9, e9);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ e j(String string2, z3.b autoCloseable) {
        Throwable throwable2;
        block8: {
            int n8;
            Object object;
            block7: {
                object = "SELECT * FROM short_tv_ad_unlock_state WHERE subjectId=?";
                autoCloseable = autoCloseable.D0((String)object);
                n8 = 1;
                if (string2 == null) {
                    try {
                        autoCloseable.g(n8);
                        break block7;
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                }
                autoCloseable.j(n8, string2);
            }
            string2 = "subjectId";
            int n9 = k.d((z3.e)autoCloseable, string2);
            object = "unlockedEps";
            n8 = k.d((z3.e)autoCloseable, (String)object);
            boolean bl = autoCloseable.A0();
            Object object2 = null;
            if (bl) {
                bl = autoCloseable.isNull(n9);
                if (bl) {
                    n9 = 0;
                    string2 = null;
                } else {
                    string2 = autoCloseable.n0(n9);
                }
                bl = autoCloseable.isNull(n8);
                if (!bl) {
                    object2 = autoCloseable.n0(n8);
                }
                object2 = object = new e(string2, (String)object2);
            }
            autoCloseable.close();
            return object2;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit k(e e9, z3.b b9) {
        this.c.c(b9, e9);
        return Unit.a;
    }

    public Object a(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        a a9 = new a(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, a9, continuation);
    }

    public Object b(e e9, Continuation continuation) {
        return ShortTvAdUnlockDao$DefaultImpls.a(this, e9, continuation);
    }

    public Object c(e e9, Continuation continuation) {
        e9.getClass();
        RoomDatabase roomDatabase = this.a;
        b b9 = new b(this, e9);
        return androidx.room.util.b.f(roomDatabase, false, true, b9, continuation);
    }

    public Object d(e e9, Continuation continuation) {
        e9.getClass();
        RoomDatabase roomDatabase = this.a;
        c c9 = new c(this, e9);
        return androidx.room.util.b.f(roomDatabase, false, true, c9, continuation);
    }
}


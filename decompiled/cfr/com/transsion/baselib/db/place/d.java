/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.place;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.transsion.baselib.db.place.PlaceDBBean;
import com.transsion.baselib.db.place.PlaceDao;
import com.transsion.baselib.db.place.PlaceDao$DefaultImpls;
import com.transsion.baselib.db.place.a;
import com.transsion.baselib.db.place.b;
import com.transsion.baselib.db.place.c;
import com.transsion.baselib.db.place.d$a;
import com.transsion.baselib.db.place.d$b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class d
implements PlaceDao {
    private final RoomDatabase a;
    private final g b;
    private final e c;

    public d(RoomDatabase object) {
        this.a = object;
        this.b = object = new d$a(this);
        this.c = object = new d$b(this);
    }

    public static /* synthetic */ Unit e(d d9, List list2, z3.b b9) {
        return d9.k(list2, b9);
    }

    public static /* synthetic */ Unit f(z3.b b9) {
        return d.i(b9);
    }

    public static /* synthetic */ List g(z3.b b9) {
        return d.j(b9);
    }

    public static List h() {
        return Collections.emptyList();
    }

    private static /* synthetic */ Unit i(z3.b autoCloseable) {
        Object object = "DELETE FROM place_list";
        autoCloseable = autoCloseable.D0((String)object);
        try {
            autoCloseable.A0();
            object = Unit.a;
            return object;
        }
        finally {
            autoCloseable.close();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ List j(z3.b autoCloseable) {
        Throwable throwable2;
        block7: {
            ArrayList<Object> arrayList;
            autoCloseable = autoCloseable.D0("SELECT * FROM place_list");
            String string2 = "latitude";
            try {
                boolean bl;
                int n8 = k.d((z3.e)autoCloseable, string2);
                String string3 = "longitude";
                int n9 = k.d((z3.e)autoCloseable, string3);
                String string4 = "name";
                int n10 = k.d((z3.e)autoCloseable, string4);
                String string5 = "address";
                int n11 = k.d((z3.e)autoCloseable, string5);
                String string6 = "distance";
                int n12 = k.d((z3.e)autoCloseable, string6);
                arrayList = new ArrayList<Object>();
                while (bl = autoCloseable.A0()) {
                    String string7;
                    Object object;
                    String string8;
                    double d9 = autoCloseable.getDouble(n8);
                    double d10 = autoCloseable.getDouble(n9);
                    bl = autoCloseable.isNull(n10);
                    if (bl) {
                        string8 = null;
                    } else {
                        object = autoCloseable.n0(n10);
                        string8 = object;
                    }
                    bl = autoCloseable.isNull(n11);
                    if (bl) {
                        string7 = null;
                    } else {
                        object = autoCloseable.n0(n11);
                        string7 = object;
                    }
                    bl = autoCloseable.isNull(n12);
                    Object object2 = bl ? null : (object = autoCloseable.n0(n12));
                    object = new PlaceDBBean(d9, d10, string8, string7, (String)object2);
                    arrayList.add(object);
                }
            }
            catch (Throwable throwable2) {
                break block7;
            }
            autoCloseable.close();
            return arrayList;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit k(List list2, z3.b b9) {
        this.b.c(b9, list2);
        return Unit.a;
    }

    public Object a(Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        a a9 = new a();
        return androidx.room.util.b.f(roomDatabase, false, true, a9, continuation);
    }

    public Object b(List list2, Continuation continuation) {
        list2.getClass();
        RoomDatabase roomDatabase = this.a;
        c c9 = new c(this, list2);
        return androidx.room.util.b.f(roomDatabase, false, true, c9, continuation);
    }

    public Object c(List list2, Continuation continuation) {
        return PlaceDao$DefaultImpls.a(this, list2, continuation);
    }

    public Object d(Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        b b9 = new b();
        return androidx.room.util.b.f(roomDatabase, true, false, b9, continuation);
    }
}


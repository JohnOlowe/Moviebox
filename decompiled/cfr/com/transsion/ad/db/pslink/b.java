/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import androidx.room.RoomDatabase;
import androidx.room.e;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.db.pslink.AttributionPoint$b;
import com.transsion.ad.db.pslink.a;
import com.transsion.ad.db.pslink.b$a;
import com.transsion.ad.db.pslink.b$b;
import com.transsion.ad.db.pslink.b$c;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import mi.g;
import mi.h;
import mi.i;
import mi.j;
import mi.k;

public final class b
implements a {
    private final RoomDatabase a;
    private final androidx.room.g b;
    private final AttributionPoint$b c;
    private final e d;
    private final e e;

    public b(RoomDatabase object) {
        AttributionPoint$b attributionPoint$b;
        this.c = attributionPoint$b = new AttributionPoint$b();
        this.a = object;
        this.b = object = new b$a(this);
        this.d = object = new b$b(this);
        this.e = object = new b$c(this);
    }

    public static /* synthetic */ Unit f(b b9, AttributionPoint attributionPoint, z3.b b10) {
        return b9.o(attributionPoint, b10);
    }

    public static /* synthetic */ AttributionPoint g(b b9, long l8, long l9, z3.b b10) {
        return b9.n(l8, l9, b10);
    }

    public static /* synthetic */ Unit h(b b9, AttributionPoint attributionPoint, z3.b b10) {
        return b9.m(attributionPoint, b10);
    }

    public static /* synthetic */ Unit i(b b9, AttributionPoint attributionPoint, z3.b b10) {
        return b9.q(attributionPoint, b10);
    }

    public static /* synthetic */ Boolean j(b b9, String string2, AttributionPoint$AttributionType attributionPoint$AttributionType, String string3, z3.b b10) {
        return b9.p(string2, attributionPoint$AttributionType, string3, b10);
    }

    static /* bridge */ /* synthetic */ AttributionPoint$b k(b b9) {
        return b9.c;
    }

    public static List l() {
        return Collections.emptyList();
    }

    private /* synthetic */ Unit m(AttributionPoint attributionPoint, z3.b b9) {
        this.d.c(b9, attributionPoint);
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ AttributionPoint n(long l8, long l9, z3.b b9) {
        void var6_7;
        AutoCloseable autoCloseable;
        block11: {
            Object object;
            block10: {
                Object object2;
                block9: {
                    String string2;
                    int n8;
                    String string3;
                    int n9;
                    int n10;
                    Object object3 = "SELECT * FROM attribution_points WHERE ? - updateTimestamp >= ? ORDER BY CASE type WHEN 'CLICK' THEN 0 ELSE 1 END, failCount ASC, updateTimestamp DESC LIMIT 1";
                    autoCloseable = b9;
                    autoCloseable = b9.D0((String)object3);
                    int n11 = 1;
                    long l10 = l8;
                    try {
                        autoCloseable.c(n11, l8);
                        n11 = 2;
                        l10 = l9;
                        autoCloseable.c(n11, l9);
                        object3 = "id";
                        n11 = androidx.room.util.k.d((z3.e)autoCloseable, (String)object3);
                        object2 = "psId";
                        int n12 = androidx.room.util.k.d((z3.e)autoCloseable, (String)object2);
                        String string4 = "failCount";
                        int n13 = androidx.room.util.k.d((z3.e)autoCloseable, string4);
                        String string5 = "reportUrl";
                        int n14 = androidx.room.util.k.d((z3.e)autoCloseable, string5);
                        String string6 = "type";
                        int n15 = androidx.room.util.k.d((z3.e)autoCloseable, string6);
                        String string7 = "updateTimestamp";
                        n10 = androidx.room.util.k.d((z3.e)autoCloseable, string7);
                        boolean bl = autoCloseable.A0();
                        object = null;
                        if (!bl) break block9;
                        long l11 = autoCloseable.getLong(n11);
                        n9 = (int)l11;
                        n11 = autoCloseable.isNull(n12) ? 1 : 0;
                        if (n11 != 0) {
                            string3 = null;
                        } else {
                            object3 = autoCloseable.n0(n12);
                            string3 = object3;
                        }
                        l10 = autoCloseable.getLong(n13);
                        n8 = (int)l10;
                        n11 = autoCloseable.isNull(n14) ? 1 : 0;
                        if (n11 != 0) {
                            string2 = null;
                        } else {
                            object3 = autoCloseable.n0(n14);
                            string2 = object3;
                        }
                        n11 = autoCloseable.isNull(n15) ? 1 : 0;
                        if (n11 == 0) {
                            object = autoCloseable.n0(n15);
                        }
                        object2 = this;
                    }
                    catch (Throwable throwable) {
                        b b10 = this;
                        break block11;
                    }
                    try {
                        object3 = this.c;
                        AttributionPoint$AttributionType attributionPoint$AttributionType = ((AttributionPoint$b)object3).b((String)object);
                        long l12 = autoCloseable.getLong(n10);
                        object = new AttributionPoint(n9, string3, n8, string2, attributionPoint$AttributionType, l12);
                        break block10;
                    }
                    catch (Throwable throwable) {
                        break block11;
                    }
                }
                object2 = this;
            }
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw var6_7;
    }

    private /* synthetic */ Unit o(AttributionPoint attributionPoint, z3.b b9) {
        this.b.d(b9, attributionPoint);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ Boolean p(String object, AttributionPoint$AttributionType object2, String object3, z3.b autoCloseable) {
        Throwable throwable2;
        block13: {
            boolean bl;
            String string2;
            block12: {
                string2 = "SELECT EXISTS(SELECT 1 FROM attribution_points WHERE psId = ? AND type = ? AND reportUrl = ?)";
                autoCloseable = autoCloseable.D0(string2);
                bl = true;
                if (object == null) {
                    try {
                        autoCloseable.g(bl ? 1 : 0);
                        break block12;
                    }
                    catch (Throwable throwable2) {
                        break block13;
                    }
                }
                autoCloseable.j(bl ? 1 : 0, (String)object);
            }
            object = this.c;
            object = ((AttributionPoint$b)object).a((AttributionPoint$AttributionType)((Object)object2));
            int n8 = 2;
            if (object == null) {
                autoCloseable.g(n8);
            } else {
                autoCloseable.j(n8, (String)object);
            }
            int n9 = 3;
            if (object3 == null) {
                autoCloseable.g(n9);
            } else {
                autoCloseable.j(n9, (String)object3);
            }
            n9 = autoCloseable.A0() ? 1 : 0;
            n8 = 0;
            object2 = null;
            if (n9 != 0) {
                n9 = 0;
                object = null;
                int n10 = autoCloseable.isNull(0);
                if (n10 != 0) {
                    n10 = 0;
                    object3 = null;
                } else {
                    long l8 = autoCloseable.getLong(0);
                    n10 = (int)l8;
                    object3 = n10;
                }
                if (object3 != null) {
                    n8 = (Integer)object3;
                    if (n8 == 0) {
                        bl = false;
                        string2 = null;
                    }
                    object2 = bl;
                }
            }
            autoCloseable.close();
            return object2;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit q(AttributionPoint attributionPoint, z3.b b9) {
        this.e.c(b9, attributionPoint);
        return Unit.a;
    }

    public Object a(AttributionPoint attributionPoint, Continuation continuation) {
        attributionPoint.getClass();
        RoomDatabase roomDatabase = this.a;
        i i8 = new i(this, attributionPoint);
        return androidx.room.util.b.f(roomDatabase, false, true, i8, continuation);
    }

    public Object b(AttributionPoint attributionPoint, Continuation continuation) {
        attributionPoint.getClass();
        RoomDatabase roomDatabase = this.a;
        k k8 = new k(this, attributionPoint);
        return androidx.room.util.b.f(roomDatabase, false, true, k8, continuation);
    }

    public Object c(String string2, AttributionPoint$AttributionType attributionPoint$AttributionType, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        g g9 = new g(this, string2, attributionPoint$AttributionType, string3);
        return androidx.room.util.b.f(roomDatabase, true, false, g9, continuation);
    }

    public Object d(long l8, long l9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        j j8 = new j(this, l8, l9);
        return androidx.room.util.b.f(roomDatabase, true, false, j8, continuation);
    }

    public Object e(AttributionPoint attributionPoint, Continuation continuation) {
        attributionPoint.getClass();
        RoomDatabase roomDatabase = this.a;
        h h9 = new h(this, attributionPoint);
        return androidx.room.util.b.f(roomDatabase, false, true, h9, continuation);
    }
}


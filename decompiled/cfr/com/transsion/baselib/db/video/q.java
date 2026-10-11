/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.ShortTVPlayDao$DefaultImpls;
import com.transsion.baselib.db.video.i;
import com.transsion.baselib.db.video.j;
import com.transsion.baselib.db.video.k;
import com.transsion.baselib.db.video.l;
import com.transsion.baselib.db.video.m;
import com.transsion.baselib.db.video.n;
import com.transsion.baselib.db.video.o;
import com.transsion.baselib.db.video.p;
import com.transsion.baselib.db.video.q$a;
import com.transsion.baselib.db.video.q$b;
import com.transsion.baselib.db.video.q$c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z3.b;

public final class q
implements ShortTVPlayDao {
    private final RoomDatabase a;
    private final g b;
    private final e c;
    private final e d;

    public q(RoomDatabase object) {
        this.a = object;
        this.b = object = new q$a(this);
        this.c = object = new q$b(this);
        this.d = object = new q$c(this);
    }

    public static /* synthetic */ Unit c(q q8, ShortTVPlayBean shortTVPlayBean, b b9) {
        return q8.w(shortTVPlayBean, b9);
    }

    public static /* synthetic */ Unit k(long l8, int n8, String string2, b b9) {
        return q.x(l8, n8, string2, b9);
    }

    public static /* synthetic */ List l(int n8, int n9, b b9) {
        return q.v(n8, n9, b9);
    }

    public static /* synthetic */ Unit m(q q8, ShortTVPlayBean shortTVPlayBean, b b9) {
        return q8.y(shortTVPlayBean, b9);
    }

    public static /* synthetic */ Unit n(q q8, ShortTVPlayBean shortTVPlayBean, b b9) {
        return q8.s(shortTVPlayBean, b9);
    }

    public static /* synthetic */ Unit o(b b9) {
        return q.t(b9);
    }

    public static /* synthetic */ ShortTVPlayBean p(String string2, b b9) {
        return q.u(string2, b9);
    }

    public static /* synthetic */ Unit q(String string2, String string3, b b9) {
        return q.z(string2, string3, b9);
    }

    public static List r() {
        return Collections.emptyList();
    }

    private /* synthetic */ Unit s(ShortTVPlayBean shortTVPlayBean, b b9) {
        this.c.c(b9, shortTVPlayBean);
        return Unit.a;
    }

    private static /* synthetic */ Unit t(b autoCloseable) {
        Object object = "DELETE FROM SHORT_TV_PLAY";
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
    private static /* synthetic */ ShortTVPlayBean u(String string2, b b9) {
        Throwable throwable2;
        z3.e e9;
        block6: {
            int n8;
            Object object;
            String string3;
            block5: {
                string3 = string2;
                object = b9;
                e9 = b9.D0("SELECT * FROM SHORT_TV_PLAY WHERE subjectId = ?");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                e9.j(n8, string2);
            }
            string3 = "subjectId";
            int n9 = androidx.room.util.k.d(e9, string3);
            object = "id";
            n8 = androidx.room.util.k.d(e9, (String)object);
            String string4 = "ep";
            int n10 = androidx.room.util.k.d(e9, string4);
            String string5 = "se";
            int n11 = androidx.room.util.k.d(e9, string5);
            String string6 = "totalEp";
            int n12 = androidx.room.util.k.d(e9, string6);
            String string7 = "progress";
            int n13 = androidx.room.util.k.d(e9, string7);
            String string8 = "title";
            int n14 = androidx.room.util.k.d(e9, string8);
            String string9 = "description";
            int n15 = androidx.room.util.k.d(e9, string9);
            String string10 = "coverUrl";
            int n16 = androidx.room.util.k.d(e9, string10);
            String string11 = "thumbnail";
            int n17 = androidx.room.util.k.d(e9, string11);
            String string12 = "videoId";
            int n18 = androidx.room.util.k.d(e9, string12);
            String string13 = "videoUrl";
            int n19 = androidx.room.util.k.d(e9, string13);
            String string14 = "timeStamp";
            int n20 = androidx.room.util.k.d(e9, string14);
            String string15 = "subtitleSelectId";
            int n21 = androidx.room.util.k.d(e9, string15);
            boolean bl = e9.A0();
            Object object2 = null;
            if (bl) {
                bl = e9.isNull(n9);
                String string16 = bl ? null : (string3 = e9.n0(n9));
                n9 = e9.isNull(n8) ? 1 : 0;
                String string17 = n9 != 0 ? null : (string3 = e9.n0(n8));
                long l8 = e9.getLong(n10);
                n9 = (int)l8;
                l8 = e9.getLong(n11);
                n8 = (int)l8;
                long l9 = e9.getLong(n12);
                n10 = (int)l9;
                long l10 = e9.getLong(n13);
                n11 = e9.isNull(n14) ? 1 : 0;
                String string18 = n11 != 0 ? null : (string5 = e9.n0(n14));
                n11 = e9.isNull(n15) ? 1 : 0;
                String string19 = n11 != 0 ? null : (string5 = e9.n0(n15));
                n11 = e9.isNull(n16) ? 1 : 0;
                String string20 = n11 != 0 ? null : (string5 = e9.n0(n16));
                n11 = e9.isNull(n17) ? 1 : 0;
                String string21 = n11 != 0 ? null : (string5 = e9.n0(n17));
                n11 = e9.isNull(n18) ? 1 : 0;
                String string22 = n11 != 0 ? null : (string5 = e9.n0(n18));
                n11 = e9.isNull(n19) ? 1 : 0;
                String string23 = n11 != 0 ? null : (string5 = e9.n0(n19));
                long l11 = e9.getLong(n20);
                n11 = e9.isNull(n21) ? 1 : 0;
                if (n11 == 0) {
                    object2 = e9.n0(n21);
                }
                String string24 = object2;
                object2 = new ShortTVPlayBean(string16, string17, n9, n8, n10, l10, string18, string19, string20, string21, string22, string23, l11, string24);
            }
            e9.close();
            return object2;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ List v(int n8, int n9, b b9) {
        Throwable throwable2;
        AutoCloseable autoCloseable;
        block6: {
            ArrayList<Object> arrayList;
            ArrayList<Object> arrayList2;
            Object object = "SELECT * FROM SHORT_TV_PLAY WHERE coverUrl IS NOT NULL AND rowid IN (SELECT rowid FROM (SELECT rowid, subjectId, MAX(timeStamp) as maxTimeStamp FROM SHORT_TV_PLAY WHERE coverUrl IS NOT NULL GROUP BY subjectId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?;";
            autoCloseable = b9;
            autoCloseable = b9.D0((String)object);
            int n10 = 1;
            int n11 = n8;
            long l8 = n8;
            try {
                int n12;
                autoCloseable.c(n10, l8);
                n10 = 2;
                n11 = n9;
                l8 = n9;
                autoCloseable.c(n10, l8);
                object = "subjectId";
                n10 = androidx.room.util.k.d((z3.e)autoCloseable, (String)object);
                arrayList2 = "id";
                n11 = androidx.room.util.k.d((z3.e)autoCloseable, (String)((Object)arrayList2));
                String string2 = "ep";
                int n13 = androidx.room.util.k.d((z3.e)autoCloseable, string2);
                String string3 = "se";
                int n14 = androidx.room.util.k.d((z3.e)autoCloseable, string3);
                String string4 = "totalEp";
                int n15 = androidx.room.util.k.d((z3.e)autoCloseable, string4);
                String string5 = "progress";
                int n16 = androidx.room.util.k.d((z3.e)autoCloseable, string5);
                String string6 = "title";
                int n17 = androidx.room.util.k.d((z3.e)autoCloseable, string6);
                String string7 = "description";
                int n18 = androidx.room.util.k.d((z3.e)autoCloseable, string7);
                String string8 = "coverUrl";
                int n19 = androidx.room.util.k.d((z3.e)autoCloseable, string8);
                String string9 = "thumbnail";
                int n20 = androidx.room.util.k.d((z3.e)autoCloseable, string9);
                String string10 = "videoId";
                int n21 = androidx.room.util.k.d((z3.e)autoCloseable, string10);
                String string11 = "videoUrl";
                int n22 = androidx.room.util.k.d((z3.e)autoCloseable, string11);
                String string12 = "timeStamp";
                int n23 = androidx.room.util.k.d((z3.e)autoCloseable, string12);
                String string13 = "subtitleSelectId";
                int n24 = androidx.room.util.k.d((z3.e)autoCloseable, string13);
                arrayList = new ArrayList<Object>();
                while ((n12 = autoCloseable.A0()) != 0) {
                    String string14;
                    ArrayList<Object> arrayList3;
                    String string15;
                    n12 = autoCloseable.isNull(n10);
                    String string16 = null;
                    String string17 = n12 != 0 ? null : (string15 = autoCloseable.n0(n10));
                    n12 = autoCloseable.isNull(n11);
                    if (n12 != 0) {
                        n8 = n24;
                        arrayList3 = arrayList;
                        string14 = null;
                    } else {
                        string15 = autoCloseable.n0(n11);
                        n8 = n24;
                        arrayList3 = arrayList;
                        string14 = string15;
                    }
                    long l9 = autoCloseable.getLong(n13);
                    n24 = (int)l9;
                    int n25 = n11;
                    int n26 = n13;
                    l8 = autoCloseable.getLong(n14);
                    n11 = (int)l8;
                    n12 = n14;
                    long l10 = autoCloseable.getLong(n15);
                    n13 = (int)l10;
                    long l11 = autoCloseable.getLong(n16);
                    n14 = autoCloseable.isNull(n17) ? 1 : 0;
                    String string18 = n14 != 0 ? null : (string3 = autoCloseable.n0(n17));
                    n14 = autoCloseable.isNull(n18) ? 1 : 0;
                    String string19 = n14 != 0 ? null : (string3 = autoCloseable.n0(n18));
                    n14 = autoCloseable.isNull(n19) ? 1 : 0;
                    String string20 = n14 != 0 ? null : (string3 = autoCloseable.n0(n19));
                    n14 = autoCloseable.isNull(n20) ? 1 : 0;
                    String string21 = n14 != 0 ? null : (string3 = autoCloseable.n0(n20));
                    n14 = autoCloseable.isNull(n21) ? 1 : 0;
                    String string22 = n14 != 0 ? null : (string3 = autoCloseable.n0(n21));
                    n14 = autoCloseable.isNull(n22) ? 1 : 0;
                    String string23 = n14 != 0 ? null : (string3 = autoCloseable.n0(n22));
                    long l12 = autoCloseable.getLong(n23);
                    n14 = n8;
                    boolean bl = autoCloseable.isNull(n8);
                    if (!bl) {
                        string16 = autoCloseable.n0(n8);
                    }
                    n8 = n10;
                    object = new ShortTVPlayBean(string17, string14, n24, n11, n13, l11, string18, string19, string20, string21, string22, string23, l12, string16);
                    arrayList2 = arrayList3;
                    arrayList3.add(object);
                    n24 = n14;
                    n13 = n26;
                    n14 = n12;
                    arrayList = arrayList3;
                    n11 = n25;
                }
            }
            catch (Throwable throwable2) {
                break block6;
            }
            arrayList2 = arrayList;
            autoCloseable.close();
            return arrayList;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit w(ShortTVPlayBean shortTVPlayBean, b b9) {
        this.b.d(b9, shortTVPlayBean);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Unit x(long l8, int n8, String string2, b autoCloseable) {
        Throwable throwable2;
        block4: {
            block3: {
                int n9;
                block2: {
                    String string3 = "UPDATE SHORT_TV_PLAY SET progress = ?, ep = ? WHERE subjectId = ?";
                    autoCloseable = autoCloseable.D0(string3);
                    int n10 = 1;
                    try {
                        autoCloseable.c(n10, l8);
                        n9 = 2;
                        long l9 = n8;
                        autoCloseable.c(n9, l9);
                        n9 = 3;
                        if (string2 != null) break block2;
                        autoCloseable.g(n9);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                autoCloseable.j(n9, string2);
            }
            autoCloseable.A0();
            Unit unit = Unit.a;
            autoCloseable.close();
            return unit;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit y(ShortTVPlayBean shortTVPlayBean, b b9) {
        this.d.c(b9, shortTVPlayBean);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Unit z(String object, String string2, b autoCloseable) {
        Throwable throwable2;
        block6: {
            block5: {
                String string3 = "UPDATE SHORT_TV_PLAY SET subtitleSelectId = ? WHERE subjectId = ? ";
                autoCloseable = autoCloseable.D0(string3);
                int n8 = 1;
                if (object == null) {
                    try {
                        autoCloseable.g(n8);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                autoCloseable.j(n8, (String)object);
            }
            int n9 = 2;
            if (string2 == null) {
                autoCloseable.g(n9);
            } else {
                autoCloseable.j(n9, string2);
            }
            autoCloseable.A0();
            object = Unit.a;
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw throwable2;
    }

    public Object a(Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        n n8 = new n();
        return androidx.room.util.b.f(roomDatabase, false, true, n8, continuation);
    }

    public Object b(String string2, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        o o8 = new o(string3, string2);
        return androidx.room.util.b.f(roomDatabase, false, true, o8, continuation);
    }

    public Object d(int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        i i8 = new i(n9, n8);
        return androidx.room.util.b.f(roomDatabase, true, false, i8, continuation);
    }

    public Object e(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        k k8 = new k(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, k8, continuation);
    }

    public Object f(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        shortTVPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        j j8 = new j(this, shortTVPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, j8, continuation);
    }

    public Object g(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        return ShortTVPlayDao$DefaultImpls.a(this, shortTVPlayBean, continuation);
    }

    public Object h(String string2, int n8, long l8, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        p p8 = new p(l8, n8, string2);
        return androidx.room.util.b.f(roomDatabase, false, true, p8, continuation);
    }

    public Object i(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        shortTVPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        l l8 = new l(this, shortTVPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, l8, continuation);
    }

    public Object j(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        shortTVPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        m m8 = new m(this, shortTVPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, m8, continuation);
    }
}


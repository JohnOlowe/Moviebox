/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import androidx.room.RoomDatabase;
import androidx.room.util.j;
import androidx.room.util.k;
import com.transsion.baselib.db.member.MemberResolutionBean;
import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.baselib.db.member.MemberResolutionDao$DefaultImpls;
import com.transsion.baselib.db.member.a;
import com.transsion.baselib.db.member.b;
import com.transsion.baselib.db.member.c;
import com.transsion.baselib.db.member.d;
import com.transsion.baselib.db.member.e;
import com.transsion.baselib.db.member.f;
import com.transsion.baselib.db.member.g$a;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class g
implements MemberResolutionDao {
    private final RoomDatabase a;
    private final androidx.room.g b;

    public g(RoomDatabase object) {
        this.a = object;
        this.b = object = new g$a(this);
    }

    public static /* synthetic */ Object g(g g9, String string2, int n8, int n9, boolean bl, Continuation continuation) {
        return g9.q(string2, n8, n9, bl, continuation);
    }

    public static /* synthetic */ MemberResolutionBean h(String string2, int n8, int n9, z3.b b9) {
        return g.o(string2, n8, n9, b9);
    }

    public static /* synthetic */ Unit i(g g9, MemberResolutionBean memberResolutionBean, z3.b b9) {
        return g9.n(memberResolutionBean, b9);
    }

    public static /* synthetic */ Integer j(boolean bl, String string2, int n8, int n9, z3.b b9) {
        return g.r(bl, string2, n8, n9, b9);
    }

    public static /* synthetic */ Object k(g g9, String string2, int n8, int n9, boolean bl, Continuation continuation) {
        return g9.s(string2, n8, n9, bl, continuation);
    }

    public static /* synthetic */ Integer l(boolean bl, String string2, int n8, int n9, z3.b b9) {
        return g.p(bl, string2, n8, n9, b9);
    }

    public static List m() {
        return Collections.emptyList();
    }

    private /* synthetic */ Unit n(MemberResolutionBean memberResolutionBean, z3.b b9) {
        this.b.d(b9, memberResolutionBean);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ MemberResolutionBean o(String object, int n8, int n9, z3.b autoCloseable) {
        Throwable throwable2;
        block17: {
            int n10;
            String string2;
            block16: {
                string2 = "\n        SELECT * FROM member_resolution\n        WHERE subjectId = ?\n          AND se = ?\n          AND ep = ?\n        LIMIT 1\n    ";
                autoCloseable = autoCloseable.D0(string2);
                n10 = 1;
                if (object == null) {
                    try {
                        autoCloseable.g(n10);
                        break block16;
                    }
                    catch (Throwable throwable2) {
                        break block17;
                    }
                }
                autoCloseable.j(n10, (String)object);
            }
            int n11 = 2;
            long l8 = n8;
            autoCloseable.c(n11, l8);
            n11 = 3;
            long l9 = n9;
            autoCloseable.c(n11, l9);
            object = "subjectId";
            n11 = k.d((z3.e)autoCloseable, (String)object);
            String string3 = "ep";
            n8 = k.d((z3.e)autoCloseable, string3);
            String string4 = "se";
            n9 = k.d((z3.e)autoCloseable, string4);
            String string5 = "vipResolutionTip";
            int n12 = k.d((z3.e)autoCloseable, string5);
            String string6 = "isUnlock";
            int n13 = k.d((z3.e)autoCloseable, string6);
            boolean bl = autoCloseable.A0();
            Object object2 = null;
            if (bl) {
                Object object3;
                String string7;
                bl = autoCloseable.isNull(n11);
                if (bl) {
                    string7 = null;
                } else {
                    object = autoCloseable.n0(n11);
                    string7 = object;
                }
                long l10 = autoCloseable.getLong(n8);
                int n14 = (int)l10;
                l10 = autoCloseable.getLong(n9);
                int n15 = (int)l10;
                n11 = autoCloseable.isNull(n12) ? 1 : 0;
                if (n11 != 0) {
                    n11 = 0;
                    object = null;
                } else {
                    l10 = autoCloseable.getLong(n12);
                    n11 = (int)l10;
                    object = n11;
                }
                n8 = 0;
                string3 = null;
                if (object == null) {
                    object3 = null;
                } else {
                    n11 = (Integer)object;
                    if (n11 != 0) {
                        n11 = n10;
                    } else {
                        n11 = 0;
                        object = null;
                    }
                    object3 = object = Boolean.valueOf(n11 != 0);
                }
                n11 = autoCloseable.isNull(n13) ? 1 : 0;
                if (n11 != 0) {
                    n11 = 0;
                    object = null;
                } else {
                    l8 = autoCloseable.getLong(n13);
                    n11 = (int)l8;
                    object = n11;
                }
                if (object != null) {
                    n11 = (Integer)object;
                    if (n11 == 0) {
                        n10 = 0;
                        string2 = null;
                    }
                    object2 = n10 != 0;
                }
                MemberResolutionBean memberResolutionBean = object2;
                object2 = new MemberResolutionBean(string7, n14, n15, (Boolean)object3, (Boolean)((Object)memberResolutionBean));
            }
            autoCloseable.close();
            return object2;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Integer p(boolean bl, String string2, int n8, int n9, z3.b b9) {
        Throwable throwable2;
        z3.e e9;
        block4: {
            block3: {
                block2: {
                    e9 = b9.D0("\n        UPDATE member_resolution\n        SET isUnlock = ?\n        WHERE subjectId = ?\n          AND se = ?\n          AND ep = ?\n    ");
                    int n10 = 1;
                    long l8 = (long)bl;
                    try {
                        e9.c(n10, l8);
                        bl = 2;
                        if (string2 != null) break block2;
                        e9.g(bl ? 1 : 0);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                e9.j(bl ? 1 : 0, string2);
            }
            bl = 3;
            long l9 = n8;
            e9.c(bl ? 1 : 0, l9);
            bl = 4;
            l9 = n9;
            e9.c(bl ? 1 : 0, l9);
            e9.A0();
            bl = j.b(b9);
            Integer n11 = bl ? 1 : 0;
            e9.close();
            return n11;
        }
        e9.close();
        throw throwable2;
    }

    private /* synthetic */ Object q(String string2, int n8, int n9, boolean bl, Continuation continuation) {
        return MemberResolutionDao$DefaultImpls.a(this, string2, n8, n9, bl, continuation);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Integer r(boolean bl, String string2, int n8, int n9, z3.b b9) {
        Throwable throwable2;
        z3.e e9;
        block4: {
            block3: {
                block2: {
                    e9 = b9.D0("\n        UPDATE member_resolution\n        SET vipResolutionTip = ?\n        WHERE subjectId = ?\n          AND se = ?\n          AND ep = ?\n    ");
                    int n10 = 1;
                    long l8 = (long)bl;
                    try {
                        e9.c(n10, l8);
                        bl = 2;
                        if (string2 != null) break block2;
                        e9.g(bl ? 1 : 0);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                e9.j(bl ? 1 : 0, string2);
            }
            bl = 3;
            long l9 = n8;
            e9.c(bl ? 1 : 0, l9);
            bl = 4;
            l9 = n9;
            e9.c(bl ? 1 : 0, l9);
            e9.A0();
            bl = j.b(b9);
            Integer n11 = bl ? 1 : 0;
            e9.close();
            return n11;
        }
        e9.close();
        throw throwable2;
    }

    private /* synthetic */ Object s(String string2, int n8, int n9, boolean bl, Continuation continuation) {
        return MemberResolutionDao$DefaultImpls.b(this, string2, n8, n9, bl, continuation);
    }

    public Object a(String string2, int n8, int n9, boolean bl, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        b b9 = new b(this, string2, n8, n9, bl);
        return androidx.room.util.b.e(roomDatabase, b9, continuation);
    }

    public Object b(String string2, int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        a a9 = new a(string2, n8, n9);
        return androidx.room.util.b.f(roomDatabase, true, false, a9, continuation);
    }

    public Object c(String string2, int n8, int n9, boolean bl, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        f f9 = new f(bl, string2, n8, n9);
        return androidx.room.util.b.f(roomDatabase, false, true, f9, continuation);
    }

    public Object d(MemberResolutionBean memberResolutionBean, Continuation continuation) {
        memberResolutionBean.getClass();
        RoomDatabase roomDatabase = this.a;
        e e9 = new e(this, memberResolutionBean);
        return androidx.room.util.b.f(roomDatabase, false, true, e9, continuation);
    }

    public Object e(String string2, int n8, int n9, boolean bl, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        d d9 = new d(bl, string2, n8, n9);
        return androidx.room.util.b.f(roomDatabase, false, true, d9, continuation);
    }

    public Object f(String string2, int n8, int n9, boolean bl, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        c c9 = new c(this, string2, n8, n9, bl);
        return androidx.room.util.b.e(roomDatabase, c9, continuation);
    }
}


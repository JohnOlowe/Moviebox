/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import androidx.room.RoomDatabase;
import androidx.room.util.k;
import com.transsion.ad.db.scene.AdSceneLimit;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import com.transsion.ad.db.scene.AdSceneLimitDao$DefaultImpls;
import com.transsion.ad.db.scene.a;
import com.transsion.ad.db.scene.b;
import com.transsion.ad.db.scene.c;
import com.transsion.ad.db.scene.d;
import com.transsion.ad.db.scene.e;
import com.transsion.ad.db.scene.f;
import com.transsion.ad.db.scene.g$a;
import com.transsion.ad.db.scene.g$b;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class g
implements AdSceneLimitDao {
    private final RoomDatabase a;
    private final androidx.room.g b;
    private final androidx.room.e c;

    public g(RoomDatabase object) {
        this.a = object;
        this.b = object = new g$a(this);
        this.c = object = new g$b(this);
    }

    public static /* synthetic */ Object g(g g9, String string2, String string3, Continuation continuation) {
        return g9.o(string2, string3, continuation);
    }

    public static /* synthetic */ Unit h(g g9, AdSceneLimit adSceneLimit, z3.b b9) {
        return g9.s(adSceneLimit, b9);
    }

    public static /* synthetic */ Object i(g g9, String string2, String string3, long l8, Continuation continuation) {
        return g9.r(string2, string3, l8, continuation);
    }

    public static /* synthetic */ Object j(g g9, String string2, String string3, long l8, long l9, int n8, Continuation continuation) {
        return g9.n(string2, string3, l8, l9, n8, continuation);
    }

    public static /* synthetic */ Unit k(g g9, AdSceneLimit adSceneLimit, z3.b b9) {
        return g9.q(adSceneLimit, b9);
    }

    public static /* synthetic */ AdSceneLimit l(String string2, z3.b b9) {
        return g.p(string2, b9);
    }

    public static List m() {
        return Collections.emptyList();
    }

    private /* synthetic */ Object n(String string2, String string3, long l8, long l9, int n8, Continuation continuation) {
        return AdSceneLimitDao$DefaultImpls.a(this, string2, string3, l8, l9, n8, continuation);
    }

    private /* synthetic */ Object o(String string2, String string3, Continuation continuation) {
        return AdSceneLimitDao$DefaultImpls.b(this, string2, string3, continuation);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ AdSceneLimit p(String string2, z3.b autoCloseable) {
        Throwable throwable2;
        block6: {
            int n8;
            String string3;
            block5: {
                string3 = "SELECT * FROM ad_scene_limit_table WHERE sceneId = ? LIMIT 1";
                autoCloseable = autoCloseable.D0(string3);
                n8 = 1;
                if (string2 == null) {
                    try {
                        autoCloseable.g(n8);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                autoCloseable.j(n8, string2);
            }
            string2 = "sceneId";
            int n9 = k.d((z3.e)autoCloseable, string2);
            string3 = "lastDisplayAdDate";
            n8 = k.d((z3.e)autoCloseable, string3);
            String string4 = "lastDisplayAdTimestamp";
            int n10 = k.d((z3.e)autoCloseable, string4);
            String string5 = "displayTimes";
            int n11 = k.d((z3.e)autoCloseable, string5);
            boolean bl = autoCloseable.A0();
            Object object = null;
            if (bl) {
                bl = autoCloseable.isNull(n9);
                String string6 = bl ? null : (string2 = autoCloseable.n0(n9));
                n9 = autoCloseable.isNull(n8) ? 1 : 0;
                if (n9 == 0) {
                    object = autoCloseable.n0(n8);
                }
                String string7 = object;
                long l8 = autoCloseable.getLong(n10);
                long l9 = autoCloseable.getLong(n11);
                int n12 = (int)l9;
                object = new AdSceneLimit(string6, string7, l8, n12);
            }
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit q(AdSceneLimit adSceneLimit, z3.b b9) {
        this.b.d(b9, adSceneLimit);
        return Unit.a;
    }

    private /* synthetic */ Object r(String string2, String string3, long l8, Continuation continuation) {
        return AdSceneLimitDao$DefaultImpls.c(this, string2, string3, l8, continuation);
    }

    private /* synthetic */ Unit s(AdSceneLimit adSceneLimit, z3.b b9) {
        this.c.c(b9, adSceneLimit);
        return Unit.a;
    }

    public Object a(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        e e9 = new e(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, e9, continuation);
    }

    public Object b(String string2, String string3, long l8, long l9, int n8, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        a a9 = new a(this, string2, string3, l8, l9, n8);
        return androidx.room.util.b.e(roomDatabase, a9, continuation);
    }

    public Object c(String string2, String string3, long l8, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        b b9 = new b(this, string2, string3, l8);
        return androidx.room.util.b.e(roomDatabase, b9, continuation);
    }

    public Object d(String string2, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        d d9 = new d(this, string2, string3);
        return androidx.room.util.b.e(roomDatabase, d9, continuation);
    }

    public Object e(AdSceneLimit adSceneLimit, Continuation continuation) {
        adSceneLimit.getClass();
        RoomDatabase roomDatabase = this.a;
        f f9 = new f(this, adSceneLimit);
        return androidx.room.util.b.f(roomDatabase, false, true, f9, continuation);
    }

    public Object f(AdSceneLimit adSceneLimit, Continuation continuation) {
        adSceneLimit.getClass();
        RoomDatabase roomDatabase = this.a;
        c c9 = new c(this, adSceneLimit);
        return androidx.room.util.b.f(roomDatabase, false, true, c9, continuation);
    }
}


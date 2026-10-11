/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.scene;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.scene.AdSceneDisplayLimitManager$recordDisplay$1;
import com.transsion.ad.scene.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ti.p;

public final class AdSceneDisplayLimitManager {
    public static final AdSceneDisplayLimitManager a;

    static {
        AdSceneDisplayLimitManager adSceneDisplayLimitManager;
        a = adSceneDisplayLimitManager = new AdSceneDisplayLimitManager();
    }

    private AdSceneDisplayLimitManager() {
    }

    public final Object a(String string2, Continuation continuation) {
        Object object = MbAdDatabase.p;
        Object object2 = Utils.a();
        Intrinsics.g(object2, "getApp(...)");
        object2 = ((MbAdDatabase$n)object).b((Context)object2).v0();
        String string3 = p.a.c();
        long l8 = System.currentTimeMillis();
        object = com.transsion.ad.scene.a.a;
        long l9 = (long)((a)object).f(string2) * 1000L;
        int n8 = ((a)object).d(string2);
        return object2.b(string2, string3, l8, l9, n8, continuation);
    }

    public final void b(String string2) {
        Intrinsics.h(string2, "sceneId");
        n0 n02 = o0.a(y0.b());
        AdSceneDisplayLimitManager$recordDisplay$1 adSceneDisplayLimitManager$recordDisplay$1 = new AdSceneDisplayLimitManager$recordDisplay$1(string2, null);
        i.d(n02, null, null, adSceneDisplayLimitManager$recordDisplay$1, 3, null);
    }
}


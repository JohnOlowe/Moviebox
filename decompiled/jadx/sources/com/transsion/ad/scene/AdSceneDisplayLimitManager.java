package com.transsion.ad.scene;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ti.p;

/* compiled from: source */
public final class AdSceneDisplayLimitManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AdSceneDisplayLimitManager f51557a = new AdSceneDisplayLimitManager();

    private AdSceneDisplayLimitManager() {
    }

    public final Object a(String str, Continuation continuation) {
        MbAdDatabase.n nVar = MbAdDatabase.f51428p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        AdSceneLimitDao v02 = nVar.b(a11).v0();
        String c11 = p.f63667a.c();
        long currentTimeMillis = System.currentTimeMillis();
        a aVar = a.f51559a;
        return v02.b(str, c11, currentTimeMillis, ((long) aVar.f(str)) * 1000, aVar.d(str), continuation);
    }

    public final void b(String str) {
        Intrinsics.h(str, "sceneId");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AdSceneDisplayLimitManager$recordDisplay$1(str, (Continuation<? super AdSceneDisplayLimitManager$recordDisplay$1>) null), 3, (Object) null);
    }
}

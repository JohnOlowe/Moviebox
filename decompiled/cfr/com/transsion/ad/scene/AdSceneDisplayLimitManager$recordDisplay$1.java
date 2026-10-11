/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.scene;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import ti.p;

final class AdSceneDisplayLimitManager$recordDisplay$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $sceneId;
    int label;

    AdSceneDisplayLimitManager$recordDisplay$1(String string2, Continuation continuation) {
        this.$sceneId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        object = new AdSceneDisplayLimitManager$recordDisplay$1(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AdSceneDisplayLimitManager$recordDisplay$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AdSceneDisplayLimitManager$recordDisplay$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = MbAdDatabase.p;
            Application application = Utils.a();
            Intrinsics.g(application, "getApp(...)");
            AdSceneLimitDao adSceneLimitDao = ((MbAdDatabase$n)object).b(application).v0();
            String string2 = this.$sceneId;
            String string3 = p.a.c();
            long l8 = System.currentTimeMillis();
            this.label = n9;
            object = adSceneLimitDao.c(string2, string3, l8, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


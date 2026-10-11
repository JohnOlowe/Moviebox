/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.installed;

import android.content.Context;
import android.os.SystemClock;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AppInstallManager$getRecentHoursOpenEvent$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $recentHours;
    int label;

    AppInstallManager$getRecentHoursOpenEvent$2(long l8, Context context, Continuation continuation) {
        this.$recentHours = l8;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        long l8 = this.$recentHours;
        Context context = this.$context;
        object = new AppInstallManager$getRecentHoursOpenEvent$2(l8, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AppInstallManager$getRecentHoursOpenEvent$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AppInstallManager$getRecentHoursOpenEvent$2)object).invokeSuspend(object2);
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
            long l8 = SystemClock.elapsedRealtime();
            long l9 = this.$recentHours;
            object = MbAdDatabase.p;
            Context context = this.$context;
            object = ((MbAdDatabase$n)object).b(context).w0();
            this.label = n9;
            object = object.d(l8 -= l9, this);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


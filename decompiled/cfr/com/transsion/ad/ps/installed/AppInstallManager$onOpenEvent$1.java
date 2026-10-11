/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.installed;

import android.content.Context;
import android.os.SystemClock;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.ps.PSReportUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

final class AppInstallManager$onOpenEvent$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $packageName;
    int label;

    AppInstallManager$onOpenEvent$1(Context context, String string2, Continuation continuation) {
        this.$context = context;
        this.$packageName = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        String string2 = this.$packageName;
        object = new AppInstallManager$onOpenEvent$1(context, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AppInstallManager$onOpenEvent$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AppInstallManager$onOpenEvent$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = MbAdDatabase.p;
            object2 = this.$context;
            object = ((MbAdDatabase$n)object).b((Context)object2).w0();
            object2 = this.$packageName;
            long l8 = SystemClock.elapsedRealtime();
            this.label = n9;
            object = object.c((String)object2, l8, this);
            if (object == object3) {
                return object3;
            }
        }
        object2 = a.a;
        object = this.$packageName;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("AppInstallManager --> onOpenEvent(\u4fdd\u5b58\u5230\u672c\u5730\u6570\u636e\u5e93) --> packageName = ");
        ((StringBuilder)object3).append((String)object);
        String string2 = ((StringBuilder)object3).toString();
        a.m((a)object2, string2, 0, false, 6, null);
        object = PSReportUtil.a;
        object3 = this.$packageName;
        ((PSReportUtil)object).b((String)object3, "", "open");
        return Unit.a;
    }
}


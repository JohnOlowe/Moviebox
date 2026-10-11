/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.installed;

import android.content.Context;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.pslink.AppInstalledBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AppInstallManager$isMbTriggerApp$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ String $packageName;
    int label;

    AppInstallManager$isMbTriggerApp$2(Context context, String string2, Continuation continuation) {
        this.$applicationContext = context;
        this.$packageName = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$applicationContext;
        String string2 = this.$packageName;
        object = new AppInstallManager$isMbTriggerApp$2(context, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AppInstallManager$isMbTriggerApp$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AppInstallManager$isMbTriggerApp$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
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
            Object object3 = this.$applicationContext;
            object = ((MbAdDatabase$n)object).b((Context)object3).w0();
            object3 = this.$packageName;
            this.label = n9;
            object = object.b((String)object3, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (AppInstalledBean)object;
        if (object != null) {
            return Boxing.a(n9 != 0);
        }
        n9 = 0;
        return Boxing.a(n9 != 0);
    }
}


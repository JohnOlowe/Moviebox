/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class NationalInformationManager$getAllNationalInformationList$2
extends SuspendLambda
implements Function2 {
    int label;

    NationalInformationManager$getAllNationalInformationList$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new NationalInformationManager$getAllNationalInformationList$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NationalInformationManager$getAllNationalInformationList$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NationalInformationManager$getAllNationalInformationList$2)object).invokeSuspend(object2);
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
            String string2 = "getApp(...)";
            Intrinsics.g(application, string2);
            object = ((MbAdDatabase$n)object).b(application).y0();
            this.label = n9;
            object = object.c(this);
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


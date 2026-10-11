/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report.launch;

import android.app.Application;
import com.transsion.baselib.report.launch.RoomInstallReferrer;
import g5.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RoomInstallReferrer$fetchInstallReferrer$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Application $context;
    final /* synthetic */ String $referrerUrl;
    final /* synthetic */ d $response;
    int label;

    RoomInstallReferrer$fetchInstallReferrer$1(Application application, String string2, d d9, Continuation continuation) {
        this.$context = application;
        this.$referrerUrl = string2;
        this.$response = d9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Application application = this.$context;
        String string2 = this.$referrerUrl;
        d d9 = this.$response;
        object = new RoomInstallReferrer$fetchInstallReferrer$1(application, string2, d9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomInstallReferrer$fetchInstallReferrer$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomInstallReferrer$fetchInstallReferrer$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = RoomInstallReferrer.a;
            Application application = this.$context;
            String string2 = this.$referrerUrl;
            if (string2 == null) {
                string2 = "unknown";
            }
            d d9 = this.$response;
            ((RoomInstallReferrer)object).i(application, string2, d9);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


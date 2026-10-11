/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report.launch;

import com.transsion.baselib.report.launch.RoomInstallReferrer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RoomInstallReferrer$checkSnowballInstallReferrer$3
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    RoomInstallReferrer$checkSnowballInstallReferrer$3(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomInstallReferrer$checkSnowballInstallReferrer$3 roomInstallReferrer$checkSnowballInstallReferrer$3 = new RoomInstallReferrer$checkSnowballInstallReferrer$3(continuation);
        roomInstallReferrer$checkSnowballInstallReferrer$3.L$0 = object;
        return roomInstallReferrer$checkSnowballInstallReferrer$3;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomInstallReferrer$checkSnowballInstallReferrer$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomInstallReferrer$checkSnowballInstallReferrer$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block6: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block6;
            }
            ResultKt.b(object);
            object = (n0)this.L$0;
            try {
                object = Result.Companion;
                object = RoomInstallReferrer.a;
                this.label = n9;
                object = RoomInstallReferrer.d((RoomInstallReferrer)object, this);
                if (object != object2) break block6;
                return object2;
            }
            catch (Throwable throwable2) {}
        }
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return Unit.a;
    }
}


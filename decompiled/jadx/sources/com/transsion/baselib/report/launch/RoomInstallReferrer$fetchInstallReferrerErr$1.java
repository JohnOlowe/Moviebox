package com.transsion.baselib.report.launch;

import android.app.Application;
import com.cloud.tmc.kernel.constants.TmcConstants;
import g5.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.baselib.report.launch.RoomInstallReferrer$fetchInstallReferrerErr$1", f = "RoomInstallReferrer.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class RoomInstallReferrer$fetchInstallReferrerErr$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Application $context;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomInstallReferrer$fetchInstallReferrerErr$1(Application application, Continuation<? super RoomInstallReferrer$fetchInstallReferrerErr$1> continuation) {
        super(2, continuation);
        this.$context = application;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RoomInstallReferrer$fetchInstallReferrerErr$1(this.$context, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            RoomInstallReferrer.f1678a.i(this.$context, TmcConstants.ROUTE_UNKNOWN, (d) null);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RoomInstallReferrer$fetchInstallReferrerErr$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

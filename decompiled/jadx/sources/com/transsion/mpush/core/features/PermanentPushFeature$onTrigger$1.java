package com.transsion.mpush.core.features;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mpush.core.features.PermanentPushFeature$onTrigger$1", f = "PermanentPushFeature.kt", l = {71}, m = "invokeSuspend")
/* compiled from: source */
final class PermanentPushFeature$onTrigger$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PermanentPushFeature this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PermanentPushFeature$onTrigger$1(PermanentPushFeature permanentPushFeature, int i11, Continuation<? super PermanentPushFeature$onTrigger$1> continuation) {
        super(2, continuation);
        this.this$0 = permanentPushFeature;
        this.$source = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PermanentPushFeature$onTrigger$1 permanentPushFeature$onTrigger$1 = new PermanentPushFeature$onTrigger$1(this.this$0, this.$source, continuation);
        permanentPushFeature$onTrigger$1.L$0 = obj;
        return permanentPushFeature$onTrigger$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            PermanentPushFeature permanentPushFeature = this.this$0;
            int i12 = this.$source;
            Result.Companion companion = Result.Companion;
            this.label = 1;
            if (permanentPushFeature.n(i12, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        PermanentPushFeature permanentPushFeature2 = this.this$0;
        int i13 = this.$source;
        Throwable r92 = Result.m4exceptionOrNullimpl(obj2);
        if (r92 != null) {
            a.C0299a aVar = a.f27369a;
            String f12 = permanentPushFeature2.f56421a;
            a.C0299a.l(aVar, f12, "【常驻推送】处理触发异常，触发源：" + i13 + "，异常：" + r92, false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PermanentPushFeature$onTrigger$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

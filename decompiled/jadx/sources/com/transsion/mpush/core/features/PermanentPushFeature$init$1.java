package com.transsion.mpush.core.features;

import android.content.Context;
import com.transsion.mpush.core.db.PushDatabase;
import java.util.Collection;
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
@DebugMetadata(c = "com.transsion.mpush.core.features.PermanentPushFeature$init$1", f = "PermanentPushFeature.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class PermanentPushFeature$init$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ PermanentPushFeature this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PermanentPushFeature$init$1(Context context, PermanentPushFeature permanentPushFeature, Continuation<? super PermanentPushFeature$init$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = permanentPushFeature;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PermanentPushFeature$init$1(this.$context, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            Collection all = PushDatabase.f56369p.b(this.$context).k0().getAll();
            if (!all.isEmpty()) {
                this.this$0.f56426f.addAll(all);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PermanentPushFeature$init$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

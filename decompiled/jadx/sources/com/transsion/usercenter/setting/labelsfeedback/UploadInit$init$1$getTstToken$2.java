package com.transsion.usercenter.setting.labelsfeedback;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.upload.bean.TstTokenEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import yw.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$getTstToken$2", f = "UploadInit.kt", l = {54}, m = "invokeSuspend")
/* compiled from: source */
final class UploadInit$init$1$getTstToken$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $failed;
    final /* synthetic */ Function1<TstTokenEntity, Unit> $success;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UploadInit$init$1$getTstToken$2(Function1<? super TstTokenEntity, Unit> function1, Function1<? super String, Unit> function12, Continuation<? super UploadInit$init$1$getTstToken$2> continuation) {
        super(2, continuation);
        this.$success = function1;
        this.$failed = function12;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadInit$init$1$getTstToken$2(this.$success, this.$failed, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        TstTokenEntity tstTokenEntity;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a d11 = UploadInit.f69527a.f();
            String a11 = vg.a.f27554a.a();
            this.label = 1;
            obj = d11.e(a11, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        if (baseDto != null) {
            tstTokenEntity = (TstTokenEntity) baseDto.getData();
        } else {
            tstTokenEntity = null;
        }
        if (tstTokenEntity != null) {
            this.$success.invoke(tstTokenEntity);
        } else {
            this.$failed.invoke("tstToken is null");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UploadInit$init$1$getTstToken$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

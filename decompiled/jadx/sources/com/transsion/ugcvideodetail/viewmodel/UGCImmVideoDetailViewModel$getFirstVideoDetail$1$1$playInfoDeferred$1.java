package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/transsion/ugcvideodetail/api/bean/UGCVideoPlayInfo;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1", f = "UGCImmVideoDetailViewModel.kt", l = {320}, m = "invokeSuspend")
/* compiled from: source */
final class UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1 extends SuspendLambda implements Function2<n0, Continuation<? super UGCVideoPlayInfo>, Object> {
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String str, Continuation<? super UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1(this.this$0, this.$ugcVideoId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
            String str = this.$ugcVideoId;
            this.label = 1;
            obj = uGCImmVideoDetailViewModel.y(str, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                a.C0299a aVar = a.f27369a;
                a.C0299a.l(aVar, "UGCImmVideoDetailViewModel", "getVideoPlayInfo error:" + th2, false, 4, (Object) null);
                return null;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (UGCVideoPlayInfo) obj;
    }

    public final Object invoke(n0 n0Var, Continuation<? super UGCVideoPlayInfo> continuation) {
        return ((UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

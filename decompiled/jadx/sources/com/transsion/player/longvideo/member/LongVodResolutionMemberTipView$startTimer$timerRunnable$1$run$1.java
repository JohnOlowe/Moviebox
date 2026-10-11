package com.transsion.player.longvideo.member;

import go.a;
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
@DebugMetadata(c = "com.transsion.player.longvideo.member.LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1", f = "LongVodResolutionMemberTipView.kt", l = {187}, m = "invokeSuspend")
/* compiled from: source */
final class LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LongVodResolutionMemberTipView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1(LongVodResolutionMemberTipView longVodResolutionMemberTipView, Continuation<? super LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1> continuation) {
        super(2, continuation);
        this.this$0 = longVodResolutionMemberTipView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (this.this$0.f57076d != null) {
                LongVodResolutionMemberTipView longVodResolutionMemberTipView = this.this$0;
                ResolutionMemberManager resolutionMemberManager = ResolutionMemberManager.f57094a;
                a access$getCurBean$p = longVodResolutionMemberTipView.f57076d;
                this.label = 1;
                if (resolutionMemberManager.j(access$getCurBean$p, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

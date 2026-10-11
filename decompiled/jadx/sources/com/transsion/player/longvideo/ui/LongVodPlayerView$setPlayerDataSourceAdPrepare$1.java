package com.transsion.player.longvideo.ui;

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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.ui.LongVodPlayerView$setPlayerDataSourceAdPrepare$1", f = "LongVodPlayerView.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class LongVodPlayerView$setPlayerDataSourceAdPrepare$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVodPlayerView$setPlayerDataSourceAdPrepare$1(LongVodPlayerView longVodPlayerView, Continuation<? super LongVodPlayerView$setPlayerDataSourceAdPrepare$1> continuation) {
        super(2, continuation);
        this.this$0 = longVodPlayerView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVodPlayerView$setPlayerDataSourceAdPrepare$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a.C0299a.f(a.f27369a, "premium_p", "LongVodPlayerView --> playerControl?.prepare() --> 这里才是设置播放器的播放资源", false, 4, (Object) null);
            this.this$0.f57131e.prepare();
            this.this$0.f57160s0.postDelayed(this.this$0.R0, this.this$0.getPlayTimeoutStream());
            if (this.this$0.n2() && !io.a.f62019a.b()) {
                this.this$0.r0();
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LongVodPlayerView$setPlayerDataSourceAdPrepare$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

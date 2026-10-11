package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordTable;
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
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$innerLoadAd$1", f = "PlaybackInterceptAdView.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class PlaybackInterceptAdView$innerLoadAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ d $callback;
    final /* synthetic */ PlaybackRecordTable $playbackRecord;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlaybackInterceptAdView$innerLoadAd$1(PlaybackRecordTable playbackRecordTable, PlaybackInterceptAdView playbackInterceptAdView, String str, d dVar, Continuation<? super PlaybackInterceptAdView$innerLoadAd$1> continuation) {
        super(2, continuation);
        this.$playbackRecord = playbackRecordTable;
        this.this$0 = playbackInterceptAdView;
        this.$sceneId = str;
        this.$callback = dVar;
    }

    /* access modifiers changed from: private */
    public static final void d(d dVar) {
        if (dVar != null) {
            dVar.onComplete();
        }
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackInterceptAdView$innerLoadAd$1(this.$playbackRecord, this.this$0, this.$sceneId, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j11;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            PlaybackRecordTable playbackRecordTable = this.$playbackRecord;
            if (playbackRecordTable != null) {
                j11 = playbackRecordTable.getLastAdStartTimeStamp();
            } else {
                j11 = 0;
            }
            int access$getStartAdConfigT = this.this$0.getStartAdConfigT();
            if (this.this$0.l(access$getStartAdConfigT, j11)) {
                return Unit.f74408a;
            }
            a.C0299a aVar = a.f27369a;
            String access$getClassTag = this.this$0.getClassTag();
            String str = this.$sceneId;
            a.C0299a.f(aVar, "premium_p", access$getClassTag + " --> loadNativeAd() --> 当前不符合展示条件 --> sceneId = " + str + " --> startAdConfigT = " + access$getStartAdConfigT, false, 4, (Object) null);
            this.this$0.postDelayed(new j(this.$callback), 200);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PlaybackInterceptAdView$innerLoadAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

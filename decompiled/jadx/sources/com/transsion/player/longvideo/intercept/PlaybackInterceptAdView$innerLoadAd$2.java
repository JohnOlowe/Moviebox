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
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$innerLoadAd$2", f = "PlaybackInterceptAdView.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class PlaybackInterceptAdView$innerLoadAd$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ d $callback;
    final /* synthetic */ PlaybackRecordTable $playbackRecord;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlaybackInterceptAdView$innerLoadAd$2(PlaybackInterceptAdView playbackInterceptAdView, PlaybackRecordTable playbackRecordTable, String str, d dVar, Continuation<? super PlaybackInterceptAdView$innerLoadAd$2> continuation) {
        super(2, continuation);
        this.this$0 = playbackInterceptAdView;
        this.$playbackRecord = playbackRecordTable;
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
        return new PlaybackInterceptAdView$innerLoadAd$2(this.this$0, this.$playbackRecord, this.$sceneId, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j11;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            PlaybackInterceptAdView playbackInterceptAdView = this.this$0;
            int access$getEndAdConfigT = playbackInterceptAdView.getEndAdConfigT();
            PlaybackRecordTable playbackRecordTable = this.$playbackRecord;
            if (playbackRecordTable != null) {
                j11 = playbackRecordTable.getLastAdEndTimeStamp();
            } else {
                j11 = 0;
            }
            if (playbackInterceptAdView.l(access$getEndAdConfigT, j11)) {
                return Unit.f74408a;
            }
            a.C0299a aVar = a.f27369a;
            String access$getClassTag = this.this$0.getClassTag();
            String str = this.$sceneId;
            a.C0299a.f(aVar, "premium_p", access$getClassTag + " --> loadNativeAd() --> 当前不符合展示条件 --> sceneId = " + str, false, 4, (Object) null);
            this.this$0.postDelayed(new k(this.$callback), 200);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PlaybackInterceptAdView$innerLoadAd$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

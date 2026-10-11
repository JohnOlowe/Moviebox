package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.moviedetailapi.bean.Subject;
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
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$loadNativeAd$1$1", f = "PlaybackInterceptAdView.kt", l = {260}, m = "invokeSuspend")
/* compiled from: source */
final class PlaybackInterceptAdView$loadNativeAd$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ d $callback;
    final /* synthetic */ a $longVdPlayerBean;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlaybackInterceptAdView$loadNativeAd$1$1(PlaybackInterceptAdView playbackInterceptAdView, a aVar, String str, d dVar, Continuation<? super PlaybackInterceptAdView$loadNativeAd$1$1> continuation) {
        super(2, continuation);
        this.this$0 = playbackInterceptAdView;
        this.$longVdPlayerBean = aVar;
        this.$sceneId = str;
        this.$callback = dVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackInterceptAdView$loadNativeAd$1$1(this.this$0, this.$longVdPlayerBean, this.$sceneId, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PlaybackRecordDao access$getPlaybackRecordDao = this.this$0.getPlaybackRecordDao();
            Subject m11 = this.$longVdPlayerBean.m();
            if (m11 == null || (str = m11.getSubjectId()) == null) {
                str = "";
            }
            int l11 = this.$longVdPlayerBean.l();
            int e11 = this.$longVdPlayerBean.e();
            this.label = 1;
            obj = access$getPlaybackRecordDao.a(str, l11, e11, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PlaybackRecordTable playbackRecordTable = (PlaybackRecordTable) obj;
        a.C0299a aVar = lg.a.f27369a;
        String access$getClassTag = this.this$0.getClassTag();
        a.C0299a.f(aVar, "premium_p", access$getClassTag + " --> loadNativeAd() --> playbackRecord = " + playbackRecordTable, false, 4, (Object) null);
        this.this$0.k(this.$sceneId, playbackRecordTable, this.$callback);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PlaybackInterceptAdView$loadNativeAd$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

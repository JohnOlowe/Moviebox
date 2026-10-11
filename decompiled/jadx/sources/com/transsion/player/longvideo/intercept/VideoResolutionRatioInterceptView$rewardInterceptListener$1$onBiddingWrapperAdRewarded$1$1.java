package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1", f = "VideoResolutionRatioInterceptView.kt", l = {85, 96}, m = "invokeSuspend")
/* compiled from: source */
final class VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ PlaybackRecordTable $playBean;
    int label;
    final /* synthetic */ VideoResolutionRatioInterceptView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, PlaybackRecordTable playbackRecordTable, Continuation<? super VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1> continuation) {
        super(2, continuation);
        this.this$0 = videoResolutionRatioInterceptView;
        this.$playBean = playbackRecordTable;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1(this.this$0, this.$playBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PlaybackRecordDao access$getPlaybackRecordDao = this.this$0.getPlaybackRecordDao();
            String subjectId = this.$playBean.getSubjectId();
            int se2 = this.$playBean.getSe();
            int ep2 = this.$playBean.getEp();
            this.label = 1;
            obj2 = access$getPlaybackRecordDao.a(subjectId, se2, ep2, this);
            if (obj2 == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
            obj2 = obj;
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PlaybackRecordTable playbackRecordTable = (PlaybackRecordTable) obj2;
        if (playbackRecordTable == null) {
            playbackRecordTable = new PlaybackRecordTable(this.$playBean.getSubjectId(), this.$playBean.getSe(), this.$playBean.getEp(), 0, 0, false, 56, (DefaultConstructorMarker) null);
        }
        playbackRecordTable.setRewardUnlock(true);
        PlaybackRecordDao access$getPlaybackRecordDao2 = this.this$0.getPlaybackRecordDao();
        this.label = 2;
        if (access$getPlaybackRecordDao2.b(playbackRecordTable, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

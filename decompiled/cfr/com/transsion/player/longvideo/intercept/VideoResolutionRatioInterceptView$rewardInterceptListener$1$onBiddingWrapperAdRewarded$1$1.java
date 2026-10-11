/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PlaybackRecordTable $playBean;
    int label;
    final /* synthetic */ VideoResolutionRatioInterceptView this$0;

    VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, PlaybackRecordTable playbackRecordTable, Continuation continuation) {
        this.this$0 = videoResolutionRatioInterceptView;
        this.$playBean = playbackRecordTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoResolutionRatioInterceptView videoResolutionRatioInterceptView = this.this$0;
        PlaybackRecordTable playbackRecordTable = this.$playBean;
        object = new VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1(videoResolutionRatioInterceptView, playbackRecordTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            int n8;
            Object object2;
            Object object3;
            Object object4;
            int n9;
            int n10;
            Object object5;
            VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1 videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1;
            block7: {
                block3: {
                    block4: {
                        block5: {
                            videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1 = this;
                            object5 = IntrinsicsKt.f();
                            int n11 = this.label;
                            n10 = 2;
                            n9 = 1;
                            if (n11 == 0) break block3;
                            if (n11 == n9) break block4;
                            if (n11 != n10) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object5;
                    }
                    ResultKt.b(object);
                    object4 = object;
                    break block7;
                }
                ResultKt.b(object);
                object4 = VideoResolutionRatioInterceptView.access$getPlaybackRecordDao(this.this$0);
                object3 = this.$playBean.getSubjectId();
                object2 = this.$playBean;
                int n12 = ((PlaybackRecordTable)object2).getSe();
                PlaybackRecordTable playbackRecordTable = this.$playBean;
                n8 = playbackRecordTable.getEp();
                this.label = n9;
                object4 = object4.a((String)object3, n12, n8, this);
                if (object4 == object5) {
                    return object5;
                }
            }
            object4 = (PlaybackRecordTable)object4;
            if (object4 == null) {
                object2 = videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1.$playBean.getSubjectId();
                n8 = videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1.$playBean.getSe();
                int n13 = videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1.$playBean.getEp();
                int n14 = 56;
                long l8 = 0L;
                long l9 = 0L;
                object3 = object4;
                object4 = new PlaybackRecordTable((String)object2, n8, n13, l8, l9, false, n14, null);
            }
            ((PlaybackRecordTable)object4).setRewardUnlock(n9 != 0);
            PlaybackRecordDao playbackRecordDao = VideoResolutionRatioInterceptView.access$getPlaybackRecordDao(videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1.this$0);
            videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1.label = n10;
            object4 = playbackRecordDao.b((PlaybackRecordTable)object4, videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1);
            if (object4 == object5) {
                return object5;
            }
        }
        return Unit.a;
    }
}


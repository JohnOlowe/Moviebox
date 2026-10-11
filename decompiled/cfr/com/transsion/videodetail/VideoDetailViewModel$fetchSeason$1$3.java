/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.VideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

final class VideoDetailViewModel$fetchSeason$1$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    VideoDetailViewModel$fetchSeason$1$3(VideoDetailViewModel videoDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = videoDetailViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoDetailViewModel videoDetailViewModel = this.this$0;
        String string2 = this.$subjectId;
        VideoDetailViewModel$fetchSeason$1$3 videoDetailViewModel$fetchSeason$1$3 = new VideoDetailViewModel$fetchSeason$1$3(videoDetailViewModel, string2, continuation);
        videoDetailViewModel$fetchSeason$1$3.L$0 = object;
        return videoDetailViewModel$fetchSeason$1$3;
    }

    public final Object invoke(BaseDto serializable, Continuation object) {
        serializable = (VideoDetailViewModel$fetchSeason$1$3)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((VideoDetailViewModel$fetchSeason$1$3)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object list2) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(list2);
            list2 = (BaseDto)this.L$0;
            Object object = VideoDetailViewModel.k(this.this$0);
            Object object2 = ((BaseDto)((Object)list2)).getData();
            ((b0)object).q(object2);
            object = this.this$0;
            object2 = this.$subjectId;
            list2 = (ResourcesSeasonList)((BaseDto)((Object)list2)).getData();
            list2 = list2 != null ? ((ResourcesSeasonList)((Object)list2)).getSeasons() : null;
            VideoDetailViewModel.e((VideoDetailViewModel)object, (String)object2, list2);
            return Unit.a;
        }
        list2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw list2;
    }
}


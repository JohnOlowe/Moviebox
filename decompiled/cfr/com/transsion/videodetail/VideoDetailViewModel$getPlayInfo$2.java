/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.b;
import com.transsion.videodetail.b$a;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class VideoDetailViewModel$getPlayInfo$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $ep;
    final /* synthetic */ String $key;
    final /* synthetic */ int $se;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ VideoDetailMediaSource $videoDetailMediaSource;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    VideoDetailViewModel$getPlayInfo$2(VideoDetailViewModel videoDetailViewModel, String string2, int n8, int n9, VideoDetailMediaSource videoDetailMediaSource, String string3, Continuation continuation) {
        this.this$0 = videoDetailViewModel;
        this.$subjectId = string2;
        this.$se = n8;
        this.$ep = n9;
        this.$videoDetailMediaSource = videoDetailMediaSource;
        this.$key = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoDetailViewModel videoDetailViewModel = this.this$0;
        String string2 = this.$subjectId;
        int n8 = this.$se;
        int n9 = this.$ep;
        VideoDetailMediaSource videoDetailMediaSource = this.$videoDetailMediaSource;
        String string3 = this.$key;
        VideoDetailViewModel$getPlayInfo$2 videoDetailViewModel$getPlayInfo$2 = new VideoDetailViewModel$getPlayInfo$2(videoDetailViewModel, string2, n8, n9, videoDetailMediaSource, string3, continuation);
        videoDetailViewModel$getPlayInfo$2.L$0 = object;
        return videoDetailViewModel$getPlayInfo$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoDetailViewModel$getPlayInfo$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoDetailViewModel$getPlayInfo$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        int n8;
        Object object2;
        b0 b02;
        int n9;
        boolean bl;
        Object object3;
        String string3;
        Object object4;
        int n10;
        Object object5;
        VideoDetailViewModel$getPlayInfo$2 videoDetailViewModel$getPlayInfo$2;
        block15: {
            Throwable throwable2;
            block14: {
                videoDetailViewModel$getPlayInfo$2 = this;
                object5 = IntrinsicsKt.f();
                int n11 = this.label;
                n10 = 1;
                if (n11 != 0) {
                    if (n11 != n10) {
                        object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object5;
                    }
                    ResultKt.b(object);
                    object4 = object;
                    break block14;
                }
                ResultKt.b(object);
                object4 = (n0)this.L$0;
                object4 = this.this$0;
                string3 = this.$subjectId;
                int n12 = this.$se;
                int n13 = this.$ep;
                try {
                    object3 = Result.Companion;
                    object4 = VideoDetailViewModel.l((VideoDetailViewModel)object4);
                    this.label = n10;
                    bl = false;
                    n9 = 8;
                    b02 = null;
                    object2 = string3;
                    n8 = n12;
                    n12 = n13;
                    n13 = 0;
                    string2 = null;
                    object3 = this;
                    object4 = b$a.a((b)object4, string3, n8, n12, null, this, n9, null);
                    if (object4 != object5) break block14;
                    return object5;
                }
                catch (Throwable throwable2) {}
            }
            object4 = (BaseDto)object4;
            object5 = Result.constructor-impl(object4);
            break block15;
            object4 = Result.Companion;
            object5 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object4 = videoDetailViewModel$getPlayInfo$2.this$0;
        n10 = videoDetailViewModel$getPlayInfo$2.$se;
        n8 = videoDetailViewModel$getPlayInfo$2.$ep;
        Object object6 = videoDetailViewModel$getPlayInfo$2.$videoDetailMediaSource;
        string2 = videoDetailViewModel$getPlayInfo$2.$key;
        bl = Result.isSuccess-impl(object5);
        n9 = 0;
        if (bl) {
            object3 = object5;
            object3 = (BaseDto)object5;
            b02 = VideoDetailViewModel.i((VideoDetailViewModel)object4);
            VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList)((BaseDto)object3).getData();
            if (videoDetailStreamList != null) {
                videoDetailStreamList.setSe(n10);
                videoDetailStreamList.setEp(n8);
                object2 = ((VideoDetailMediaSource)object6).getDownloadBean();
                if (object2 != null && (string3 = ((DownloadBean)object2).getPath()) != null) {
                    String string4;
                    String string5;
                    Object object7;
                    Object object8;
                    block16: {
                        boolean bl2;
                        object6 = ((Iterable)videoDetailStreamList.getStreams()).iterator();
                        while (bl2 = object6.hasNext()) {
                            boolean bl3;
                            object7 = object8 = object6.next();
                            object7 = (VideoDetailStream)object8;
                            string5 = ((VideoDetailStream)object7).getFormat();
                            int n14 = Intrinsics.c(string5, string4 = "DEFAULT");
                            if (n14 == 0 || !(bl3 = Intrinsics.c(object7 = ((VideoDetailStream)object7).getResolutions(), string5 = String.valueOf(n14 = ((DownloadBean)object2).getResolution())))) continue;
                            break block16;
                        }
                        bl2 = false;
                        object8 = null;
                    }
                    object8 = (VideoDetailStream)object8;
                    if (object8 != null) {
                        ((VideoDetailStream)object8).setUrl(string3);
                        object7 = a.a;
                        int n15 = 4;
                        string5 = "CommonInfo";
                        string4 = "getVideoPlayInfo \u6709\u4e0b\u8f7d\u5730\u5740\uff0c\u76f4\u63a5\u7528\u4e0b\u8f7d\u5730\u5740";
                        a$a.f((a$a)object7, string5, string4, false, n15, null);
                    }
                }
                if ((object2 = (VideoDetailStreamList)((BaseDto)object3).getData()) != null) {
                    object4 = VideoDetailViewModel.j((VideoDetailViewModel)object4);
                    object4.put(string2, object2);
                }
            } else {
                videoDetailStreamList = null;
            }
            b02.q(videoDetailStreamList);
        }
        object4 = videoDetailViewModel$getPlayInfo$2.this$0;
        if ((object5 = Result.exceptionOrNull-impl(object5)) != null) {
            object5 = VideoDetailViewModel.i((VideoDetailViewModel)object4);
            ((b0)object5).q(null);
        }
        return Unit.a;
    }
}


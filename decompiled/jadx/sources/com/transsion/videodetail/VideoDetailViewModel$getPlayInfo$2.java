package com.transsion.videodetail;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.videodetail.b;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.videodetail.VideoDetailViewModel$getPlayInfo$2", f = "VideoDetailViewModel.kt", l = {277}, m = "invokeSuspend")
/* compiled from: source */
final class VideoDetailViewModel$getPlayInfo$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $ep;
    final /* synthetic */ String $key;
    final /* synthetic */ int $se;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ VideoDetailMediaSource $videoDetailMediaSource;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoDetailViewModel$getPlayInfo$2(VideoDetailViewModel videoDetailViewModel, String str, int i11, int i12, VideoDetailMediaSource videoDetailMediaSource, String str2, Continuation<? super VideoDetailViewModel$getPlayInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = videoDetailViewModel;
        this.$subjectId = str;
        this.$se = i11;
        this.$ep = i12;
        this.$videoDetailMediaSource = videoDetailMediaSource;
        this.$key = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoDetailViewModel$getPlayInfo$2 videoDetailViewModel$getPlayInfo$2 = new VideoDetailViewModel$getPlayInfo$2(this.this$0, this.$subjectId, this.$se, this.$ep, this.$videoDetailMediaSource, this.$key, continuation);
        videoDetailViewModel$getPlayInfo$2.L$0 = obj;
        return videoDetailViewModel$getPlayInfo$2;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String path;
        Object obj3;
        Object obj4;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            VideoDetailViewModel videoDetailViewModel = this.this$0;
            String str = this.$subjectId;
            int i12 = this.$se;
            int i13 = this.$ep;
            Result.Companion companion = Result.Companion;
            b l11 = videoDetailViewModel.A();
            this.label = 1;
            obj4 = b.a.a(l11, str, i12, i13, (String) null, this, 8, (Object) null);
            if (obj4 == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
                obj4 = obj;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl((BaseDto) obj4);
        VideoDetailViewModel videoDetailViewModel2 = this.this$0;
        int i14 = this.$se;
        int i15 = this.$ep;
        VideoDetailMediaSource videoDetailMediaSource = this.$videoDetailMediaSource;
        String str2 = this.$key;
        if (Result.m8isSuccessimpl(obj2)) {
            BaseDto baseDto = (BaseDto) obj2;
            b0 i16 = videoDetailViewModel2.f69749c;
            VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) baseDto.getData();
            if (videoDetailStreamList != null) {
                videoDetailStreamList.setSe(i14);
                videoDetailStreamList.setEp(i15);
                DownloadBean downloadBean = videoDetailMediaSource.getDownloadBean();
                if (!(downloadBean == null || (path = downloadBean.getPath()) == null)) {
                    Iterator it = videoDetailStreamList.getStreams().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        obj3 = it.next();
                        VideoDetailStream videoDetailStream = (VideoDetailStream) obj3;
                        if (Intrinsics.c(videoDetailStream.getFormat(), "DEFAULT") && Intrinsics.c(videoDetailStream.getResolutions(), String.valueOf(downloadBean.getResolution()))) {
                            break;
                        }
                    }
                    VideoDetailStream videoDetailStream2 = (VideoDetailStream) obj3;
                    if (videoDetailStream2 != null) {
                        videoDetailStream2.setUrl(path);
                        a.C0299a.f(a.f27369a, "CommonInfo", "getVideoPlayInfo 有下载地址，直接用下载地址", false, 4, (Object) null);
                    }
                }
                VideoDetailStreamList videoDetailStreamList2 = (VideoDetailStreamList) baseDto.getData();
                if (videoDetailStreamList2 != null) {
                    videoDetailViewModel2.f69753g.put(str2, videoDetailStreamList2);
                }
            } else {
                videoDetailStreamList = null;
            }
            i16.q(videoDetailStreamList);
        }
        VideoDetailViewModel videoDetailViewModel3 = this.this$0;
        if (Result.m4exceptionOrNullimpl(obj2) != null) {
            videoDetailViewModel3.f69749c.q((Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoDetailViewModel$getPlayInfo$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

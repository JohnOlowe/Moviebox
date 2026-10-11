package com.transsion.shorttv.viewmodel;

import com.google.gson.Gson;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.PreVideoAddress;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.Trailer;
import com.transsion.shorttv.bean.Video;
import java.util.List;
import js.b;
import js.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Ljs/e;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljs/e;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$getTrailerItem$2", f = "ShortTvViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$getTrailerItem$2 extends SuspendLambda implements Function2<n0, Continuation<? super e>, Object> {
    final /* synthetic */ Subject $subject;
    final /* synthetic */ String $subjectId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$getTrailerItem$2(Subject subject, String str, Continuation<? super ShortTvViewModel$getTrailerItem$2> continuation) {
        super(2, continuation);
        this.$subject = subject;
        this.$subjectId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvViewModel$getTrailerItem$2(this.$subject, this.$subjectId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Trailer trailer;
        ShortTVItem shortTVItem;
        Video video;
        Media video2;
        Media video3;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            Subject subject = this.$subject;
            if (subject != null) {
                trailer = subject.getTrailer();
            } else {
                trailer = null;
            }
            e eVar = new e(this.$subjectId, 0, (ShortTVItem) null, 0, 12, (DefaultConstructorMarker) null);
            Subject subject2 = this.$subject;
            eVar.g(0);
            Gson gson = new Gson();
            if (subject2 != null) {
                shortTVItem = subject2.getShortTVFirstEp();
            } else {
                shortTVItem = null;
            }
            ShortTVItem shortTVItem2 = (ShortTVItem) new Gson().fromJson(gson.toJson((Object) shortTVItem), ShortTVItem.class);
            if (shortTVItem2 != null) {
                shortTVItem2.setId("0");
            }
            if (shortTVItem2 != null) {
                shortTVItem2.setVideoId((String) null);
            }
            Intrinsics.e(trailer);
            PreVideoAddress videoAddress = trailer.getVideoAddress();
            if (videoAddress != null) {
                video = b.a(videoAddress);
            } else {
                video = null;
            }
            if (!(shortTVItem2 == null || (video3 = shortTVItem2.getVideo()) == null)) {
                video3.setVideoAddress(video);
            }
            if (!(shortTVItem2 == null || (video2 = shortTVItem2.getVideo()) == null)) {
                video2.setAddressList((List<Video>) null);
            }
            if (shortTVItem2 != null) {
                shortTVItem2.setEp(0);
            }
            eVar.h(shortTVItem2);
            return eVar;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super e> continuation) {
        return ((ShortTvViewModel$getTrailerItem$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

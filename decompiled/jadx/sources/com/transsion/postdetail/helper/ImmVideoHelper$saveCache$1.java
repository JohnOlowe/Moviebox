package com.transsion.postdetail.helper;

import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.helper.ImmVideoHelper$saveCache$1", f = "ImmVideoHelper.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class ImmVideoHelper$saveCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PostSubjectItem> $videoList;
    int label;
    final /* synthetic */ ImmVideoHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ImmVideoHelper$saveCache$1(List<PostSubjectItem> list, ImmVideoHelper immVideoHelper, Continuation<? super ImmVideoHelper$saveCache$1> continuation) {
        super(2, continuation);
        this.$videoList = list;
        this.this$0 = immVideoHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImmVideoHelper$saveCache$1(this.$videoList, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List<Video> list;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                List<PostSubjectItem> list2 = this.$videoList;
                List<PostSubjectItem> subList = list2.subList(list2.size() - 1, this.$videoList.size());
                ImmVideoHelper immVideoHelper = this.this$0;
                for (PostSubjectItem postSubjectItem : subList) {
                    if (postSubjectItem.isCache()) {
                        return Unit.f74408a;
                    }
                    postSubjectItem.setCache(true);
                    a.C0299a aVar = a.f27369a;
                    String title = postSubjectItem.getTitle();
                    a.C0299a.f(aVar, VideoFragment.PAGE_NAME, "save cache " + title, false, 4, (Object) null);
                    Media media = postSubjectItem.getMedia();
                    if (media != null) {
                        list = media.getVideo();
                    } else {
                        list = null;
                    }
                    immVideoHelper.q(list);
                }
                b.f1681a.b().putString("k_save_video", o.j(subList));
            } catch (Exception unused) {
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ImmVideoHelper$saveCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

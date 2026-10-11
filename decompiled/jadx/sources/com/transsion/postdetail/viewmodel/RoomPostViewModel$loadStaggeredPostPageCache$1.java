package com.transsion.postdetail.viewmodel;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.viewmodel.RoomPostViewModel$loadStaggeredPostPageCache$1", f = "RoomPostViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class RoomPostViewModel$loadStaggeredPostPageCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $tabId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomPostViewModel$loadStaggeredPostPageCache$1(String str, RoomPostViewModel roomPostViewModel, Continuation<? super RoomPostViewModel$loadStaggeredPostPageCache$1> continuation) {
        super(2, continuation);
        this.$tabId = str;
        this.this$0 = roomPostViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RoomPostViewModel$loadStaggeredPostPageCache$1 roomPostViewModel$loadStaggeredPostPageCache$1 = new RoomPostViewModel$loadStaggeredPostPageCache$1(this.$tabId, this.this$0, continuation);
        roomPostViewModel$loadStaggeredPostPageCache$1.L$0 = obj;
        return roomPostViewModel$loadStaggeredPostPageCache$1;
    }

    public final Object invokeSuspend(Object obj) {
        PostSubjectItem postSubjectItem;
        String content;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            String str = this.$tabId;
            RoomPostViewModel roomPostViewModel = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                MMKV b11 = b.f1681a.b();
                String str2 = null;
                String string = b11.getString("post_staggered_page_cache_" + str, (String) null);
                if (string != null) {
                    if (string.length() != 0) {
                        PostSubjectBean postSubjectBean = (PostSubjectBean) o.d(string, PostSubjectBean.class);
                        a.C0299a aVar = a.f27369a;
                        List<PostSubjectItem> items = postSubjectBean.getItems();
                        if (!(items == null || (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(items)) == null)) {
                            String title = postSubjectItem.getTitle();
                            if (title != null) {
                                if (title.length() != 0) {
                                    content = postSubjectItem.getTitle();
                                    str2 = content;
                                }
                            }
                            content = postSubjectItem.getContent();
                            str2 = content;
                        }
                        a.C0299a.f(aVar, "RoomPostVM", "loadPostSubPageCache, hase cache,show cache, tabId:" + str + ", content:" + str2, false, 4, (Object) null);
                        roomPostViewModel.f59130n.n(postSubjectBean);
                        Result.m1constructorimpl(Unit.f74408a);
                        return Unit.f74408a;
                    }
                }
                if (!m.f34545a.e()) {
                    roomPostViewModel.f59130n.n((Object) null);
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RoomPostViewModel$loadStaggeredPostPageCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.postdetail.viewmodel;

import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.Collection;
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

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.viewmodel.RoomPostViewModel$loadPostExploreActiveSaveCache$1", f = "RoomPostViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class RoomPostViewModel$loadPostExploreActiveSaveCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomPostViewModel$loadPostExploreActiveSaveCache$1(RoomPostViewModel roomPostViewModel, Continuation<? super RoomPostViewModel$loadPostExploreActiveSaveCache$1> continuation) {
        super(2, continuation);
        this.this$0 = roomPostViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RoomPostViewModel$loadPostExploreActiveSaveCache$1 roomPostViewModel$loadPostExploreActiveSaveCache$1 = new RoomPostViewModel$loadPostExploreActiveSaveCache$1(this.this$0, continuation);
        roomPostViewModel$loadPostExploreActiveSaveCache$1.L$0 = obj;
        return roomPostViewModel$loadPostExploreActiveSaveCache$1;
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        PostSubjectItem postSubjectItem;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            RoomPostViewModel roomPostViewModel = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                String string = b.f1681a.b().getString("room_cache_data", "");
                if (string != null) {
                    if (string.length() != 0) {
                        PostSubjectBean postSubjectBean = (PostSubjectBean) o.d(string, PostSubjectBean.class);
                        a.C0299a aVar = a.f27369a;
                        List<PostSubjectItem> items = postSubjectBean.getItems();
                        if (items == null || (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(items)) == null) {
                            str = null;
                        } else {
                            String title = postSubjectItem.getTitle();
                            if (title != null) {
                                if (title.length() != 0) {
                                    str = postSubjectItem.getTitle();
                                }
                            }
                            str = postSubjectItem.getContent();
                        }
                        a.C0299a.f(aVar, "RoomPostVM", "loadPostExploreActiveSaveCache,手动缓存  hase cache,show cachefirstContent:" + str, false, 4, (Object) null);
                        Collection items2 = postSubjectBean.getItems();
                        if (items2 != null) {
                            if (!items2.isEmpty()) {
                                roomPostViewModel.f59121e.n(postSubjectBean);
                            }
                        }
                        Result.m1constructorimpl(Unit.f74408a);
                        return Unit.f74408a;
                    }
                }
                a.C0299a.f(a.f27369a, "RoomPostVM", "loadPostExploreActiveSaveCache, 无手动缓存", false, 4, (Object) null);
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
        return ((RoomPostViewModel$loadPostExploreActiveSaveCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

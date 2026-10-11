package com.transsion.postdetail.viewmodel;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.viewmodel.RoomPostViewModel$loadPostExploreCombinedCache$1", f = "RoomPostViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class RoomPostViewModel$loadPostExploreCombinedCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomPostViewModel$loadPostExploreCombinedCache$1(RoomPostViewModel roomPostViewModel, Continuation<? super RoomPostViewModel$loadPostExploreCombinedCache$1> continuation) {
        super(2, continuation);
        this.this$0 = roomPostViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RoomPostViewModel$loadPostExploreCombinedCache$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Integer num;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            List s11 = this.this$0.b0();
            List u11 = this.this$0.d0("post_explore_net_cache_exp", "loadExpNetCacheItems");
            List t11 = this.this$0.c0();
            PostSubjectBean v11 = this.this$0.k0(s11, u11, t11);
            if (v11 != null) {
                a.C0299a aVar = a.f27369a;
                int size = s11.size();
                int size2 = u11.size();
                int size3 = t11.size();
                List<PostSubjectItem> items = v11.getItems();
                if (items != null) {
                    num = Boxing.d(items.size());
                } else {
                    num = null;
                }
                a.C0299a.f(aVar, "RoomPostVM", "loadPostExploreCombinedCache [实验组], 已曝光:" + size + ", 网络:" + size2 + ", 手动:" + size3 + ", 合并:" + num, false, 4, (Object) null);
                this.this$0.f59121e.n(v11);
            } else {
                a.C0299a.f(a.f27369a, "RoomPostVM", "loadPostExploreCombinedCache [实验组], 无缓存数据", false, 4, (Object) null);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RoomPostViewModel$loadPostExploreCombinedCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

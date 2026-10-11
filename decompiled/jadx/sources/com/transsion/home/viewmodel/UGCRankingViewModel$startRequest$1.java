package com.transsion.home.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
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
import ol.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.UGCRankingViewModel$startRequest$1", f = "UGCRankingViewModel.kt", l = {52}, m = "invokeSuspend")
/* compiled from: source */
final class UGCRankingViewModel$startRequest$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLoadMore;
    int label;
    final /* synthetic */ UGCRankingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCRankingViewModel$startRequest$1(boolean z10, UGCRankingViewModel uGCRankingViewModel, Continuation<? super UGCRankingViewModel$startRequest$1> continuation) {
        super(2, continuation);
        this.$isLoadMore = z10;
        this.this$0 = uGCRankingViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCRankingViewModel$startRequest$1(this.$isLoadMore, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Integer num;
        Boolean bool;
        String str;
        Pager pager;
        String str2;
        Pager pager2;
        Pager pager3;
        Pager pager4;
        List<UGCContent> items;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a.C0299a.f(a.f27369a, "UGCRankingViewModel", "startRequest: isLoadMore=" + this.$isLoadMore + ", page=" + this.this$0.f54944c + ", category=" + this.this$0.f54946e + ", tabId=" + this.this$0.f54947f, false, 4, (Object) null);
            d e11 = this.this$0.f54945d;
            String c11 = this.this$0.f54946e;
            String f12 = this.this$0.f54947f;
            String d11 = this.this$0.f54944c;
            this.label = 1;
            obj = d.a.b(e11, (String) null, f12, c11, d11, 0, this, 17, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e12) {
                e12.printStackTrace();
                a.f27369a.i("UGCRankingViewModel", "startRequest: exception " + e12.getMessage(), true);
                if (this.$isLoadMore) {
                    this.this$0.j().n((Object) null);
                } else {
                    this.this$0.k().n((Object) null);
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        a.C0299a aVar = a.f27369a;
        UGCRankAllData uGCRankAllData = (UGCRankAllData) baseDto.getData();
        if (uGCRankAllData == null || (items = uGCRankAllData.getItems()) == null) {
            num = null;
        } else {
            num = Boxing.d(items.size());
        }
        UGCRankAllData uGCRankAllData2 = (UGCRankAllData) baseDto.getData();
        if (uGCRankAllData2 == null || (pager4 = uGCRankAllData2.getPager()) == null) {
            bool = null;
        } else {
            bool = pager4.getHasMore();
        }
        a.C0299a.f(aVar, "UGCRankingViewModel", "startRequest: received data, items size=" + num + ", hasMore=" + bool, false, 4, (Object) null);
        this.this$0.o((UGCRankAllData) baseDto.getData());
        this.this$0.i((UGCRankAllData) baseDto.getData());
        if (this.$isLoadMore) {
            this.this$0.j().n(baseDto.getData());
            UGCRankingViewModel uGCRankingViewModel = this.this$0;
            UGCRankAllData uGCRankAllData3 = (UGCRankAllData) baseDto.getData();
            if (uGCRankAllData3 == null || (pager3 = uGCRankAllData3.getPager()) == null || (str2 = pager3.getNextPage()) == null) {
                UGCRankAllData uGCRankAllData4 = (UGCRankAllData) baseDto.getData();
                if (uGCRankAllData4 == null || (pager2 = uGCRankAllData4.getPager()) == null) {
                    str2 = null;
                } else {
                    str2 = pager2.getPage();
                }
                if (str2 == null) {
                    str2 = this.this$0.f54944c;
                }
            }
            uGCRankingViewModel.f54944c = str2;
            a.C0299a.f(aVar, "UGCRankingViewModel", "startRequest: loadMore completed, nextPage=" + this.this$0.f54944c, false, 4, (Object) null);
        } else {
            this.this$0.k().n(baseDto.getData());
            UGCRankingViewModel uGCRankingViewModel2 = this.this$0;
            UGCRankAllData uGCRankAllData5 = (UGCRankAllData) baseDto.getData();
            if (uGCRankAllData5 == null || (pager = uGCRankAllData5.getPager()) == null || (str = pager.getNextPage()) == null) {
                str = "1";
            }
            uGCRankingViewModel2.f54944c = str;
            a.C0299a.f(aVar, "UGCRankingViewModel", "startRequest: initial load completed, nextPage=" + this.this$0.f54944c, false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCRankingViewModel$startRequest$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

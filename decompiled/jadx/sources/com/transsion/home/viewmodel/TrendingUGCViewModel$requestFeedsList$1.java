package com.transsion.home.viewmodel;

import bh.b;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import okhttp3.RequestBody;
import ol.e;
import vg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.TrendingUGCViewModel$requestFeedsList$1", f = "TrendingUGCViewModel.kt", l = {274}, m = "invokeSuspend")
/* compiled from: source */
final class TrendingUGCViewModel$requestFeedsList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TrendingRequestEntity $requestEntity;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TrendingUGCViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrendingUGCViewModel$requestFeedsList$1(TrendingRequestEntity trendingRequestEntity, TrendingUGCViewModel trendingUGCViewModel, Continuation<? super TrendingUGCViewModel$requestFeedsList$1> continuation) {
        super(2, continuation);
        this.$requestEntity = trendingRequestEntity;
        this.this$0 = trendingUGCViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrendingUGCViewModel$requestFeedsList$1 trendingUGCViewModel$requestFeedsList$1 = new TrendingUGCViewModel$requestFeedsList$1(this.$requestEntity, this.this$0, continuation);
        trendingUGCViewModel$requestFeedsList$1.L$0 = obj;
        return trendingUGCViewModel$requestFeedsList$1;
    }

    public final Object invokeSuspend(Object obj) {
        n0 n0Var;
        TrendingUGCViewModel trendingUGCViewModel;
        Integer num;
        Pager pager;
        String str;
        int i11;
        Integer perPage;
        List<TrendingRespItem> items;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            n0Var = (n0) this.L$0;
            b.a aVar = b.f21719a;
            String j11 = o.j(this.$requestEntity);
            Intrinsics.g(j11, "toJson(...)");
            RequestBody a11 = aVar.a(j11);
            if (a11 != null) {
                TrendingUGCViewModel trendingUGCViewModel2 = this.this$0;
                e l11 = trendingUGCViewModel2.C();
                String a12 = a.f27554a.a();
                this.L$0 = n0Var;
                this.L$1 = trendingUGCViewModel2;
                this.label = 1;
                obj = l11.i(a12, a11, this);
                if (obj == f11) {
                    return f11;
                }
                trendingUGCViewModel = trendingUGCViewModel2;
            }
            this.this$0.f54916d = false;
            return Unit.f74408a;
        } else if (i12 == 1) {
            trendingUGCViewModel = (TrendingUGCViewModel) this.L$1;
            n0Var = (n0) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                a.C0299a.f(lg.a.f27369a, "TrendingUGCFragment", String.valueOf(e11.getMessage()), false, 4, (Object) null);
                e11.printStackTrace();
                this.this$0.E().n((Object) null);
            } catch (Throwable th2) {
                this.this$0.f54916d = false;
                throw th2;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        TrendingRespData trendingRespData = (TrendingRespData) baseDto.getData();
        if (Intrinsics.c(baseDto.getCode(), "0")) {
            a.C0299a aVar2 = lg.a.f27369a;
            if (trendingRespData == null || (items = trendingRespData.getItems()) == null) {
                num = null;
            } else {
                num = Boxing.d(items.size());
            }
            a.C0299a.f(aVar2, "TrendingUGCFragment", "success " + num + " " + n0Var + "@PostListViewModel", false, 4, (Object) null);
            if (trendingRespData != null) {
                pager = trendingRespData.getPager();
            } else {
                pager = null;
            }
            if (pager != null) {
                Pager pager2 = trendingRespData.getPager();
                if (pager2 == null || (str = pager2.getNextPage()) == null) {
                    str = "1";
                }
                trendingUGCViewModel.f54914b = str;
                Pager pager3 = trendingRespData.getPager();
                if (pager3 == null || (perPage = pager3.getPerPage()) == null) {
                    i11 = 14;
                } else {
                    i11 = perPage.intValue();
                }
                trendingUGCViewModel.f54915c = i11;
            }
        } else {
            a.C0299a.f(lg.a.f27369a, "TrendingUGCFragment", "code " + baseDto.getCode() + " message " + baseDto.getMsg(), false, 4, (Object) null);
        }
        if (trendingRespData != null) {
            List<TrendingRespItem> items2 = trendingRespData.getItems();
            if (items2 == null) {
                items2 = CollectionsKt.l();
            }
            trendingRespData.setTransferData(trendingUGCViewModel.t(items2));
        }
        trendingUGCViewModel.E().n(trendingRespData);
        this.this$0.f54916d = false;
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TrendingUGCViewModel$requestFeedsList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

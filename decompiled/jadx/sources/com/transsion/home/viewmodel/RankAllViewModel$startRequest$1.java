package com.transsion.home.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.RankAllData;
import com.transsion.moviedetailapi.bean.Pager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a;
import ol.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.RankAllViewModel$startRequest$1", f = "RankAllViewModel.kt", l = {48}, m = "invokeSuspend")
/* compiled from: source */
final class RankAllViewModel$startRequest$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLoadMore;
    int label;
    final /* synthetic */ RankAllViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RankAllViewModel$startRequest$1(boolean z10, RankAllViewModel rankAllViewModel, Continuation<? super RankAllViewModel$startRequest$1> continuation) {
        super(2, continuation);
        this.$isLoadMore = z10;
        this.this$0 = rankAllViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RankAllViewModel$startRequest$1(this.$isLoadMore, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        int i11;
        Pager pager;
        String page;
        Integer v11;
        int c11;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            if (this.$isLoadMore) {
                c11 = this.this$0.f54898c + 1;
            } else {
                c11 = this.this$0.f54898c;
            }
            int i13 = c11;
            d e11 = this.this$0.f54899d;
            String b11 = this.this$0.f54900e;
            int f12 = this.this$0.f54901f;
            String d11 = this.this$0.f54902g;
            this.label = 1;
            obj = d.a.a(e11, (String) null, f12, b11, i13, 0, d11, this, 17, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i12 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e12) {
                e12.printStackTrace();
                a.C0299a aVar = a.f27369a;
                String simpleName = RankAllViewModel.class.getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                String message = e12.getMessage();
                aVar.i(simpleName, "exceptionHandler " + message, true);
                if (this.$isLoadMore) {
                    this.this$0.i().n((Object) null);
                } else {
                    this.this$0.j().n((Object) null);
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        this.this$0.m((RankAllData) baseDto.getData());
        if (this.$isLoadMore) {
            this.this$0.i().n((RankAllData) baseDto.getData());
            RankAllViewModel rankAllViewModel = this.this$0;
            RankAllData rankAllData = (RankAllData) baseDto.getData();
            if (rankAllData == null || (pager = rankAllData.getPager()) == null || (page = pager.getPage()) == null || (v11 = StringsKt.v(page)) == null) {
                i11 = this.this$0.f54898c + 1;
            } else {
                i11 = v11.intValue();
            }
            rankAllViewModel.f54898c = i11;
        } else {
            this.this$0.j().n(baseDto.getData());
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RankAllViewModel$startRequest$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

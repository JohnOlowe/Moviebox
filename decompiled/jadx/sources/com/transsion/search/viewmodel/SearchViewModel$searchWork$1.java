package com.transsion.search.viewmodel;

import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.search.net.RequestSearchEntity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import nh.m;
import yq.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.search.viewmodel.SearchViewModel$searchWork$1", f = "SearchViewModel.kt", l = {73}, m = "invokeSuspend")
/* compiled from: source */
final class SearchViewModel$searchWork$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RequestSearchEntity $request;
    int label;
    final /* synthetic */ SearchViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SearchViewModel$searchWork$1(SearchViewModel searchViewModel, RequestSearchEntity requestSearchEntity, Continuation<? super SearchViewModel$searchWork$1> continuation) {
        super(2, continuation);
        this.this$0 = searchViewModel;
        this.$request = requestSearchEntity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchViewModel$searchWork$1(this.this$0, this.$request, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            SearchViewModel searchViewModel = this.this$0;
            RequestSearchEntity requestSearchEntity = this.$request;
            Result.Companion companion = Result.Companion;
            j i12 = searchViewModel.n();
            this.label = 1;
            obj = i12.i(requestSearchEntity, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl((BaseDto) obj);
        SearchViewModel searchViewModel2 = this.this$0;
        if (Result.m8isSuccessimpl(obj2)) {
            searchViewModel2.f61034c.n(((BaseDto) obj2).getData());
        }
        Throwable r82 = Result.m4exceptionOrNullimpl(obj2);
        if (r82 != null) {
            a.C0299a.z(a.f27369a, "liup", String.valueOf(r82.getMessage()), false, 4, (Object) null);
            if (m.f34545a.e()) {
                h.f33286a.l(Utils.a().getString(R$string.no_error_content));
            } else {
                h.f33286a.l(Utils.a().getString(R$string.no_network_toast));
            }
            searchViewModel2.f61034c.n((Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SearchViewModel$searchWork$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

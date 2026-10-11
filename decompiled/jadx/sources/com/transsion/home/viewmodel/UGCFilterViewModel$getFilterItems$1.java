package com.transsion.home.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.bean.ugc.UGCFilterResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import ol.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.UGCFilterViewModel$getFilterItems$1", f = "UGCFilterViewModel.kt", l = {55}, m = "invokeSuspend")
/* compiled from: source */
final class UGCFilterViewModel$getFilterItems$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $category;
    int label;
    final /* synthetic */ UGCFilterViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCFilterViewModel$getFilterItems$1(String str, UGCFilterViewModel uGCFilterViewModel, Continuation<? super UGCFilterViewModel$getFilterItems$1> continuation) {
        super(2, continuation);
        this.$category = str;
        this.this$0 = uGCFilterViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCFilterViewModel$getFilterItems$1(this.$category, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        int i11;
        List<UGCFilterItem> items;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            a.f27369a.c("UGCFilterViewModel", "getFilterItems: category=" + this.$category, false);
            c f12 = this.this$0.f54939e;
            String a11 = vg.a.f27554a.a();
            String str = this.$category;
            this.label = 1;
            obj = f12.c(a11, str, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i12 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
                this.this$0.k().n((Object) null);
                a.f27369a.i("UGCFilterViewModel", "getFilterItems error: " + e11.getMessage() + ", category=" + this.$category, true);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        this.this$0.k().n(baseDto);
        a.C0299a aVar = a.f27369a;
        UGCFilterResponse uGCFilterResponse = (UGCFilterResponse) baseDto.getData();
        if (uGCFilterResponse == null || (items = uGCFilterResponse.getItems()) == null) {
            i11 = 0;
        } else {
            i11 = items.size();
        }
        aVar.c("UGCFilterViewModel", "getFilterItems success: items size=" + i11, false);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCFilterViewModel$getFilterItems$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.shorttv._channel.ui.viewmodel;

import bh.b;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import nr.a;
import okhttp3.RequestBody;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv._channel.ui.viewmodel.ShortTvCategoryViewModel$getCategoryList$1", f = "ShortTvCategoryViewModel.kt", l = {36}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvCategoryViewModel$getCategoryList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $type;
    Object L$0;
    int label;
    final /* synthetic */ ShortTvCategoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvCategoryViewModel$getCategoryList$1(String str, ShortTvCategoryViewModel shortTvCategoryViewModel, Continuation<? super ShortTvCategoryViewModel$getCategoryList$1> continuation) {
        super(2, continuation);
        this.$type = str;
        this.this$0 = shortTvCategoryViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvCategoryViewModel$getCategoryList$1(this.$type, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        ShortTvCategoryViewModel shortTvCategoryViewModel;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(NativeComponentConstants.KEY_COMPONENT_TYPE, this.$type);
            jsonObject.addProperty("page", (Number) Boxing.d(this.this$0.k()));
            jsonObject.addProperty("perPage", (Number) Boxing.d(this.this$0.f64841c));
            b.a aVar = b.f21719a;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            RequestBody a11 = aVar.a(jsonElement);
            if (a11 != null) {
                ShortTvCategoryViewModel shortTvCategoryViewModel2 = this.this$0;
                a f12 = shortTvCategoryViewModel2.l();
                String a12 = vg.a.f27554a.a();
                this.L$0 = shortTvCategoryViewModel2;
                this.label = 1;
                obj = f12.c(a12, a11, this);
                if (obj == f11) {
                    return f11;
                }
                shortTvCategoryViewModel = shortTvCategoryViewModel2;
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            shortTvCategoryViewModel = (ShortTvCategoryViewModel) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                this.this$0.j().n(new BaseDto());
                e11.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        shortTvCategoryViewModel.m((ShortTvCategoryBean) baseDto.getData());
        shortTvCategoryViewModel.j().n(baseDto);
        int k11 = shortTvCategoryViewModel.k();
        shortTvCategoryViewModel.o(k11 + 1);
        Boxing.d(k11);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvCategoryViewModel$getCategoryList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

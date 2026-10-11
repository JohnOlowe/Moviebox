package com.transsion.shorttv.order;

import com.cloud.tmc.kernel.constants.TmcConstants;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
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
import retrofit2.HttpException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.order.PayLoadingVM$createPayOrderId$1", f = "PayLoadingVM.kt", l = {51}, m = "invokeSuspend")
/* compiled from: source */
final class PayLoadingVM$createPayOrderId$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ CreatePaynicornOrderReqBean $orderReq;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PayLoadingVM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PayLoadingVM$createPayOrderId$1(CreatePaynicornOrderReqBean createPaynicornOrderReqBean, PayLoadingVM payLoadingVM, Continuation<? super PayLoadingVM$createPayOrderId$1> continuation) {
        super(2, continuation);
        this.$orderReq = createPaynicornOrderReqBean;
        this.this$0 = payLoadingVM;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PayLoadingVM$createPayOrderId$1 payLoadingVM$createPayOrderId$1 = new PayLoadingVM$createPayOrderId$1(this.$orderReq, this.this$0, continuation);
        payLoadingVM$createPayOrderId$1.L$0 = obj;
        return payLoadingVM$createPayOrderId$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        HttpErrorBodyBean httpErrorBodyBean;
        PayLoadingVM payLoadingVM;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            CreatePaynicornOrderReqBean createPaynicornOrderReqBean = this.$orderReq;
            PayLoadingVM payLoadingVM2 = this.this$0;
            Result.Companion companion = Result.Companion;
            g gVar = g.f65257a;
            this.L$0 = payLoadingVM2;
            this.label = 1;
            obj = gVar.b(createPaynicornOrderReqBean, this);
            if (obj == f11) {
                return f11;
            }
            payLoadingVM = payLoadingVM2;
        } else if (i11 == 1) {
            payLoadingVM = (PayLoadingVM) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        payLoadingVM.f65246d.n(((BaseDto) obj).getData());
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        PayLoadingVM payLoadingVM3 = this.this$0;
        Throwable r52 = Result.m4exceptionOrNullimpl(obj2);
        if (r52 != null) {
            if (r52 instanceof HttpException) {
                httpErrorBodyBean = HttpErrorBodyBean.Companion.a((HttpException) r52);
            } else {
                String message = r52.getMessage();
                if (message == null) {
                    message = "";
                }
                httpErrorBodyBean = new HttpErrorBodyBean(message, TmcConstants.COLD_OPEN_TYPE, "");
            }
            payLoadingVM3.f65248f.n(httpErrorBodyBean);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PayLoadingVM$createPayOrderId$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

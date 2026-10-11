package com.transsion.payment.lib.dialog;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$requestPay$1", f = "PaynicornDuringThePaymentDialog.kt", l = {126}, m = "invokeSuspend")
/* compiled from: source */
final class PaynicornDuringThePaymentDialog$requestPay$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PaynicornDuringThePaymentDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PaynicornDuringThePaymentDialog$requestPay$1(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, Continuation<? super PaynicornDuringThePaymentDialog$requestPay$1> continuation) {
        super(2, continuation);
        this.this$0 = paynicornDuringThePaymentDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaynicornDuringThePaymentDialog$requestPay$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        PrePayInfo prePayInfo;
        String str3;
        Double d11;
        String str4;
        Map<String, String> h11;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        String str5 = null;
        if (i11 == 0) {
            ResultKt.b(obj);
            PaymentService x02 = this.this$0.F0();
            CreateOrderReq v02 = this.this$0.f56670d;
            if (v02 != null) {
                str3 = v02.getProductId();
            } else {
                str3 = null;
            }
            CreateOrderReq v03 = this.this$0.f56670d;
            if (v03 != null) {
                d11 = v03.getPayAmount();
            } else {
                d11 = null;
            }
            CreateOrderReq v04 = this.this$0.f56670d;
            if (v04 != null) {
                str4 = v04.getCpFrontPage();
            } else {
                str4 = null;
            }
            CreateOrderReq v05 = this.this$0.f56670d;
            if (v05 == null || (h11 = v05.getExtStrJson()) == null) {
                h11 = MapsKt.h();
            }
            Map<String, String> map = h11;
            this.label = 1;
            obj = x02.i(str3, d11, str4, map, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (!Intrinsics.c(str, "0") || baseDto.getData() == null) {
            PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog = this.this$0;
            if (baseDto != null) {
                str5 = baseDto.getCode();
            }
            paynicornDuringThePaymentDialog.J0(1001, "requestPay() --> 请求接口创建订单....失败 --> code = " + str5);
        } else {
            Function1 c11 = this.this$0.G0().c();
            if (c11 != null) {
                CreateOrderRes createOrderRes = (CreateOrderRes) baseDto.getData();
                if (createOrderRes == null || (prePayInfo = createOrderRes.getPrePayInfo()) == null || (str2 = prePayInfo.getOrderId()) == null) {
                    str2 = "";
                }
                c11.invoke(str2);
            }
            this.this$0.M0((CreateOrderRes) baseDto.getData());
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PaynicornDuringThePaymentDialog$requestPay$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

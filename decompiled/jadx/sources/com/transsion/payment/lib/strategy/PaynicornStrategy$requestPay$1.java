package com.transsion.payment.lib.strategy;

import androidx.appcompat.app.AppCompatActivity;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.payment.lib.strategy.PaynicornStrategy$requestPay$1", f = "PaynicornStrategy.kt", l = {96}, m = "invokeSuspend")
/* compiled from: source */
final class PaynicornStrategy$requestPay$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Function1<String, Unit> $createOrderCallback;
    final /* synthetic */ CreateOrderReq $orderRequest;
    final /* synthetic */ b $payCallback;
    int label;
    final /* synthetic */ PaynicornStrategy this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PaynicornStrategy$requestPay$1(PaynicornStrategy paynicornStrategy, CreateOrderReq createOrderReq, AppCompatActivity appCompatActivity, b bVar, Function1<? super String, Unit> function1, Continuation<? super PaynicornStrategy$requestPay$1> continuation) {
        super(2, continuation);
        this.this$0 = paynicornStrategy;
        this.$orderRequest = createOrderReq;
        this.$activity = appCompatActivity;
        this.$payCallback = bVar;
        this.$createOrderCallback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaynicornStrategy$requestPay$1(this.this$0, this.$orderRequest, this.$activity, this.$payCallback, this.$createOrderCallback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Integer num;
        String code;
        String str2;
        PrePayInfo prePayInfo;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PaymentService d11 = this.this$0.i();
            String productId = this.$orderRequest.getProductId();
            Double payAmount = this.$orderRequest.getPayAmount();
            String cpFrontPage = this.$orderRequest.getCpFrontPage();
            Map<String, String> extStrJson = this.$orderRequest.getExtStrJson();
            this.label = 1;
            obj = d11.i(productId, payAmount, cpFrontPage, extStrJson, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        String str3 = null;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (!Intrinsics.c(str, "0") || baseDto.getData() == null) {
            b bVar = this.$payCallback;
            if (baseDto == null || (code = baseDto.getCode()) == null) {
                num = null;
            } else {
                num = Boxing.d(Integer.parseInt(code));
            }
            if (baseDto != null) {
                str3 = baseDto.getMsg();
            }
            b.a.a(bVar, num, String.valueOf(str3), false, (String) null, 8, (Object) null);
        } else {
            PaynicornStrategy paynicornStrategy = this.this$0;
            AppCompatActivity appCompatActivity = this.$activity;
            Object data = baseDto.getData();
            Intrinsics.e(data);
            paynicornStrategy.k(appCompatActivity, (CreateOrderRes) data, this.$payCallback);
            Function1<String, Unit> function1 = this.$createOrderCallback;
            if (function1 != null) {
                CreateOrderRes createOrderRes = (CreateOrderRes) baseDto.getData();
                if (createOrderRes == null || (prePayInfo = createOrderRes.getPrePayInfo()) == null || (str2 = prePayInfo.getOrderId()) == null) {
                    str2 = "";
                }
                function1.invoke(str2);
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PaynicornStrategy$requestPay$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

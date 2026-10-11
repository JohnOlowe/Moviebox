/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import androidx.appcompat.app.AppCompatActivity;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.b$a;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import com.transsion.payment.lib.strategy.PaynicornStrategy;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class PaynicornStrategy$requestPay$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Function1 $createOrderCallback;
    final /* synthetic */ CreateOrderReq $orderRequest;
    final /* synthetic */ b $payCallback;
    int label;
    final /* synthetic */ PaynicornStrategy this$0;

    PaynicornStrategy$requestPay$1(PaynicornStrategy paynicornStrategy, CreateOrderReq createOrderReq, AppCompatActivity appCompatActivity, b b9, Function1 function1, Continuation continuation) {
        this.this$0 = paynicornStrategy;
        this.$orderRequest = createOrderReq;
        this.$activity = appCompatActivity;
        this.$payCallback = b9;
        this.$createOrderCallback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PaynicornStrategy paynicornStrategy = this.this$0;
        CreateOrderReq createOrderReq = this.$orderRequest;
        AppCompatActivity appCompatActivity = this.$activity;
        b b9 = this.$payCallback;
        Function1 function1 = this.$createOrderCallback;
        object = new PaynicornStrategy$requestPay$1(paynicornStrategy, createOrderReq, appCompatActivity, b9, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PaynicornStrategy$requestPay$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PaynicornStrategy$requestPay$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Map map2;
        Double d9;
        String string2;
        Object object3;
        Object object4 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object3 = PaynicornStrategy.d(this.this$0);
            string2 = this.$orderRequest.getProductId();
            d9 = this.$orderRequest.getPayAmount();
            String string3 = this.$orderRequest.getCpFrontPage();
            map2 = this.$orderRequest.getExtStrJson();
            this.label = n9;
            object = ((PaymentService)object3).i(string2, d9, string3, map2, this);
            if (object == object4) {
                return object4;
            }
        }
        object = (BaseDto)object;
        object4 = null;
        if (object != null) {
            object2 = ((BaseDto)object).getCode();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object5 = "0";
        n8 = Intrinsics.c(object2, object5) ? 1 : 0;
        if (n8 != 0 && (object2 = ((BaseDto)object).getData()) != null) {
            object4 = this.this$0;
            object2 = this.$activity;
            object5 = ((BaseDto)object).getData();
            Intrinsics.e(object5);
            object5 = (CreateOrderRes)object5;
            object3 = this.$payCallback;
            PaynicornStrategy.f((PaynicornStrategy)object4, (AppCompatActivity)object2, (CreateOrderRes)object5, (b)object3);
            object4 = this.$createOrderCallback;
            if (object4 == null) return Unit.a;
            if ((object = (CreateOrderRes)((BaseDto)object).getData()) == null || (object = ((CreateOrderRes)object).getPrePayInfo()) == null || (object = ((PrePayInfo)object).getOrderId()) == null) {
                object = "";
            }
            object4.invoke(object);
            return Unit.a;
        }
        object2 = this.$payCallback;
        if (object != null && (object5 = ((BaseDto)object).getCode()) != null) {
            n9 = Integer.parseInt((String)object5);
            object5 = Boxing.d(n9);
        } else {
            n9 = 0;
            object5 = null;
        }
        if (object != null) {
            object4 = ((BaseDto)object).getMsg();
        }
        object3 = String.valueOf(object4);
        int n10 = 8;
        map2 = null;
        string2 = null;
        d9 = null;
        b$a.a((b)object2, (Integer)object5, (String)object3, false, null, n10, null);
        return Unit.a;
    }
}


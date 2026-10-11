/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import android.app.Activity;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.b$a;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import com.transsion.payment.lib.strategy.GoogleStrategy;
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

final class GoogleStrategy$requestPay$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Function1 $createOrderCallback;
    final /* synthetic */ CreateOrderReq $createOrderReq;
    final /* synthetic */ b $payCallback;
    final /* synthetic */ boolean $subscriptOrder;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    GoogleStrategy$requestPay$1$2(GoogleStrategy googleStrategy, CreateOrderReq createOrderReq, AppCompatActivity appCompatActivity, boolean bl, b b9, Function1 function1, Continuation continuation) {
        this.this$0 = googleStrategy;
        this.$createOrderReq = createOrderReq;
        this.$activity = appCompatActivity;
        this.$subscriptOrder = bl;
        this.$payCallback = b9;
        this.$createOrderCallback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        GoogleStrategy googleStrategy = this.this$0;
        CreateOrderReq createOrderReq = this.$createOrderReq;
        AppCompatActivity appCompatActivity = this.$activity;
        boolean bl = this.$subscriptOrder;
        b b9 = this.$payCallback;
        Function1 function1 = this.$createOrderCallback;
        object = new GoogleStrategy$requestPay$1$2(googleStrategy, createOrderReq, appCompatActivity, bl, b9, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GoogleStrategy$requestPay$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GoogleStrategy$requestPay$1$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5 = IntrinsicsKt.f();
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
            object = GoogleStrategy.m(this.this$0);
            object4 = this.$createOrderReq.getProductId();
            object3 = this.$createOrderReq.getCpFrontPage();
            object2 = this.$createOrderReq.getExtStrJson();
            this.label = n9;
            object = ((PaymentService)object).h((String)object4, (String)object3, (Map)object2, this);
            if (object == object5) {
                return object5;
            }
        }
        object = (BaseDto)object;
        object5 = null;
        if (object != null) {
            object4 = ((BaseDto)object).getCode();
        } else {
            n8 = 0;
            object4 = null;
        }
        Object object6 = "0";
        n8 = Intrinsics.c(object4, object6) ? 1 : 0;
        if (n8 != 0) {
            object4 = (CreateOrderRes)((BaseDto)object).getData();
            if (object4 != null) {
                object4 = ((CreateOrderRes)object4).getTradingOrderId();
            } else {
                n8 = 0;
                object4 = null;
            }
            n8 = TextUtils.isEmpty((CharSequence)object4) ? 1 : 0;
            if (n8 == 0) {
                object5 = (CreateOrderRes)((BaseDto)object).getData();
                object4 = "";
                Object object7 = object5 != null && (object5 = ((CreateOrderRes)object5).getTradingOrderId()) != null ? object5 : object4;
                object6 = this.this$0;
                object3 = this.$activity;
                object2 = this.$createOrderReq.getProductId();
                boolean bl = this.$subscriptOrder;
                b b9 = this.$payCallback;
                GoogleStrategy.q((GoogleStrategy)object6, (Activity)object3, (String)object2, (String)object7, bl, b9);
                object5 = this.$createOrderCallback;
                if (object5 == null) return Unit.a;
                if ((object = (CreateOrderRes)((BaseDto)object).getData()) != null && (object = ((CreateOrderRes)object).getPrePayInfo()) != null && (object = ((PrePayInfo)object).getOrderId()) != null) {
                    object4 = object;
                }
                object5.invoke(object4);
                return Unit.a;
            }
        }
        object6 = this.$payCallback;
        if (object != null && (object4 = ((BaseDto)object).getCode()) != null) {
            n8 = Integer.parseInt((String)object4);
            object3 = object4 = Boxing.d(n8);
        } else {
            object3 = null;
        }
        if (object != null) {
            object5 = ((BaseDto)object).getMsg();
        }
        object2 = String.valueOf(object5);
        int n10 = 8;
        Object var9_10 = null;
        boolean bl = false;
        b$a.a((b)object6, (Integer)object3, (String)object2, false, null, n10, null);
        return Unit.a;
    }
}


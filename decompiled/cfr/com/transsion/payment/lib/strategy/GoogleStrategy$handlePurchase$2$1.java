/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.bean.CheckPaymentBean;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

final class GoogleStrategy$handlePurchase$2$1
extends SuspendLambda
implements Function1 {
    final /* synthetic */ String $gpOrderId;
    final /* synthetic */ String $orderId;
    final /* synthetic */ String $productId;
    final /* synthetic */ String $purchaseToken;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    GoogleStrategy$handlePurchase$2$1(GoogleStrategy googleStrategy, String string2, String string3, String string4, String string5, Continuation continuation) {
        this.this$0 = googleStrategy;
        this.$productId = string2;
        this.$purchaseToken = string3;
        this.$orderId = string4;
        this.$gpOrderId = string5;
        super(1, continuation);
    }

    public final Continuation create(Continuation continuation) {
        GoogleStrategy googleStrategy = this.this$0;
        String string2 = this.$productId;
        String string3 = this.$purchaseToken;
        String string4 = this.$orderId;
        String string5 = this.$gpOrderId;
        GoogleStrategy$handlePurchase$2$1 googleStrategy$handlePurchase$2$1 = new GoogleStrategy$handlePurchase$2$1(googleStrategy, string2, string3, string4, string5, continuation);
        return googleStrategy$handlePurchase$2$1;
    }

    public final Object invoke(Continuation continuation) {
        continuation = (GoogleStrategy$handlePurchase$2$1)this.create(continuation);
        Unit unit = Unit.a;
        return ((GoogleStrategy$handlePurchase$2$1)continuation).invokeSuspend(unit);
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
            object4 = GoogleStrategy.m(this.this$0);
            object3 = this.$productId;
            String string2 = this.$purchaseToken;
            String string3 = this.$orderId;
            String string4 = this.$gpOrderId;
            this.label = n9;
            object = ((PaymentService)object4).g((String)object3, string2, string3, string4, this);
            if (object == object5) {
                return object5;
            }
        }
        object = (BaseDto)object;
        object5 = null;
        if (object != null) {
            object2 = ((BaseDto)object).getCode();
        } else {
            n8 = 0;
            object2 = null;
        }
        CharSequence charSequence = "0";
        n8 = Intrinsics.c(object2, charSequence) ? 1 : 0;
        if (n8 != 0) {
            object2 = GoogleStrategy.l(this.this$0);
            n9 = 0;
            charSequence = null;
            if (object2 != null) {
                object2.b(false);
            }
            object2 = d.a;
            ((d)object2).a("Will callback success");
            object4 = GoogleStrategy.l(this.this$0);
            if (object4 != null) {
                object3 = (CheckPaymentBean)((BaseDto)object).getData();
                if (object3 != null && (object3 = ((CheckPaymentBean)object3).getAddCoin()) != null) {
                    n9 = Integer.parseInt((String)object3);
                }
                if ((object = (CheckPaymentBean)((BaseDto)object).getData()) == null || (object = ((CheckPaymentBean)object).getBalanceCoin()) == null) {
                    object = "";
                }
                object3 = this.$orderId;
                object4.c(n9, (String)object, (String)object3);
            }
            object = GoogleStrategy.l(this.this$0);
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("Has callback ");
            ((StringBuilder)charSequence).append(object);
            object = ((StringBuilder)charSequence).toString();
            ((d)object2).a((String)object);
            GoogleStrategy.t(this.this$0, null);
            ((d)object2).a("handlePurchase \u53d1\u8d27\u6210\u529f");
            return Unit.a;
        }
        if (object != null) {
            object5 = ((BaseDto)object).getMsg();
        }
        object2 = new Exception((String)object5);
        throw object2;
    }
}


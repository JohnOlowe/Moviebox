package com.transsion.payment.lib.strategy;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CheckPaymentBean;
import com.transsion.payment.lib.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$2$1", f = "GoogleStrategy.kt", l = {290}, m = "invokeSuspend")
/* compiled from: source */
final class GoogleStrategy$handlePurchase$2$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $gpOrderId;
    final /* synthetic */ String $orderId;
    final /* synthetic */ String $productId;
    final /* synthetic */ String $purchaseToken;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GoogleStrategy$handlePurchase$2$1(GoogleStrategy googleStrategy, String str, String str2, String str3, String str4, Continuation<? super GoogleStrategy$handlePurchase$2$1> continuation) {
        super(1, continuation);
        this.this$0 = googleStrategy;
        this.$productId = str;
        this.$purchaseToken = str2;
        this.$orderId = str3;
        this.$gpOrderId = str4;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new GoogleStrategy$handlePurchase$2$1(this.this$0, this.$productId, this.$purchaseToken, this.$orderId, this.$gpOrderId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String addCoin;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PaymentService m11 = this.this$0.z();
            String str3 = this.$productId;
            String str4 = this.$purchaseToken;
            String str5 = this.$orderId;
            String str6 = this.$gpOrderId;
            this.label = 1;
            obj = m11.g(str3, str4, str5, str6, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        String str7 = null;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "0")) {
            b l11 = this.this$0.f56695j;
            int i12 = 0;
            if (l11 != null) {
                l11.b(false);
            }
            d dVar = d.f56668a;
            dVar.a("Will callback success");
            b l12 = this.this$0.f56695j;
            if (l12 != null) {
                CheckPaymentBean checkPaymentBean = (CheckPaymentBean) baseDto.getData();
                if (!(checkPaymentBean == null || (addCoin = checkPaymentBean.getAddCoin()) == null)) {
                    i12 = Integer.parseInt(addCoin);
                }
                CheckPaymentBean checkPaymentBean2 = (CheckPaymentBean) baseDto.getData();
                if (checkPaymentBean2 == null || (str2 = checkPaymentBean2.getBalanceCoin()) == null) {
                    str2 = "";
                }
                l12.c(i12, str2, this.$orderId);
            }
            dVar.a("Has callback " + this.this$0.f56695j);
            this.this$0.f56695j = null;
            dVar.a("handlePurchase 发货成功");
            return Unit.f74408a;
        }
        if (baseDto != null) {
            str7 = baseDto.getMsg();
        }
        throw new Exception(str7);
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((GoogleStrategy$handlePurchase$2$1) create(continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.payment.lib;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.payment.lib.bean.CheckPaymentBean;
import com.transsion.payment.lib.bean.CreateOrderRes;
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
@DebugMetadata(c = "com.transsion.payment.lib.PaymentClientHelper$realPay$1$onPurchasesUpdated$1", f = "PaymentClientHelper.kt", l = {126}, m = "invokeSuspend")
/* compiled from: source */
final class PaymentClientHelper$realPay$1$onPurchasesUpdated$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ CreateOrderRes $orderRequest;
    final /* synthetic */ b $payCallback;
    final /* synthetic */ PaymentService $paymentService;
    int label;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.transsion.payment.lib.PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1", f = "PaymentClientHelper.kt", l = {128}, m = "invokeSuspend")
    /* renamed from: com.transsion.payment.lib.PaymentClientHelper$realPay$1$onPurchasesUpdated$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(paymentService, createOrderRes, bVar, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            String str3;
            String str4;
            String addCoin;
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                PaymentService paymentService = paymentService;
                String tradingOrderId = createOrderRes.getTradingOrderId();
                this.label = 1;
                obj = paymentService.e(tradingOrderId, this);
                if (obj == f11) {
                    return f11;
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            BaseDto baseDto = (BaseDto) obj;
            String str5 = null;
            if (baseDto != null) {
                str = baseDto.getCode();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, "0")) {
                d.f56668a.a(PaymentClientHelper.f56658a.b() + " --> realPay() --> paynicorn 发货成功");
                int i12 = 0;
                bVar.b(false);
                b bVar = bVar;
                CheckPaymentBean checkPaymentBean = (CheckPaymentBean) baseDto.getData();
                if (!(checkPaymentBean == null || (addCoin = checkPaymentBean.getAddCoin()) == null)) {
                    i12 = Integer.parseInt(addCoin);
                }
                CheckPaymentBean checkPaymentBean2 = (CheckPaymentBean) baseDto.getData();
                if (checkPaymentBean2 == null || (str4 = checkPaymentBean2.getBalanceCoin()) == null) {
                    str4 = "";
                }
                bVar.c(i12, str4, createOrderRes.getTradingOrderId());
                return Unit.f74408a;
            }
            d dVar = d.f56668a;
            String a11 = PaymentClientHelper.f56658a.b();
            if (baseDto != null) {
                str2 = baseDto.getCode();
            } else {
                str2 = null;
            }
            if (baseDto != null) {
                str3 = baseDto.getMsg();
            } else {
                str3 = null;
            }
            dVar.b(a11 + " --> realPay() --> orderCheckResult?.code = " + str2 + " -- orderCheckResult?.msg = " + str3 + " -- 接口请求失败");
            if (baseDto != null) {
                str5 = baseDto.getMsg();
            }
            throw new Exception(str5);
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PaymentClientHelper$realPay$1$onPurchasesUpdated$1(b bVar, CreateOrderRes createOrderRes, PaymentService paymentService, Continuation<? super PaymentClientHelper$realPay$1$onPurchasesUpdated$1> continuation) {
        super(2, continuation);
        this.$payCallback = bVar;
        this.$orderRequest = createOrderRes;
        this.$paymentService = paymentService;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentClientHelper$realPay$1$onPurchasesUpdated$1(this.$payCallback, this.$orderRequest, this.$paymentService, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PayUtils payUtils = PayUtils.f56657a;
            final PaymentService paymentService = this.$paymentService;
            final CreateOrderRes createOrderRes = this.$orderRequest;
            final b bVar = this.$payCallback;
            AnonymousClass1 r52 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (PayUtils.b(payUtils, 0, 0, r52, this, 3, (Object) null) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                d dVar = d.f56668a;
                String a11 = PaymentClientHelper.f56658a.b();
                String message = e11.getMessage();
                dVar.b(a11 + " --> realPay() --> handlePurchase 发货进行中ing --> e = " + message);
                this.$payCallback.b(false);
                this.$payCallback.a(Boxing.d(-30), e11.getMessage(), false, this.$orderRequest.getTradingOrderId());
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PaymentClientHelper$realPay$1$onPurchasesUpdated$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.payment.lib.strategy;

import com.android.billingclient.api.Purchase;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.payment.lib.strategy.GoogleStrategy$orderCheck$1$1", f = "GoogleStrategy.kt", l = {191}, m = "invokeSuspend")
/* compiled from: source */
final class GoogleStrategy$orderCheck$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Purchase> $purchaseList;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GoogleStrategy$orderCheck$1$1(List<Purchase> list, GoogleStrategy googleStrategy, Continuation<? super GoogleStrategy$orderCheck$1$1> continuation) {
        super(2, continuation);
        this.$purchaseList = list;
        this.this$0 = googleStrategy;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleStrategy$orderCheck$1$1(this.$purchaseList, this.this$0, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            java.lang.Object r1 = r13.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r13.L$0
            com.transsion.payment.lib.strategy.GoogleStrategy r3 = (com.transsion.payment.lib.strategy.GoogleStrategy) r3
            kotlin.ResultKt.b(r14)
            goto L_0x0031
        L_0x0017:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x001f:
            kotlin.ResultKt.b(r14)
            java.util.List<com.android.billingclient.api.Purchase> r14 = r13.$purchaseList
            kotlin.jvm.internal.Intrinsics.e(r14)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            com.transsion.payment.lib.strategy.GoogleStrategy r1 = r13.this$0
            java.util.Iterator r14 = r14.iterator()
            r3 = r1
            r1 = r14
        L_0x0031:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L_0x00dd
            java.lang.Object r14 = r1.next()
            com.android.billingclient.api.Purchase r14 = (com.android.billingclient.api.Purchase) r14
            com.transsion.payment.lib.d r4 = com.transsion.payment.lib.d.f56668a
            int r5 = r14.e()
            java.lang.String r6 = r14.g()
            long r7 = r14.f()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "fetch purchase result: state "
            r9.append(r10)
            r9.append(r5)
            java.lang.String r5 = " "
            r9.append(r5)
            r9.append(r6)
            java.lang.String r6 = " result size: "
            r9.append(r6)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r4.a(r7)
            int r7 = r14.e()
            if (r7 == r2) goto L_0x0031
            int r7 = r14.e()
            java.lang.String r8 = r14.g()
            long r9 = r14.f()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "遇到未发货订单 fetch purchase result: state "
            r11.append(r12)
            r11.append(r7)
            r11.append(r5)
            r11.append(r8)
            r11.append(r6)
            r11.append(r9)
            java.lang.String r5 = r11.toString()
            r4.c(r5)
            com.android.billingclient.api.a r4 = r14.a()
            r5 = 0
            if (r4 == 0) goto L_0x00ae
            java.lang.String r4 = r4.a()
            r9 = r4
            goto L_0x00af
        L_0x00ae:
            r9 = r5
        L_0x00af:
            java.lang.String r8 = r14.g()
            java.lang.String r4 = "getPurchaseToken(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r4)
            java.lang.String r10 = r14.b()
            java.util.List r14 = r14.d()
            if (r14 == 0) goto L_0x00ca
            r4 = 0
            java.lang.Object r14 = r14.get(r4)
            r5 = r14
            java.lang.String r5 = (java.lang.String) r5
        L_0x00ca:
            r7 = r5
            com.transsion.payment.lib.PaymentService r6 = r3.z()
            r13.L$0 = r3
            r13.L$1 = r1
            r13.label = r2
            r11 = r13
            java.lang.Object r14 = r6.g(r7, r8, r9, r10, r11)
            if (r14 != r0) goto L_0x0031
            return r0
        L_0x00dd:
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.strategy.GoogleStrategy$orderCheck$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((GoogleStrategy$orderCheck$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

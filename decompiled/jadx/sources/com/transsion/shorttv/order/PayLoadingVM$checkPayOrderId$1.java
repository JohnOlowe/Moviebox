package com.transsion.shorttv.order;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.order.PayLoadingVM$checkPayOrderId$1", f = "PayLoadingVM.kt", l = {71}, m = "invokeSuspend")
/* compiled from: source */
final class PayLoadingVM$checkPayOrderId$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isDebug;
    final /* synthetic */ String $projectName;
    final /* synthetic */ String $tradingOrderId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ PayLoadingVM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PayLoadingVM$checkPayOrderId$1(String str, String str2, boolean z10, PayLoadingVM payLoadingVM, Continuation<? super PayLoadingVM$checkPayOrderId$1> continuation) {
        super(2, continuation);
        this.$tradingOrderId = str;
        this.$projectName = str2;
        this.$isDebug = z10;
        this.this$0 = payLoadingVM;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PayLoadingVM$checkPayOrderId$1 payLoadingVM$checkPayOrderId$1 = new PayLoadingVM$checkPayOrderId$1(this.$tradingOrderId, this.$projectName, this.$isDebug, this.this$0, continuation);
        payLoadingVM$checkPayOrderId$1.L$0 = obj;
        return payLoadingVM$checkPayOrderId$1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0074, code lost:
        if (r0.intValue() != 0) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007d, code lost:
        if (r0.intValue() != 1) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00aa, code lost:
        if (r0.intValue() != 3) goto L_0x00ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b5, code lost:
        if (r0.intValue() == 5) goto L_0x00b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b7, code lost:
        r0 = r4.f65248f;
        r1 = (com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity) r11.getData();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c1, code lost:
        if (r1 == null) goto L_0x00cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00c3, code lost:
        r1 = r1.getOrderStatus();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00c7, code lost:
        if (r1 != null) goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00ca, code lost:
        r6 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00cc, code lost:
        r6 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00cd, code lost:
        r11 = (com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity) r11.getData();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d3, code lost:
        if (r11 == null) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00d5, code lost:
        r11 = r11.getDescription();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00d9, code lost:
        if (r11 != null) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00dc, code lost:
        r5 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00de, code lost:
        r5 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00df, code lost:
        r0.n(new com.transsion.shorttv.order.bean.HttpErrorBodyBean(r5, r6, (java.lang.String) null, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null));
     */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0106 A[Catch:{ all -> 0x0023 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x012d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L_0x002e
            if (r1 != r2) goto L_0x0026
            boolean r0 = r10.Z$0
            java.lang.Object r1 = r10.L$2
            com.transsion.shorttv.order.PayLoadingVM r1 = (com.transsion.shorttv.order.PayLoadingVM) r1
            java.lang.Object r4 = r10.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r10.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0023 }
            r9 = r0
            r8 = r4
            r7 = r5
        L_0x0021:
            r4 = r1
            goto L_0x0057
        L_0x0023:
            r11 = move-exception
            goto L_0x011a
        L_0x0026:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x002e:
            kotlin.ResultKt.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.n0 r11 = (kotlinx.coroutines.n0) r11
            java.lang.String r5 = r10.$tradingOrderId
            java.lang.String r4 = r10.$projectName
            boolean r11 = r10.$isDebug
            com.transsion.shorttv.order.PayLoadingVM r1 = r10.this$0
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch:{ all -> 0x0023 }
            com.transsion.shorttv.order.g r6 = com.transsion.shorttv.order.g.f65257a     // Catch:{ all -> 0x0023 }
            r10.L$0 = r5     // Catch:{ all -> 0x0023 }
            r10.L$1 = r4     // Catch:{ all -> 0x0023 }
            r10.L$2 = r1     // Catch:{ all -> 0x0023 }
            r10.Z$0 = r11     // Catch:{ all -> 0x0023 }
            r10.label = r2     // Catch:{ all -> 0x0023 }
            java.lang.Object r6 = r6.c(r5, r4, r11, r10)     // Catch:{ all -> 0x0023 }
            if (r6 != r0) goto L_0x0052
            return r0
        L_0x0052:
            r9 = r11
            r8 = r4
            r7 = r5
            r11 = r6
            goto L_0x0021
        L_0x0057:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0023 }
            java.lang.Object r0 = r11.getData()     // Catch:{ all -> 0x0023 }
            com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity r0 = (com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity) r0     // Catch:{ all -> 0x0023 }
            if (r0 == 0) goto L_0x006c
            java.lang.String r0 = r0.getOrderStatus()     // Catch:{ all -> 0x0023 }
            if (r0 == 0) goto L_0x006c
            java.lang.Integer r0 = kotlin.text.StringsKt.v(r0)     // Catch:{ all -> 0x0023 }
            goto L_0x006d
        L_0x006c:
            r0 = 0
        L_0x006d:
            if (r0 != 0) goto L_0x0070
            goto L_0x0076
        L_0x0070:
            int r1 = r0.intValue()     // Catch:{ all -> 0x0023 }
            if (r1 == 0) goto L_0x00ec
        L_0x0076:
            if (r0 != 0) goto L_0x0079
            goto L_0x007f
        L_0x0079:
            int r1 = r0.intValue()     // Catch:{ all -> 0x0023 }
            if (r1 == r2) goto L_0x00ec
        L_0x007f:
            if (r0 != 0) goto L_0x0082
            goto L_0x008b
        L_0x0082:
            int r1 = r0.intValue()     // Catch:{ all -> 0x0023 }
            r2 = 4
            if (r1 != r2) goto L_0x008b
            goto L_0x00ec
        L_0x008b:
            if (r0 != 0) goto L_0x008e
            goto L_0x00a2
        L_0x008e:
            int r1 = r0.intValue()     // Catch:{ all -> 0x0023 }
            r2 = 2
            if (r1 != r2) goto L_0x00a2
            androidx.lifecycle.b0 r0 = r4.f65247e     // Catch:{ all -> 0x0023 }
            java.lang.Object r11 = r11.getData()     // Catch:{ all -> 0x0023 }
            r0.n(r11)     // Catch:{ all -> 0x0023 }
            goto L_0x0113
        L_0x00a2:
            if (r0 != 0) goto L_0x00a5
            goto L_0x00ac
        L_0x00a5:
            int r1 = r0.intValue()     // Catch:{ all -> 0x0023 }
            r2 = 3
            if (r1 == r2) goto L_0x00b7
        L_0x00ac:
            if (r0 != 0) goto L_0x00b0
            goto L_0x0113
        L_0x00b0:
            int r0 = r0.intValue()     // Catch:{ all -> 0x0023 }
            r1 = 5
            if (r0 != r1) goto L_0x0113
        L_0x00b7:
            androidx.lifecycle.b0 r0 = r4.f65248f     // Catch:{ all -> 0x0023 }
            java.lang.Object r1 = r11.getData()     // Catch:{ all -> 0x0023 }
            com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity r1 = (com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity) r1     // Catch:{ all -> 0x0023 }
            if (r1 == 0) goto L_0x00cc
            java.lang.String r1 = r1.getOrderStatus()     // Catch:{ all -> 0x0023 }
            if (r1 != 0) goto L_0x00ca
            goto L_0x00cc
        L_0x00ca:
            r6 = r1
            goto L_0x00cd
        L_0x00cc:
            r6 = r3
        L_0x00cd:
            java.lang.Object r11 = r11.getData()     // Catch:{ all -> 0x0023 }
            com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity r11 = (com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity) r11     // Catch:{ all -> 0x0023 }
            if (r11 == 0) goto L_0x00de
            java.lang.String r11 = r11.getDescription()     // Catch:{ all -> 0x0023 }
            if (r11 != 0) goto L_0x00dc
            goto L_0x00de
        L_0x00dc:
            r5 = r11
            goto L_0x00df
        L_0x00de:
            r5 = r3
        L_0x00df:
            com.transsion.shorttv.order.bean.HttpErrorBodyBean r11 = new com.transsion.shorttv.order.bean.HttpErrorBodyBean     // Catch:{ all -> 0x0023 }
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0023 }
            r0.n(r11)     // Catch:{ all -> 0x0023 }
            goto L_0x0113
        L_0x00ec:
            java.lang.Object r0 = r11.getData()     // Catch:{ all -> 0x0023 }
            com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity r0 = (com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity) r0     // Catch:{ all -> 0x0023 }
            if (r0 == 0) goto L_0x00fd
            java.lang.String r0 = r0.getOrderStatus()     // Catch:{ all -> 0x0023 }
            if (r0 != 0) goto L_0x00fb
            goto L_0x00fd
        L_0x00fb:
            r5 = r0
            goto L_0x00fe
        L_0x00fd:
            r5 = r3
        L_0x00fe:
            java.lang.Object r11 = r11.getData()     // Catch:{ all -> 0x0023 }
            com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity r11 = (com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity) r11     // Catch:{ all -> 0x0023 }
            if (r11 == 0) goto L_0x010f
            java.lang.String r11 = r11.getDescription()     // Catch:{ all -> 0x0023 }
            if (r11 != 0) goto L_0x010d
            goto L_0x010f
        L_0x010d:
            r6 = r11
            goto L_0x0110
        L_0x010f:
            r6 = r3
        L_0x0110:
            r4.o(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0023 }
        L_0x0113:
            kotlin.Unit r11 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0023 }
            java.lang.Object r11 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0023 }
            goto L_0x0124
        L_0x011a:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r11 = kotlin.ResultKt.a(r11)
            java.lang.Object r11 = kotlin.Result.m1constructorimpl(r11)
        L_0x0124:
            com.transsion.shorttv.order.PayLoadingVM r0 = r10.this$0
            java.lang.Throwable r11 = kotlin.Result.m4exceptionOrNullimpl(r11)
            if (r11 != 0) goto L_0x012d
            goto L_0x0150
        L_0x012d:
            boolean r1 = r11 instanceof retrofit2.HttpException
            if (r1 == 0) goto L_0x013a
            com.transsion.shorttv.order.bean.HttpErrorBodyBean$a r1 = com.transsion.shorttv.order.bean.HttpErrorBodyBean.Companion
            retrofit2.HttpException r11 = (retrofit2.HttpException) r11
            com.transsion.shorttv.order.bean.HttpErrorBodyBean r11 = r1.a(r11)
            goto L_0x0149
        L_0x013a:
            com.transsion.shorttv.order.bean.HttpErrorBodyBean r1 = new com.transsion.shorttv.order.bean.HttpErrorBodyBean
            java.lang.String r11 = r11.getMessage()
            if (r11 != 0) goto L_0x0143
            r11 = r3
        L_0x0143:
            java.lang.String r2 = "-1"
            r1.<init>(r11, r2, r3)
            r11 = r1
        L_0x0149:
            androidx.lifecycle.b0 r0 = r0.f65248f
            r0.n(r11)
        L_0x0150:
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.order.PayLoadingVM$checkPayOrderId$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PayLoadingVM$checkPayOrderId$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

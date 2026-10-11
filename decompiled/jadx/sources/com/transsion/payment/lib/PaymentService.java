package com.transsion.payment.lib;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import zg.c;

/* compiled from: source */
public final class PaymentService {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f56664a = LazyKt.b(new g());

    private final String b() {
        String simpleName = PaymentService.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final a c() {
        return (a) this.f56664a.getValue();
    }

    /* access modifiers changed from: private */
    public static final a f() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.transsion.payment.lib.PaymentService$getSkuList$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.payment.lib.PaymentService$getSkuList$1 r0 = (com.transsion.payment.lib.PaymentService$getSkuList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.payment.lib.PaymentService$getSkuList$1 r0 = new com.transsion.payment.lib.PaymentService$getSkuList$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x004b
        L_0x0029:
            r8 = move-exception
            goto L_0x004c
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0033:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            com.transsion.payment.lib.a r8 = r7.c()     // Catch:{ all -> 0x0029 }
            vg.a$a r2 = vg.a.f27554a     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x0029 }
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r8 = r8.e(r2, r0)     // Catch:{ all -> 0x0029 }
            if (r8 != r1) goto L_0x004b
            return r1
        L_0x004b:
            return r8
        L_0x004c:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x00cb
            boolean r0 = r8 instanceof retrofit2.HttpException
            r1 = 0
            if (r0 == 0) goto L_0x00a9
            com.transsion.payment.lib.d r0 = com.transsion.payment.lib.d.f56668a
            java.lang.String r2 = r7.b()
            r3 = r8
            retrofit2.HttpException r3 = (retrofit2.HttpException) r3
            int r4 = r3.code()
            java.lang.String r5 = r3.message()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r2 = " --> getSkuList() --> code = "
            r6.append(r2)
            r6.append(r4)
            java.lang.String r2 = " -- message = "
            r6.append(r2)
            r6.append(r5)
            java.lang.String r2 = r6.toString()
            r0.b(r2)
            com.tn.lib.net.bean.BaseDto r0 = new com.tn.lib.net.bean.BaseDto
            java.lang.String r8 = r8.getMessage()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r2 = r3.code()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = ""
            r0.<init>(r8, r2, r1, r3)
            return r0
        L_0x00a9:
            com.transsion.payment.lib.d r0 = com.transsion.payment.lib.d.f56668a
            java.lang.String r2 = r7.b()
            java.lang.String r8 = r8.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " --> getSkuList() --> error = "
            r3.append(r2)
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            r0.b(r8)
            return r1
        L_0x00cb:
            kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.PaymentService.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.payment.lib.PaymentService$orderCheck4Paynicorn$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.payment.lib.PaymentService$orderCheck4Paynicorn$1 r0 = (com.transsion.payment.lib.PaymentService$orderCheck4Paynicorn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.payment.lib.PaymentService$orderCheck4Paynicorn$1 r0 = new com.transsion.payment.lib.PaymentService$orderCheck4Paynicorn$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x006c
        L_0x0029:
            r6 = move-exception
            goto L_0x006f
        L_0x002b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0033:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            com.google.gson.JsonObject r7 = new com.google.gson.JsonObject     // Catch:{ all -> 0x0029 }
            r7.<init>()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = "tradingOrderId"
            r7.addProperty((java.lang.String) r2, (java.lang.String) r6)     // Catch:{ all -> 0x0029 }
            okhttp3.RequestBody$Companion r6 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r7, r2)     // Catch:{ all -> 0x0029 }
            okhttp3.MediaType$Companion r2 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = "application/json"
            okhttp3.MediaType r2 = r2.parse(r4)     // Catch:{ all -> 0x0029 }
            okhttp3.RequestBody r6 = r6.create((java.lang.String) r7, (okhttp3.MediaType) r2)     // Catch:{ all -> 0x0029 }
            com.transsion.payment.lib.a r7 = r5.c()     // Catch:{ all -> 0x0029 }
            vg.a$a r2 = vg.a.f27554a     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x0029 }
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r7 = r7.a(r2, r6, r0)     // Catch:{ all -> 0x0029 }
            if (r7 != r1) goto L_0x006c
            return r1
        L_0x006c:
            com.tn.lib.net.bean.BaseDto r7 = (com.tn.lib.net.bean.BaseDto) r7     // Catch:{ all -> 0x0029 }
            return r7
        L_0x006f:
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)
            java.lang.Throwable r6 = kotlin.Result.m4exceptionOrNullimpl(r6)
            if (r6 == 0) goto L_0x00ce
            boolean r7 = r6 instanceof retrofit2.HttpException
            r0 = 0
            if (r7 == 0) goto L_0x00b0
            com.transsion.payment.lib.bean.HttpErrorBodyBean$a r7 = com.transsion.payment.lib.bean.HttpErrorBodyBean.Companion
            retrofit2.HttpException r6 = (retrofit2.HttpException) r6
            com.transsion.payment.lib.bean.HttpErrorBodyBean r6 = r7.a(r6)
            com.tn.lib.net.bean.BaseDto r7 = new com.tn.lib.net.bean.BaseDto
            java.lang.String r1 = ""
            if (r6 == 0) goto L_0x0098
            java.lang.String r2 = r6.getMessage()
            if (r2 != 0) goto L_0x0099
        L_0x0098:
            r2 = r1
        L_0x0099:
            if (r6 == 0) goto L_0x00a1
            java.lang.String r3 = r6.getCode()
            if (r3 != 0) goto L_0x00a2
        L_0x00a1:
            r3 = r1
        L_0x00a2:
            if (r6 == 0) goto L_0x00ac
            java.lang.String r6 = r6.getReason()
            if (r6 != 0) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r1 = r6
        L_0x00ac:
            r7.<init>(r2, r3, r0, r1)
            return r7
        L_0x00b0:
            com.transsion.payment.lib.d r7 = com.transsion.payment.lib.d.f56668a
            java.lang.String r1 = r5.b()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> orderCheck4Paynicorn() --> it = "
            r2.append(r1)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r7.b(r6)
            return r0
        L_0x00ce:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.PaymentService.e(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.transsion.payment.lib.PaymentService$paymentOrderCheck$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsion.payment.lib.PaymentService$paymentOrderCheck$1 r0 = (com.transsion.payment.lib.PaymentService$paymentOrderCheck$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.payment.lib.PaymentService$paymentOrderCheck$1 r0 = new com.transsion.payment.lib.PaymentService$paymentOrderCheck$1
            r0.<init>(r4, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x0029 }
            goto L_0x007b
        L_0x0029:
            r5 = move-exception
            goto L_0x007e
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r9)
            kotlin.Result$Companion r9 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            com.google.gson.JsonObject r9 = new com.google.gson.JsonObject     // Catch:{ all -> 0x0029 }
            r9.<init>()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = "skuId"
            r9.addProperty((java.lang.String) r2, (java.lang.String) r5)     // Catch:{ all -> 0x0029 }
            java.lang.String r5 = "purchaseToken"
            r9.addProperty((java.lang.String) r5, (java.lang.String) r6)     // Catch:{ all -> 0x0029 }
            java.lang.String r5 = "tradingOrderId"
            r9.addProperty((java.lang.String) r5, (java.lang.String) r7)     // Catch:{ all -> 0x0029 }
            java.lang.String r5 = "gpOrderId"
            r9.addProperty((java.lang.String) r5, (java.lang.String) r8)     // Catch:{ all -> 0x0029 }
            okhttp3.RequestBody$Companion r5 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x0029 }
            java.lang.String r6 = r9.toString()     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r6, r7)     // Catch:{ all -> 0x0029 }
            okhttp3.MediaType$Companion r7 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x0029 }
            java.lang.String r8 = "application/json"
            okhttp3.MediaType r7 = r7.parse(r8)     // Catch:{ all -> 0x0029 }
            okhttp3.RequestBody r5 = r5.create((java.lang.String) r6, (okhttp3.MediaType) r7)     // Catch:{ all -> 0x0029 }
            com.transsion.payment.lib.a r6 = r4.c()     // Catch:{ all -> 0x0029 }
            vg.a$a r7 = vg.a.f27554a     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = r7.a()     // Catch:{ all -> 0x0029 }
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r9 = r6.c(r7, r5, r0)     // Catch:{ all -> 0x0029 }
            if (r9 != r1) goto L_0x007b
            return r1
        L_0x007b:
            com.tn.lib.net.bean.BaseDto r9 = (com.tn.lib.net.bean.BaseDto) r9     // Catch:{ all -> 0x0029 }
            return r9
        L_0x007e:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r5)
            java.lang.Throwable r5 = kotlin.Result.m4exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x00fd
            boolean r6 = r5 instanceof retrofit2.HttpException
            r7 = 0
            if (r6 == 0) goto L_0x00db
            com.transsion.payment.lib.d r6 = com.transsion.payment.lib.d.f56668a
            java.lang.String r8 = r4.b()
            r9 = r5
            retrofit2.HttpException r9 = (retrofit2.HttpException) r9
            int r0 = r9.code()
            java.lang.String r1 = r9.message()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r8)
            java.lang.String r8 = " --> paymentOrderCheck() --> code = "
            r2.append(r8)
            r2.append(r0)
            java.lang.String r8 = " -- message = "
            r2.append(r8)
            r2.append(r1)
            java.lang.String r8 = r2.toString()
            r6.b(r8)
            com.tn.lib.net.bean.BaseDto r6 = new com.tn.lib.net.bean.BaseDto
            java.lang.String r5 = r5.getMessage()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            int r8 = r9.code()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = ""
            r6.<init>(r5, r8, r7, r9)
            return r6
        L_0x00db:
            com.transsion.payment.lib.d r6 = com.transsion.payment.lib.d.f56668a
            java.lang.String r8 = r4.b()
            java.lang.String r5 = r5.getMessage()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r8)
            java.lang.String r8 = " --> paymentOrderCheck() --> error = "
            r9.append(r8)
            r9.append(r5)
            java.lang.String r5 = r9.toString()
            r6.b(r5)
            return r7
        L_0x00fd:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.PaymentService.g(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(java.lang.String r5, java.lang.String r6, java.util.Map r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.transsion.payment.lib.PaymentService$paymentOrderCreate4Gp$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.payment.lib.PaymentService$paymentOrderCreate4Gp$1 r0 = (com.transsion.payment.lib.PaymentService$paymentOrderCreate4Gp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.payment.lib.PaymentService$paymentOrderCreate4Gp$1 r0 = new com.transsion.payment.lib.PaymentService$paymentOrderCreate4Gp$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.ResultKt.b(r8)     // Catch:{ all -> 0x0029 }
            goto L_0x0084
        L_0x0029:
            r5 = move-exception
            goto L_0x0087
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            com.google.gson.JsonObject r8 = new com.google.gson.JsonObject     // Catch:{ all -> 0x0029 }
            r8.<init>()     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = "skuId"
            r8.addProperty((java.lang.String) r2, (java.lang.String) r5)     // Catch:{ all -> 0x0029 }
            java.lang.String r5 = "cpFrontPage"
            r8.addProperty((java.lang.String) r5, (java.lang.String) r6)     // Catch:{ all -> 0x0029 }
            java.lang.String r5 = "toString(...)"
            if (r7 == 0) goto L_0x005c
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ all -> 0x0029 }
            r6.<init>(r7)     // Catch:{ all -> 0x0029 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0029 }
            kotlin.jvm.internal.Intrinsics.g(r6, r5)     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = "ext"
            r8.addProperty((java.lang.String) r7, (java.lang.String) r6)     // Catch:{ all -> 0x0029 }
        L_0x005c:
            okhttp3.RequestBody$Companion r6 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = r8.toString()     // Catch:{ all -> 0x0029 }
            kotlin.jvm.internal.Intrinsics.g(r7, r5)     // Catch:{ all -> 0x0029 }
            okhttp3.MediaType$Companion r5 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x0029 }
            java.lang.String r8 = "application/json"
            okhttp3.MediaType r5 = r5.parse(r8)     // Catch:{ all -> 0x0029 }
            okhttp3.RequestBody r5 = r6.create((java.lang.String) r7, (okhttp3.MediaType) r5)     // Catch:{ all -> 0x0029 }
            com.transsion.payment.lib.a r6 = r4.c()     // Catch:{ all -> 0x0029 }
            vg.a$a r7 = vg.a.f27554a     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = r7.a()     // Catch:{ all -> 0x0029 }
            r0.label = r3     // Catch:{ all -> 0x0029 }
            java.lang.Object r8 = r6.b(r7, r5, r0)     // Catch:{ all -> 0x0029 }
            if (r8 != r1) goto L_0x0084
            return r1
        L_0x0084:
            com.tn.lib.net.bean.BaseDto r8 = (com.tn.lib.net.bean.BaseDto) r8     // Catch:{ all -> 0x0029 }
            return r8
        L_0x0087:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.m1constructorimpl(r5)
            java.lang.Throwable r5 = kotlin.Result.m4exceptionOrNullimpl(r5)
            if (r5 == 0) goto L_0x0106
            boolean r6 = r5 instanceof retrofit2.HttpException
            r7 = 0
            if (r6 == 0) goto L_0x00e4
            com.transsion.payment.lib.d r6 = com.transsion.payment.lib.d.f56668a
            java.lang.String r8 = r4.b()
            r0 = r5
            retrofit2.HttpException r0 = (retrofit2.HttpException) r0
            int r1 = r0.code()
            java.lang.String r2 = r0.message()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r8)
            java.lang.String r8 = " --> paymentOrderCreate4Gp() --> code = "
            r3.append(r8)
            r3.append(r1)
            java.lang.String r8 = " -- message = "
            r3.append(r8)
            r3.append(r2)
            java.lang.String r8 = r3.toString()
            r6.b(r8)
            com.tn.lib.net.bean.BaseDto r6 = new com.tn.lib.net.bean.BaseDto
            java.lang.String r5 = r5.getMessage()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            int r8 = r0.code()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r0 = ""
            r6.<init>(r5, r8, r7, r0)
            return r6
        L_0x00e4:
            com.transsion.payment.lib.d r6 = com.transsion.payment.lib.d.f56668a
            java.lang.String r8 = r4.b()
            java.lang.String r5 = r5.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r8 = " --> paymentOrderCreate4Gp() --> error = "
            r0.append(r8)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.b(r5)
            return r7
        L_0x0106:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.PaymentService.h(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i(java.lang.String r6, java.lang.Double r7, java.lang.String r8, java.util.Map r9, kotlin.coroutines.Continuation r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.transsion.payment.lib.PaymentService$paymentOrderCreate4Paynicorn$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.payment.lib.PaymentService$paymentOrderCreate4Paynicorn$1 r0 = (com.transsion.payment.lib.PaymentService$paymentOrderCreate4Paynicorn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.payment.lib.PaymentService$paymentOrderCreate4Paynicorn$1 r0 = new com.transsion.payment.lib.PaymentService$paymentOrderCreate4Paynicorn$1
            r0.<init>(r5, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x002a }
            goto L_0x0092
        L_0x002a:
            r6 = move-exception
            goto L_0x0095
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r10)
            kotlin.Result$Companion r10 = kotlin.Result.Companion     // Catch:{ all -> 0x002a }
            com.google.gson.JsonObject r10 = new com.google.gson.JsonObject     // Catch:{ all -> 0x002a }
            r10.<init>()     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "skuId"
            r10.addProperty((java.lang.String) r2, (java.lang.String) r6)     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "payAmount"
            if (r7 == 0) goto L_0x004c
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x002a }
            goto L_0x004d
        L_0x004c:
            r7 = r4
        L_0x004d:
            r10.addProperty((java.lang.String) r6, (java.lang.String) r7)     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "cpFrontPage"
            r10.addProperty((java.lang.String) r6, (java.lang.String) r8)     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "toString(...)"
            if (r9 == 0) goto L_0x006a
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ all -> 0x002a }
            r7.<init>(r9)     // Catch:{ all -> 0x002a }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x002a }
            kotlin.jvm.internal.Intrinsics.g(r7, r6)     // Catch:{ all -> 0x002a }
            java.lang.String r8 = "ext"
            r10.addProperty((java.lang.String) r8, (java.lang.String) r7)     // Catch:{ all -> 0x002a }
        L_0x006a:
            okhttp3.RequestBody$Companion r7 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x002a }
            java.lang.String r8 = r10.toString()     // Catch:{ all -> 0x002a }
            kotlin.jvm.internal.Intrinsics.g(r8, r6)     // Catch:{ all -> 0x002a }
            okhttp3.MediaType$Companion r6 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x002a }
            java.lang.String r9 = "application/json"
            okhttp3.MediaType r6 = r6.parse(r9)     // Catch:{ all -> 0x002a }
            okhttp3.RequestBody r6 = r7.create((java.lang.String) r8, (okhttp3.MediaType) r6)     // Catch:{ all -> 0x002a }
            com.transsion.payment.lib.a r7 = r5.c()     // Catch:{ all -> 0x002a }
            vg.a$a r8 = vg.a.f27554a     // Catch:{ all -> 0x002a }
            java.lang.String r8 = r8.a()     // Catch:{ all -> 0x002a }
            r0.label = r3     // Catch:{ all -> 0x002a }
            java.lang.Object r10 = r7.d(r8, r6, r0)     // Catch:{ all -> 0x002a }
            if (r10 != r1) goto L_0x0092
            return r1
        L_0x0092:
            com.tn.lib.net.bean.BaseDto r10 = (com.tn.lib.net.bean.BaseDto) r10     // Catch:{ all -> 0x002a }
            return r10
        L_0x0095:
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)
            java.lang.Throwable r6 = kotlin.Result.m4exceptionOrNullimpl(r6)
            if (r6 == 0) goto L_0x0113
            boolean r7 = r6 instanceof retrofit2.HttpException
            if (r7 == 0) goto L_0x00f1
            com.transsion.payment.lib.d r7 = com.transsion.payment.lib.d.f56668a
            java.lang.String r8 = r5.b()
            r9 = r6
            retrofit2.HttpException r9 = (retrofit2.HttpException) r9
            int r10 = r9.code()
            java.lang.String r0 = r9.message()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            java.lang.String r8 = " --> paymentOrderCreate4Paynicorn() --> code = "
            r1.append(r8)
            r1.append(r10)
            java.lang.String r8 = " -- message = "
            r1.append(r8)
            r1.append(r0)
            java.lang.String r8 = r1.toString()
            r7.b(r8)
            com.tn.lib.net.bean.BaseDto r7 = new com.tn.lib.net.bean.BaseDto
            java.lang.String r6 = r6.getMessage()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            int r8 = r9.code()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = ""
            r7.<init>(r6, r8, r4, r9)
            return r7
        L_0x00f1:
            com.transsion.payment.lib.d r7 = com.transsion.payment.lib.d.f56668a
            java.lang.String r8 = r5.b()
            java.lang.String r6 = r6.getMessage()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r8)
            java.lang.String r8 = " --> paymentOrderCreate4Paynicorn() --> error = "
            r9.append(r8)
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r7.b(r6)
            return r4
        L_0x0113:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.PaymentService.i(java.lang.String, java.lang.Double, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

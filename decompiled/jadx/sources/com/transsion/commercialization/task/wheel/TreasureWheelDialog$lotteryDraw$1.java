package com.transsion.commercialization.task.wheel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.commercialization.task.wheel.TreasureWheelDialog$lotteryDraw$1", f = "TreasureWheelDialog.kt", l = {166, 168}, m = "invokeSuspend")
/* compiled from: source */
final class TreasureWheelDialog$lotteryDraw$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TreasureWheelDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TreasureWheelDialog$lotteryDraw$1(TreasureWheelDialog treasureWheelDialog, Continuation<? super TreasureWheelDialog$lotteryDraw$1> continuation) {
        super(2, continuation);
        this.this$0 = treasureWheelDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TreasureWheelDialog$lotteryDraw$1 treasureWheelDialog$lotteryDraw$1 = new TreasureWheelDialog$lotteryDraw$1(this.this$0, continuation);
        treasureWheelDialog$lotteryDraw$1.L$0 = obj;
        return treasureWheelDialog$lotteryDraw$1;
    }

    /* JADX WARNING: type inference failed for: r5v3, types: [kotlin.Unit] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f8 A[Catch:{ all -> 0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0119  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.String r0 = "idempotentKey"
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r14.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0032
            if (r2 == r4) goto L_0x0029
            if (r2 != r3) goto L_0x0021
            java.lang.Object r0 = r14.L$1
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0
            java.lang.Object r1 = r14.L$0
            com.transsion.commercialization.task.wheel.TreasureWheelDialog r1 = (com.transsion.commercialization.task.wheel.TreasureWheelDialog) r1
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x001e }
            goto L_0x00e6
        L_0x001e:
            r15 = move-exception
            goto L_0x0106
        L_0x0021:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0029:
            java.lang.Object r0 = r14.L$0
            com.transsion.commercialization.task.wheel.TreasureWheelDialog r0 = (com.transsion.commercialization.task.wheel.TreasureWheelDialog) r0
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x001e }
            goto L_0x00a3
        L_0x0032:
            kotlin.ResultKt.b(r15)
            java.lang.Object r15 = r14.L$0
            kotlinx.coroutines.n0 r15 = (kotlinx.coroutines.n0) r15
            com.transsion.commercialization.task.wheel.TreasureWheelDialog r15 = r14.this$0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x001e }
            ok.c r2 = ok.c.f62876a     // Catch:{ all -> 0x001e }
            java.lang.String r6 = r15.getClassTag()     // Catch:{ all -> 0x001e }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x001e }
            r7.<init>()     // Catch:{ all -> 0x001e }
            r7.append(r6)     // Catch:{ all -> 0x001e }
            java.lang.String r6 = " --> lotteryDraw() --> 调用服务端抽奖接口"
            r7.append(r6)     // Catch:{ all -> 0x001e }
            java.lang.String r6 = r7.toString()     // Catch:{ all -> 0x001e }
            r2.a(r6)     // Catch:{ all -> 0x001e }
            com.google.gson.JsonObject r2 = new com.google.gson.JsonObject     // Catch:{ all -> 0x001e }
            r2.<init>()     // Catch:{ all -> 0x001e }
            java.lang.String r6 = "activityId"
            com.transsion.bean.lottery.LotteryUserActivityInfoEntity r7 = r15.f53159c     // Catch:{ all -> 0x001e }
            if (r7 == 0) goto L_0x006f
            com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean r7 = r7.getActivity()     // Catch:{ all -> 0x001e }
            if (r7 == 0) goto L_0x006f
            java.lang.String r7 = r7.getId()     // Catch:{ all -> 0x001e }
            goto L_0x0070
        L_0x006f:
            r7 = r5
        L_0x0070:
            r2.addProperty((java.lang.String) r6, (java.lang.String) r7)     // Catch:{ all -> 0x001e }
            r2.addProperty((java.lang.String) r0, (java.lang.String) r0)     // Catch:{ all -> 0x001e }
            okhttp3.RequestBody$Companion r0 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x001e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x001e }
            java.lang.String r6 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r6)     // Catch:{ all -> 0x001e }
            okhttp3.MediaType$Companion r6 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x001e }
            java.lang.String r7 = "application/json"
            okhttp3.MediaType r6 = r6.parse(r7)     // Catch:{ all -> 0x001e }
            okhttp3.RequestBody r9 = r0.create((java.lang.String) r2, (okhttp3.MediaType) r6)     // Catch:{ all -> 0x001e }
            com.transsion.commercialization.task.treasure.b r7 = r15.x0()     // Catch:{ all -> 0x001e }
            r14.L$0 = r15     // Catch:{ all -> 0x001e }
            r14.label = r4     // Catch:{ all -> 0x001e }
            r8 = 0
            r11 = 1
            r12 = 0
            r10 = r14
            java.lang.Object r0 = com.transsion.commercialization.task.treasure.b.a.c(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x001e }
            if (r0 != r1) goto L_0x00a0
            return r1
        L_0x00a0:
            r13 = r0
            r0 = r15
            r15 = r13
        L_0x00a3:
            com.tn.lib.net.bean.BaseDto r15 = (com.tn.lib.net.bean.BaseDto) r15     // Catch:{ all -> 0x001e }
            com.transsion.commercialization.pslink.a r2 = com.transsion.commercialization.pslink.a.f53021a     // Catch:{ all -> 0x001e }
            java.lang.Object r4 = r15.getData()     // Catch:{ all -> 0x001e }
            com.transsion.bean.lottery.LotteryDrawResultEntity r4 = (com.transsion.bean.lottery.LotteryDrawResultEntity) r4     // Catch:{ all -> 0x001e }
            if (r4 == 0) goto L_0x00c0
            com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean r4 = r4.getResult()     // Catch:{ all -> 0x001e }
            if (r4 == 0) goto L_0x00c0
            com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean r4 = r4.getPrice()     // Catch:{ all -> 0x001e }
            if (r4 == 0) goto L_0x00c0
            java.lang.String r4 = r4.getId()     // Catch:{ all -> 0x001e }
            goto L_0x00c1
        L_0x00c0:
            r4 = r5
        L_0x00c1:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x001e }
            r6.<init>()     // Catch:{ all -> 0x001e }
            java.lang.String r7 = "中奖了 --> lotteryDraw = "
            r6.append(r7)     // Catch:{ all -> 0x001e }
            r6.append(r4)     // Catch:{ all -> 0x001e }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x001e }
            r2.b(r4)     // Catch:{ all -> 0x001e }
            r14.L$0 = r0     // Catch:{ all -> 0x001e }
            r14.L$1 = r15     // Catch:{ all -> 0x001e }
            r14.label = r3     // Catch:{ all -> 0x001e }
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r2 = kotlinx.coroutines.u0.a(r2, r14)     // Catch:{ all -> 0x001e }
            if (r2 != r1) goto L_0x00e4
            return r1
        L_0x00e4:
            r1 = r0
            r0 = r15
        L_0x00e6:
            kk.f r15 = r1.f53160d     // Catch:{ all -> 0x001e }
            if (r15 == 0) goto L_0x0101
            com.transsion.commercialization.task.wheel.LuckyWheelView r15 = r15.f62347c     // Catch:{ all -> 0x001e }
            if (r15 == 0) goto L_0x0101
            java.lang.Object r0 = r0.getData()     // Catch:{ all -> 0x001e }
            com.transsion.bean.lottery.LotteryDrawResultEntity r0 = (com.transsion.bean.lottery.LotteryDrawResultEntity) r0     // Catch:{ all -> 0x001e }
            if (r0 == 0) goto L_0x00fc
            com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean r5 = r0.getResult()     // Catch:{ all -> 0x001e }
        L_0x00fc:
            r15.endIndicator(r5)     // Catch:{ all -> 0x001e }
            kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x001e }
        L_0x0101:
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r5)     // Catch:{ all -> 0x001e }
            goto L_0x0110
        L_0x0106:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r15 = kotlin.ResultKt.a(r15)
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r15)
        L_0x0110:
            com.transsion.commercialization.task.wheel.TreasureWheelDialog r0 = r14.this$0
            java.lang.Throwable r15 = kotlin.Result.m4exceptionOrNullimpl(r15)
            if (r15 != 0) goto L_0x0119
            goto L_0x0138
        L_0x0119:
            android.content.Context r15 = r0.getContext()
            if (r15 == 0) goto L_0x012b
            int r1 = com.transsion.wrapperad.R$string.treasure_something_went_wrong_please_retry
            java.lang.String r15 = androidx.core.content.b.getString(r15, r1)
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.blankj.utilcode.util.ToastUtils.s(r15, r1)
        L_0x012b:
            kk.f r15 = r0.f53160d
            if (r15 == 0) goto L_0x0138
            com.transsion.commercialization.task.wheel.LuckyWheelView r15 = r15.f62347c
            if (r15 == 0) goto L_0x0138
            r15.resetIndicator()
        L_0x0138:
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.commercialization.task.wheel.TreasureWheelDialog$lotteryDraw$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TreasureWheelDialog$lotteryDraw$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

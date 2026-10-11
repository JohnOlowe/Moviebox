package com.transsnet.downloader.lottery;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.lottery.LotteryTipView$getLotteryUserInfoEntity$1", f = "LotteryTipView.kt", l = {111}, m = "invokeSuspend")
/* compiled from: source */
final class LotteryTipView$getLotteryUserInfoEntity$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ LotteryTipView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LotteryTipView$getLotteryUserInfoEntity$1(LotteryTipView lotteryTipView, Continuation<? super LotteryTipView$getLotteryUserInfoEntity$1> continuation) {
        super(2, continuation);
        this.this$0 = lotteryTipView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LotteryTipView$getLotteryUserInfoEntity$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            java.lang.Object r0 = r7.L$0
            com.transsnet.downloader.lottery.LotteryTipView r0 = (com.transsnet.downloader.lottery.LotteryTipView) r0
            kotlin.ResultKt.b(r8)
            goto L_0x003b
        L_0x0015:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001d:
            kotlin.ResultKt.b(r8)
            com.transsnet.downloader.lottery.LotteryTipView r8 = r7.this$0
            java.lang.Class<com.transsion.commercializationapi.ITaskCenterApi> r1 = com.transsion.commercializationapi.ITaskCenterApi.class
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.Object r1 = com.therouter.TheRouter.d(r1, r5)
            com.transsion.commercializationapi.ITaskCenterApi r1 = (com.transsion.commercializationapi.ITaskCenterApi) r1
            if (r1 == 0) goto L_0x0041
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r1 = r1.e(r7)
            if (r1 != r0) goto L_0x0039
            return r0
        L_0x0039:
            r0 = r8
            r8 = r1
        L_0x003b:
            com.transsion.bean.lottery.LotteryUserInfoEntity r8 = (com.transsion.bean.lottery.LotteryUserInfoEntity) r8
            r6 = r0
            r0 = r8
            r8 = r6
            goto L_0x0042
        L_0x0041:
            r0 = r3
        L_0x0042:
            r8.f71478a = r0
            com.transsnet.downloader.lottery.LotteryTipView r8 = r7.this$0
            r8.f71479b = r4
            com.transsnet.downloader.lottery.LotteryTipView r8 = r7.this$0
            android.content.Context r8 = r8.getContext()
            if (r8 == 0) goto L_0x00f6
            com.transsnet.downloader.lottery.LotteryTipView r0 = r7.this$0
            com.transsion.bean.lottery.LotteryUserInfoEntity r1 = r0.f71478a
            if (r1 == 0) goto L_0x0065
            java.util.List r1 = r1.getPriceItems()
            if (r1 == 0) goto L_0x0065
            int r1 = r1.size()
            goto L_0x0066
        L_0x0065:
            r1 = r4
        L_0x0066:
            if (r1 <= 0) goto L_0x008c
            int r2 = com.transsnet.downloader.R$string.lottery_unclaimed_rewards
            java.lang.String r8 = androidx.core.content.b.getString(r8, r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r8)
            r2.append(r1)
            java.lang.String r8 = r2.toString()
            py.i1 r2 = r0.f71481d
            android.widget.TextView r2 = r2.f76481d
            r2.setText(r8)
            goto L_0x009b
        L_0x008c:
            py.i1 r2 = r0.f71481d
            android.widget.TextView r2 = r2.f76481d
            int r5 = com.transsnet.downloader.R$string.lottery_win_big_prizes
            java.lang.String r8 = androidx.core.content.b.getString(r8, r5)
            r2.setText(r8)
        L_0x009b:
            com.transsion.bean.lottery.LotteryUserInfoEntity r8 = r0.f71478a
            if (r8 == 0) goto L_0x00ac
            com.transsion.bean.lottery.LotteryUserInfoInfoBean r8 = r8.getInfo()
            if (r8 == 0) goto L_0x00ac
            java.lang.String r8 = r8.getActivityId()
            goto L_0x00ad
        L_0x00ac:
            r8 = r3
        L_0x00ad:
            java.lang.String r2 = "0"
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r2)
            if (r8 == 0) goto L_0x00be
            r0.f71480c = r4
            r8 = 8
            r0.setVisibility(r8)
            goto L_0x00c1
        L_0x00be:
            r0.setVisibility(r4)
        L_0x00c1:
            ok.c r8 = ok.c.f62876a
            java.lang.String r2 = r0.getClassTag()
            com.transsion.bean.lottery.LotteryUserInfoEntity r0 = r0.f71478a
            if (r0 == 0) goto L_0x00d7
            com.transsion.bean.lottery.LotteryUserInfoInfoBean r0 = r0.getInfo()
            if (r0 == 0) goto L_0x00d7
            java.lang.String r3 = r0.getActivityId()
        L_0x00d7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = " --> getLotteryUserInfoEntity() --> size = "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = " --> activityId = "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r8.a(r0)
        L_0x00f6:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.lottery.LotteryTipView$getLotteryUserInfoEntity$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LotteryTipView$getLotteryUserInfoEntity$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.player.longvideo.ui;

import go.a;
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
@DebugMetadata(c = "com.transsion.player.longvideo.ui.LongVodPlayerView$onSaveHistory$1", f = "LongVodPlayerView.kt", l = {3063, 3100}, m = "invokeSuspend")
/* compiled from: source */
final class LongVodPlayerView$onSaveHistory$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $bean;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVodPlayerView$onSaveHistory$1(a aVar, LongVodPlayerView longVodPlayerView, Continuation<? super LongVodPlayerView$onSaveHistory$1> continuation) {
        super(2, continuation);
        this.$bean = aVar;
        this.this$0 = longVodPlayerView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVodPlayerView$onSaveHistory$1(this.$bean, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0182 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r45) {
        /*
            r44 = this;
            r0 = r44
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L_0x0032
            if (r2 == r6) goto L_0x001e
            if (r2 != r3) goto L_0x0016
            kotlin.ResultKt.b(r45)
            goto L_0x0183
        L_0x0016:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x001e:
            java.lang.Object r2 = r0.L$2
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Object r8 = r0.L$1
            go.a r8 = (go.a) r8
            java.lang.Object r9 = r0.L$0
            com.transsion.player.longvideo.ui.LongVodPlayerView r9 = (com.transsion.player.longvideo.ui.LongVodPlayerView) r9
            kotlin.ResultKt.b(r45)
            r10 = r45
        L_0x002f:
            r35 = r2
            goto L_0x008c
        L_0x0032:
            kotlin.ResultKt.b(r45)
            go.a r8 = r0.$bean
            if (r8 == 0) goto L_0x01a3
            com.transsion.player.longvideo.ui.LongVodPlayerView r9 = r0.this$0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r10 = r8.a()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L_0x004a:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x0060
            java.lang.Object r11 = r10.next()
            com.transsion.moviedetailapi.bean.DubsInfo r11 = (com.transsion.moviedetailapi.bean.DubsInfo) r11
            java.lang.String r11 = r11.getSubjectId()
            if (r11 == 0) goto L_0x004a
            r2.add(r11)
            goto L_0x004a
        L_0x0060:
            boolean r10 = r2.isEmpty()
            if (r10 == 0) goto L_0x006d
            java.lang.String r10 = r8.o()
            r2.add(r10)
        L_0x006d:
            com.transsion.baselib.db.video.VideoDetailPlayDao r10 = r9.getVideoDetailPlayDao()
            java.lang.String r11 = r8.o()
            int r12 = r8.l()
            int r13 = r8.e()
            r0.L$0 = r9
            r0.L$1 = r8
            r0.L$2 = r2
            r0.label = r6
            java.lang.Object r10 = r10.l(r11, r12, r13, r0)
            if (r10 != r1) goto L_0x002f
            return r1
        L_0x008c:
            com.transsion.baselib.db.video.VideoDetailPlayBean r10 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r10
            if (r10 == 0) goto L_0x0097
            boolean r2 = r10.getRewardPlayed()
            r38 = r2
            goto L_0x0099
        L_0x0097:
            r38 = r7
        L_0x0099:
            if (r10 == 0) goto L_0x00a2
            boolean r2 = r10.getRewardFree()
            r40 = r2
            goto L_0x00a4
        L_0x00a2:
            r40 = r7
        L_0x00a4:
            if (r10 == 0) goto L_0x00ab
            boolean r2 = r10.getRewardUnlock()
            goto L_0x00ac
        L_0x00ab:
            r2 = r7
        L_0x00ac:
            r9.A0 = r2
            go.c r2 = r9.L
            if (r2 == 0) goto L_0x01a3
            java.lang.String r12 = r8.o()
            java.lang.String r13 = r2.c()
            int r14 = r8.e()
            int r15 = r8.l()
            long r16 = r9.f57159s
            long r18 = r9.f57157r
            int r11 = r8.n()
            long r4 = (long) r11
            java.lang.String r20 = r8.p()
            java.lang.String r21 = r2.h()
            long r22 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = r8.c()
            java.lang.String r25 = r8.s()
            java.lang.String r27 = r8.b()
            java.lang.Integer r28 = r8.r()
            boolean r29 = r8.g()
            com.transsion.baselib.utils.PlayMode r11 = com.transsion.baselib.utils.PlayMode.STREAM
            java.lang.String r30 = r11.getValue()
            if (r10 == 0) goto L_0x0105
            java.lang.Long r11 = r10.getLastAdStartTimeStamp()
            if (r11 == 0) goto L_0x0105
            long r31 = r11.longValue()
            goto L_0x0107
        L_0x0105:
            r31 = 0
        L_0x0107:
            if (r10 == 0) goto L_0x0114
            java.lang.Long r11 = r10.getLastAdEndTimeStamp()
            if (r11 == 0) goto L_0x0114
            long r33 = r11.longValue()
            goto L_0x0116
        L_0x0114:
            r33 = 0
        L_0x0116:
            boolean r39 = r9.A0
            java.lang.String r11 = r8.q()
            r6 = 0
            if (r11 == 0) goto L_0x012f
            int r11 = r11.length()
            if (r11 != 0) goto L_0x0128
            goto L_0x012f
        L_0x0128:
            java.lang.String r8 = r8.q()
        L_0x012c:
            r41 = r8
            goto L_0x0138
        L_0x012f:
            if (r10 == 0) goto L_0x0136
            java.lang.String r8 = r10.getOps()
            goto L_0x012c
        L_0x0136:
            r41 = r6
        L_0x0138:
            com.transsion.baselib.db.video.VideoDetailPlayBean r8 = new com.transsion.baselib.db.video.VideoDetailPlayBean
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.e(r18)
            java.lang.Long r26 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            java.lang.Long r36 = kotlin.coroutines.jvm.internal.Boxing.e(r31)
            java.lang.Long r37 = kotlin.coroutines.jvm.internal.Boxing.e(r33)
            r42 = 525312(0x80400, float:7.36119E-40)
            r43 = 0
            r24 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r11 = r8
            r18 = r20
            r19 = r2
            r20 = r25
            r25 = r10
            r11.<init>(r12, r13, r14, r15, r16, r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r35, r36, r37, r38, r39, r40, r41, r42, r43)
            java.lang.String r2 = r9.f57163u
            if (r2 == 0) goto L_0x0170
            java.lang.String r2 = r9.f57163u
            r8.setSubtitleSelectId(r2)
        L_0x0170:
            com.transsion.baselib.db.video.VideoDetailPlayDao r2 = r9.getVideoDetailPlayDao()
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r2 = r2.p(r8, r0)
            if (r2 != r1) goto L_0x0183
            return r1
        L_0x0183:
            my.e r1 = new my.e
            r2 = 1
            r1.<init>(r2, r7)
            com.transsnet.flow.event.AppScopeVMlProvider r2 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r3 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r2 = r2.getApplicationScopeViewModel(r3)
            com.transsnet.flow.event.FlowEventBus r2 = (com.transsnet.flow.event.FlowEventBus) r2
            java.lang.Class<my.e> r3 = my.e.class
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r4 = 0
            r2.postEvent(r3, r1, r4)
        L_0x01a3:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.ui.LongVodPlayerView$onSaveHistory$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LongVodPlayerView$onSaveHistory$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

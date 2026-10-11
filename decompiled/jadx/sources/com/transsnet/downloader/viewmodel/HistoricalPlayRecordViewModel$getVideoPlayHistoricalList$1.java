package com.transsnet.downloader.viewmodel;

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
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1", f = "HistoricalPlayRecordViewModel.kt", l = {111, 113, 172, 174}, m = "invokeSuspend")
/* compiled from: source */
final class HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefreshAll;
    final /* synthetic */ boolean $isWhole;
    Object L$0;
    int label;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1(boolean z10, HistoricalPlayRecordViewModel historicalPlayRecordViewModel, boolean z11, Continuation<? super HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1> continuation) {
        super(2, continuation);
        this.$isRefreshAll = z10;
        this.this$0 = historicalPlayRecordViewModel;
        this.$isWhole = z11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1(this.$isRefreshAll, this.this$0, this.$isWhole, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0176  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L_0x0049
            if (r2 == r7) goto L_0x003f
            if (r2 == r5) goto L_0x0035
            if (r2 == r4) goto L_0x002a
            if (r2 != r3) goto L_0x0022
            java.lang.Object r1 = r0.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.b(r22)
            r3 = r22
            goto L_0x0121
        L_0x0022:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x002a:
            java.lang.Object r1 = r0.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.b(r22)
            r3 = r22
            goto L_0x0100
        L_0x0035:
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r22)
            r5 = r22
            goto L_0x008c
        L_0x003f:
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.b(r22)
            r5 = r22
            goto L_0x006c
        L_0x0049:
            kotlin.ResultKt.b(r22)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r8 = r0.$isRefreshAll
            if (r8 == 0) goto L_0x006f
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r5 = r0.this$0
            com.transsion.baselib.db.video.VideoDetailPlayDao r5 = r5.V()
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r8 = r0.this$0
            int r8 = r8.M()
            r0.L$0 = r2
            r0.label = r7
            java.lang.Object r5 = r5.d(r6, r8, r0)
            if (r5 != r1) goto L_0x006c
            return r1
        L_0x006c:
            java.util.List r5 = (java.util.List) r5
            goto L_0x008e
        L_0x006f:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r8 = r0.this$0
            com.transsion.baselib.db.video.VideoDetailPlayDao r8 = r8.V()
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r9 = r0.this$0
            int r9 = r9.M()
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r10 = r0.this$0
            int r10 = r10.f72036o
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r5 = r8.d(r9, r10, r0)
            if (r5 != r1) goto L_0x008c
            return r1
        L_0x008c:
            java.util.List r5 = (java.util.List) r5
        L_0x008e:
            if (r5 == 0) goto L_0x00e4
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x0096:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x00e4
            java.lang.Object r8 = r5.next()
            r17 = r8
            com.transsion.baselib.db.video.VideoDetailPlayBean r17 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r17
            java.lang.Integer r8 = r17.getSubjectType()
            if (r8 != 0) goto L_0x00ab
            goto L_0x00b4
        L_0x00ab:
            int r8 = r8.intValue()
            r9 = 6
            if (r8 != r9) goto L_0x00b4
            r10 = r9
            goto L_0x00b6
        L_0x00b4:
            r8 = 7
            r10 = r8
        L_0x00b6:
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r8 = new com.transsnet.downloader.bean.HistoricalPlayRecordBean
            long r11 = r17.getTimeStamp()
            java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.e(r11)
            long r12 = r17.getTimeStamp()
            java.lang.String r12 = com.transsion.baseui.util.TimeUtilKt.m(r12)
            com.transsnet.downloader.viewmodel.a0 r9 = com.transsnet.downloader.viewmodel.a0.f72043a
            long r13 = r17.getTimeStamp()
            java.lang.String r13 = r9.z(r13)
            r19 = 320(0x140, float:4.48E-43)
            r20 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r9 = r8
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r2.add(r8)
            goto L_0x0096
        L_0x00e4:
            boolean r5 = r0.$isRefreshAll
            if (r5 == 0) goto L_0x0103
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r3 = r0.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r3 = r3.U()
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r5 = r0.this$0
            int r5 = r5.M()
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r3 = r3.d(r6, r5, r0)
            if (r3 != r1) goto L_0x00ff
            return r1
        L_0x00ff:
            r1 = r2
        L_0x0100:
            java.util.List r3 = (java.util.List) r3
            goto L_0x0123
        L_0x0103:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r4 = r0.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r4 = r4.U()
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r5 = r0.this$0
            int r5 = r5.M()
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r8 = r0.this$0
            int r8 = r8.f72036o
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r3 = r4.d(r5, r8, r0)
            if (r3 != r1) goto L_0x0120
            return r1
        L_0x0120:
            r1 = r2
        L_0x0121:
            java.util.List r3 = (java.util.List) r3
        L_0x0123:
            if (r3 == 0) goto L_0x0167
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r2 = r3.iterator()
        L_0x012b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0167
            java.lang.Object r3 = r2.next()
            r17 = r3
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r17 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r17
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r3 = new com.transsnet.downloader.bean.HistoricalPlayRecordBean
            long r4 = r17.getTimeStamp()
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            long r4 = r17.getTimeStamp()
            java.lang.String r11 = com.transsion.baseui.util.TimeUtilKt.m(r4)
            com.transsnet.downloader.viewmodel.a0 r4 = com.transsnet.downloader.viewmodel.a0.f72043a
            long r8 = r17.getTimeStamp()
            java.lang.String r12 = r4.z(r8)
            r18 = 192(0xc0, float:2.69E-43)
            r19 = 0
            r9 = 7
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r8 = r3
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.add(r3)
            goto L_0x012b
        L_0x0167:
            boolean r2 = r0.$isRefreshAll
            if (r2 == 0) goto L_0x0170
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r2 = r0.this$0
            r2.i0(r6)
        L_0x0170:
            int r2 = r1.size()
            if (r2 <= r7) goto L_0x017e
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1$invokeSuspend$$inlined$sortByDescending$1 r2 = new com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1$invokeSuspend$$inlined$sortByDescending$1
            r2.<init>()
            kotlin.collections.CollectionsKt.A(r1, r2)
        L_0x017e:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r2 = r0.this$0
            int r3 = r2.M()
            int r4 = r1.size()
            int r3 = r3 + r4
            r2.i0(r3)
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r2 = r0.this$0
            boolean r3 = r0.$isWhole
            java.util.List r1 = r2.z(r1, r3)
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r2 = r0.this$0
            androidx.lifecycle.b0 r2 = r2.I()
            r2.n(r1)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

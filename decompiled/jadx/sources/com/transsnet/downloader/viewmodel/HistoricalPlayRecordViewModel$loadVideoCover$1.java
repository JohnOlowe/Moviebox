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
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$loadVideoCover$1", f = "HistoricalPlayRecordViewModel.kt", l = {265, 269, 276}, m = "invokeSuspend")
/* compiled from: source */
final class HistoricalPlayRecordViewModel$loadVideoCover$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HistoricalPlayRecordViewModel$loadVideoCover$1(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, Continuation<? super HistoricalPlayRecordViewModel$loadVideoCover$1> continuation) {
        super(2, continuation);
        this.this$0 = historicalPlayRecordViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoricalPlayRecordViewModel$loadVideoCover$1(this.this$0, continuation);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0072 A[Catch:{ all -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c2 A[Catch:{ all -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00e6 A[Catch:{ all -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0105 A[Catch:{ all -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0116 A[Catch:{ all -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x011b A[Catch:{ all -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0152 A[Catch:{ all -> 0x002b }, LOOP:1: B:46:0x00f7->B:67:0x0152, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x015a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0126 A[EDGE_INSN: B:80:0x0126->B:59:0x0126 ?: BREAK  , SYNTHETIC] */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r7 = r18
            r0 = 1
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r9 = 0
            r10 = 3
            r11 = 2
            if (r1 == 0) goto L_0x005b
            if (r1 == r0) goto L_0x0047
            if (r1 == r11) goto L_0x0036
            if (r1 != r10) goto L_0x002e
            int r1 = r7.I$0
            java.lang.Object r2 = r7.L$3
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r7.L$2
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            java.lang.Object r4 = r7.L$1
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r7.L$0
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r5 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel) r5
            kotlin.ResultKt.b(r19)     // Catch:{ all -> 0x002b }
            goto L_0x014c
        L_0x002b:
            r0 = move-exception
            goto L_0x0161
        L_0x002e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0036:
            java.lang.Object r1 = r7.L$2
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.Object r2 = r7.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r7.L$0
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r3 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel) r3
            kotlin.ResultKt.b(r19)     // Catch:{ all -> 0x002b }
            goto L_0x00da
        L_0x0047:
            java.lang.Object r1 = r7.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r7.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r7.L$0
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r3 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel) r3
            kotlin.ResultKt.b(r19)     // Catch:{ all -> 0x002b }
            r14 = r1
            r1 = r19
            goto L_0x00be
        L_0x005b:
            kotlin.ResultKt.b(r19)
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r1 = r7.this$0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x002b }
            java.util.concurrent.CopyOnWriteArrayList r2 = r1.d()     // Catch:{ all -> 0x002b }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x002b }
            r12 = r1
            r13 = r2
        L_0x006c:
            boolean r1 = r13.hasNext()     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x015a
            java.lang.Object r1 = r13.next()     // Catch:{ all -> 0x002b }
            com.transsnet.downloader.viewmodel.j0 r1 = (com.transsnet.downloader.viewmodel.j0) r1     // Catch:{ all -> 0x002b }
            com.transsnet.downloader.viewmodel.a0 r2 = com.transsnet.downloader.viewmodel.a0.f72043a     // Catch:{ all -> 0x002b }
            kotlin.jvm.internal.Intrinsics.e(r1)     // Catch:{ all -> 0x002b }
            android.graphics.Bitmap r3 = r2.m(r1)     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x006c
            java.lang.String r4 = r1.e()     // Catch:{ all -> 0x002b }
            java.lang.String r5 = ""
            if (r4 != 0) goto L_0x008c
            r4 = r5
        L_0x008c:
            java.lang.String r4 = r2.k(r4)     // Catch:{ all -> 0x002b }
            java.lang.String r14 = r2.w(r4, r3)     // Catch:{ all -> 0x002b }
            com.transsnet.downloader.manager.DownloadEsHelper$a r2 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m     // Catch:{ all -> 0x002b }
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r2.a()     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r1.e()     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x00a1
            goto L_0x00a2
        L_0x00a1:
            r5 = r1
        L_0x00a2:
            r7.L$0 = r12     // Catch:{ all -> 0x002b }
            r7.L$1 = r13     // Catch:{ all -> 0x002b }
            r7.L$2 = r14     // Catch:{ all -> 0x002b }
            r7.L$3 = r9     // Catch:{ all -> 0x002b }
            r7.label = r0     // Catch:{ all -> 0x002b }
            r3 = 0
            r6 = 2
            r15 = 0
            r1 = r2
            r2 = r5
            r4 = r18
            r5 = r6
            r6 = r15
            java.lang.Object r1 = com.transsnet.downloader.manager.DownloadEsHelper.F(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x002b }
            if (r1 != r8) goto L_0x00bc
            return r8
        L_0x00bc:
            r3 = r12
            r2 = r13
        L_0x00be:
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x0156
            r1.setCover(r14)     // Catch:{ all -> 0x002b }
            com.transsnet.downloader.manager.DownloadEsHelper$a r4 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m     // Catch:{ all -> 0x002b }
            com.transsnet.downloader.manager.DownloadEsHelper r4 = r4.a()     // Catch:{ all -> 0x002b }
            r7.L$0 = r3     // Catch:{ all -> 0x002b }
            r7.L$1 = r2     // Catch:{ all -> 0x002b }
            r7.L$2 = r1     // Catch:{ all -> 0x002b }
            r7.label = r11     // Catch:{ all -> 0x002b }
            java.lang.Object r4 = r4.b0(r1, r7)     // Catch:{ all -> 0x002b }
            if (r4 != r8) goto L_0x00da
            return r8
        L_0x00da:
            androidx.lifecycle.b0 r4 = r3.J()     // Catch:{ all -> 0x002b }
            java.lang.Object r4 = r4.f()     // Catch:{ all -> 0x002b }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x002b }
            if (r4 == 0) goto L_0x0156
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch:{ all -> 0x002b }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x002b }
            r5 = 0
            r16 = r3
            r3 = r1
            r1 = r16
            r17 = r4
            r4 = r2
            r2 = r17
        L_0x00f7:
            boolean r6 = r2.hasNext()     // Catch:{ all -> 0x002b }
            if (r6 == 0) goto L_0x0154
            java.lang.Object r6 = r2.next()     // Catch:{ all -> 0x002b }
            int r12 = r5 + 1
            if (r5 >= 0) goto L_0x0108
            kotlin.collections.CollectionsKt.u()     // Catch:{ all -> 0x002b }
        L_0x0108:
            com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity r6 = (com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity) r6     // Catch:{ all -> 0x002b }
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r13 = r6.getHistorical()     // Catch:{ all -> 0x002b }
            if (r13 == 0) goto L_0x011b
            com.transsion.baselib.db.download.DownloadBean r13 = r13.getVideo()     // Catch:{ all -> 0x002b }
            if (r13 == 0) goto L_0x011b
            java.lang.String r13 = r13.getPath()     // Catch:{ all -> 0x002b }
            goto L_0x011c
        L_0x011b:
            r13 = r9
        L_0x011c:
            java.lang.String r14 = r3.getPath()     // Catch:{ all -> 0x002b }
            boolean r13 = android.text.TextUtils.equals(r13, r14)     // Catch:{ all -> 0x002b }
            if (r13 == 0) goto L_0x0152
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r6 = r6.getHistorical()     // Catch:{ all -> 0x002b }
            if (r6 == 0) goto L_0x012f
            r6.setVideo(r3)     // Catch:{ all -> 0x002b }
        L_0x012f:
            kotlinx.coroutines.flow.y0 r6 = r1.P()     // Catch:{ all -> 0x002b }
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.d(r5)     // Catch:{ all -> 0x002b }
            r7.L$0 = r1     // Catch:{ all -> 0x002b }
            r7.L$1 = r4     // Catch:{ all -> 0x002b }
            r7.L$2 = r3     // Catch:{ all -> 0x002b }
            r7.L$3 = r2     // Catch:{ all -> 0x002b }
            r7.I$0 = r12     // Catch:{ all -> 0x002b }
            r7.label = r10     // Catch:{ all -> 0x002b }
            java.lang.Object r5 = r6.emit(r5, r7)     // Catch:{ all -> 0x002b }
            if (r5 != r8) goto L_0x014a
            return r8
        L_0x014a:
            r5 = r1
            r1 = r12
        L_0x014c:
            r16 = r5
            r5 = r1
            r1 = r16
            goto L_0x00f7
        L_0x0152:
            r5 = r12
            goto L_0x00f7
        L_0x0154:
            r3 = r1
            r2 = r4
        L_0x0156:
            r13 = r2
            r12 = r3
            goto L_0x006c
        L_0x015a:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002b }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x002b }
            goto L_0x016b
        L_0x0161:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x016b:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x0172
            goto L_0x0188
        L_0x0172:
            com.transsnet.downloader.viewmodel.a0 r1 = com.transsnet.downloader.viewmodel.a0.f72043a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "loadVideoCover --> it = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.t(r0)
        L_0x0188:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$loadVideoCover$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HistoricalPlayRecordViewModel$loadVideoCover$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsnet.downloader.popup;

import android.content.Context;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import my.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.popup.PopupManager$handleTransferFile$1", f = "PopupManager.kt", l = {403, 479}, m = "invokeSuspend")
/* compiled from: source */
final class PopupManager$handleTransferFile$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $checkTransferFailed;
    final /* synthetic */ Context $context;
    final /* synthetic */ b $info;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ Function2<Boolean, Integer, Unit> $resultCallback;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PopupManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PopupManager$handleTransferFile$1(PopupManager popupManager, boolean z10, Context context, b bVar, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, Function2<? super Boolean, ? super Integer, Unit> function2, Continuation<? super PopupManager$handleTransferFile$1> continuation) {
        super(2, continuation);
        this.this$0 = popupManager;
        this.$checkTransferFailed = z10;
        this.$context = context;
        this.$info = bVar;
        this.$loadingDialog = downloadReDetectorSaveDialog;
        this.$resultCallback = function2;
    }

    /* access modifiers changed from: private */
    public static final Unit i(Map map, DownloadBean downloadBean, Ref.LongRef longRef, Ref.LongRef longRef2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, long j11, long j12) {
        map.put(downloadBean, Long.valueOf(j11));
        long j13 = 0;
        for (Number longValue : map.values()) {
            j13 += longValue.longValue();
        }
        longRef.element = j13;
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new PopupManager$handleTransferFile$1$2$2(longRef, longRef2, downloadReDetectorSaveDialog, (Continuation<? super PopupManager$handleTransferFile$1$2$2>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j(Ref.LongRef longRef, Ref.LongRef longRef2, PopupManager popupManager, b bVar, Function2 function2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean z10, boolean z11) {
        if (z11) {
            long j11 = longRef.element;
            long j12 = longRef2.element;
            if (j11 >= j12 || Math.abs(j11 - j12) < OSSConstants.MIN_PART_SIZE_LIMIT) {
                popupManager.f71516b.setRootPath(bVar.b());
                popupManager.f71516b.setRootPathType(bVar.e());
                DownloadRefreshEvent downloadRefreshEvent = new DownloadRefreshEvent("", "", false, false, 12, (DefaultConstructorMarker) null);
                String name = DownloadRefreshEvent.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadRefreshEvent, 0);
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new PopupManager$handleTransferFile$1$3$1(popupManager, bVar, function2, downloadReDetectorSaveDialog, z10, (Continuation<? super PopupManager$handleTransferFile$1$3$1>) null), 3, (Object) null);
                return Unit.f74408a;
            }
        }
        if (!z11) {
            t1 unused2 = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new PopupManager$handleTransferFile$1$3$2(function2, bVar, downloadReDetectorSaveDialog, z10, (Continuation<? super PopupManager$handleTransferFile$1$3$2>) null), 3, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, PopupManager popupManager, long j11, long j12) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new PopupManager$handleTransferFile$1$4$1(downloadReDetectorSaveDialog, j11, popupManager, j12, (Continuation<? super PopupManager$handleTransferFile$1$4$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l(PopupManager popupManager, Function2 function2, b bVar, boolean z10, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean z11) {
        DownloadRefreshEvent downloadRefreshEvent = new DownloadRefreshEvent(popupManager.f71516b.getSubjectId(), popupManager.f71516b.getResourceId(), false, false, 12, (DefaultConstructorMarker) null);
        String name = DownloadRefreshEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadRefreshEvent, 0);
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new PopupManager$handleTransferFile$1$5$1(function2, z11, bVar, popupManager, z10, downloadReDetectorSaveDialog, (Continuation<? super PopupManager$handleTransferFile$1$5$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopupManager$handleTransferFile$1(this.this$0, this.$checkTransferFailed, this.$context, this.$info, this.$loadingDialog, this.$resultCallback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0141  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            r26 = this;
            r12 = r26
            java.lang.Object r13 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r12.label
            r1 = 2
            java.lang.String r14 = "resource_save"
            r15 = 1
            if (r0 == 0) goto L_0x0038
            if (r0 == r15) goto L_0x001f
            if (r0 != r1) goto L_0x0017
            kotlin.ResultKt.b(r27)
            goto L_0x0301
        L_0x0017:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x001f:
            java.lang.Object r0 = r12.L$3
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r1 = r12.L$2
            kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
            java.lang.Object r2 = r12.L$1
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r3 = r12.L$0
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref.LongRef) r3
            kotlin.ResultKt.b(r27)
            r11 = r0
            r10 = r1
            r9 = r2
            r8 = r3
            goto L_0x013b
        L_0x0038:
            kotlin.ResultKt.b(r27)
            com.transsnet.downloader.popup.PopupManager r0 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f71516b
            int r0 = r0.getStatus()
            java.lang.String r2 = ", subjectId = "
            r3 = 10
            if (r0 != r3) goto L_0x021d
            lg.a$a r0 = lg.a.f27369a
            com.transsnet.downloader.popup.PopupManager r1 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r1 = r1.f71516b
            java.lang.String r1 = r1.getName()
            com.transsnet.downloader.popup.PopupManager r4 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r4 = r4.f71516b
            java.lang.String r4 = r4.getSubjectId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "剧集转存操作, name = "
            r5.append(r6)
            r5.append(r1)
            r5.append(r2)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            r0.c(r14, r1, r15)
            kotlin.jvm.internal.Ref$LongRef r0 = new kotlin.jvm.internal.Ref$LongRef
            r0.<init>()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef
            r2.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            boolean r5 = r12.$checkTransferFailed
            r6 = 0
            if (r5 == 0) goto L_0x00d2
            com.transsnet.downloader.popup.PopupManager r5 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r5 = r5.f71516b
            java.util.List r5 = r5.getSeriesList()
            java.util.Iterator r5 = r5.iterator()
        L_0x00a3:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x010f
            java.lang.Object r8 = r5.next()
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            int r9 = r8.getStatus()
            if (r9 >= r3) goto L_0x00a3
            boolean r9 = r8.isTransferFailed()
            if (r9 == 0) goto L_0x00a3
            r4.add(r8)
            long r9 = r0.element
            java.lang.Long r8 = r8.getSize()
            if (r8 == 0) goto L_0x00cb
            long r16 = r8.longValue()
            goto L_0x00cd
        L_0x00cb:
            r16 = r6
        L_0x00cd:
            long r9 = r9 + r16
            r0.element = r9
            goto L_0x00a3
        L_0x00d2:
            com.transsnet.downloader.popup.PopupManager r5 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r5 = r5.f71516b
            java.util.List r5 = r5.getSeriesList()
            java.util.Iterator r5 = r5.iterator()
        L_0x00e0:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x010f
            java.lang.Object r8 = r5.next()
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            int r9 = r8.getStatus()
            if (r9 >= r3) goto L_0x00e0
            boolean r9 = r8.isFileExist()
            if (r9 == 0) goto L_0x00e0
            r4.add(r8)
            long r9 = r0.element
            java.lang.Long r8 = r8.getSize()
            if (r8 == 0) goto L_0x0108
            long r16 = r8.longValue()
            goto L_0x010a
        L_0x0108:
            r16 = r6
        L_0x010a:
            long r9 = r9 + r16
            r0.element = r9
            goto L_0x00e0
        L_0x010f:
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L_0x0133
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()
            kotlinx.coroutines.n0 r1 = kotlinx.coroutines.o0.a(r0)
            com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$1 r4 = new com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$1
            com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog r0 = r12.$loadingDialog
            com.transsnet.downloader.popup.PopupManager r2 = r12.this$0
            boolean r3 = r12.$checkTransferFailed
            r5 = 0
            r4.<init>(r0, r2, r3, r5)
            r5 = 3
            r6 = 0
            r2 = 0
            r3 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0133:
            java.util.Iterator r3 = r4.iterator()
            r8 = r0
            r9 = r1
            r10 = r2
            r11 = r3
        L_0x013b:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x0301
            java.lang.Object r0 = r11.next()
            r7 = r0
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            lg.a$a r0 = lg.a.f27369a
            int r1 = r7.getEpse()
            boolean r2 = r7.isTransferFailed()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "save video, epse = "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = ",isTransferFailed = "
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            r0.c(r14, r1, r15)
            boolean r0 = r7.isTransferFailed()
            if (r0 == 0) goto L_0x017d
            lj.b$a r0 = lj.b.f62524a
            java.lang.String r0 = r0.e()
        L_0x017a:
            r16 = r0
            goto L_0x0194
        L_0x017d:
            java.lang.String r0 = r7.getRootPath()
            if (r0 != 0) goto L_0x018c
            lj.b$a r0 = lj.b.f62524a
            java.lang.String r0 = r0.e()
            r7.setRootPath(r0)
        L_0x018c:
            java.lang.String r0 = r7.getRootPath()
            kotlin.jvm.internal.Intrinsics.e(r0)
            goto L_0x017a
        L_0x0194:
            com.transsnet.downloader.util.DownloadUtil r17 = com.transsnet.downloader.util.DownloadUtil.f2283a
            android.content.Context r6 = r12.$context
            boolean r0 = r7.isTransferFailed()
            if (r0 == 0) goto L_0x01a1
            r18 = r15
            goto L_0x01a7
        L_0x01a1:
            int r0 = r7.getRootPathType()
            r18 = r0
        L_0x01a7:
            my.b r0 = r12.$info
            java.lang.String r19 = r0.b()
            my.b r0 = r12.$info
            int r20 = r0.e()
            com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog r5 = r12.$loadingDialog
            com.transsnet.downloader.popup.m r21 = new com.transsnet.downloader.popup.m
            r0 = r21
            r1 = r9
            r2 = r7
            r3 = r10
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            com.transsnet.downloader.popup.PopupManager r3 = r12.this$0
            my.b r4 = r12.$info
            kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.Integer, kotlin.Unit> r5 = r12.$resultCallback
            com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog r2 = r12.$loadingDialog
            boolean r1 = r12.$checkTransferFailed
            com.transsnet.downloader.popup.n r22 = new com.transsnet.downloader.popup.n
            r0 = r22
            r23 = r1
            r1 = r10
            r24 = r2
            r2 = r8
            r25 = r6
            r6 = r24
            r24 = r7
            r7 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            boolean r7 = r12.$checkTransferFailed
            r12.L$0 = r8
            r12.L$1 = r9
            r12.L$2 = r10
            r12.L$3 = r11
            r12.label = r15
            r2 = 0
            r0 = r17
            r1 = r25
            r3 = r24
            r4 = r16
            r5 = r18
            r6 = r19
            r16 = r7
            r7 = r20
            r17 = r8
            r8 = r21
            r18 = r9
            r9 = r22
            r19 = r10
            r10 = r16
            r16 = r11
            r11 = r26
            java.lang.Object r0 = r0.J(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r13) goto L_0x0213
            return r13
        L_0x0213:
            r11 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            goto L_0x013b
        L_0x021d:
            lg.a$a r0 = lg.a.f27369a
            com.transsnet.downloader.popup.PopupManager r3 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r3 = r3.f71516b
            java.lang.String r3 = r3.getName()
            com.transsnet.downloader.popup.PopupManager r4 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r4 = r4.f71516b
            java.lang.String r4 = r4.getSubjectId()
            com.transsnet.downloader.popup.PopupManager r5 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r5 = r5.f71516b
            java.lang.String r5 = r5.getResourceId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "单资源转存操作, name = "
            r6.append(r7)
            r6.append(r3)
            r6.append(r2)
            r6.append(r4)
            java.lang.String r2 = ",resourceId = "
            r6.append(r2)
            r6.append(r5)
            java.lang.String r2 = r6.toString()
            r0.c(r14, r2, r15)
            com.transsnet.downloader.popup.PopupManager r0 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f71516b
            boolean r0 = r0.isTransferFailed()
            if (r0 == 0) goto L_0x0273
            lj.b$a r0 = lj.b.f62524a
            java.lang.String r0 = r0.e()
        L_0x0271:
            r4 = r0
            goto L_0x029c
        L_0x0273:
            com.transsnet.downloader.popup.PopupManager r0 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f71516b
            java.lang.String r0 = r0.getRootPath()
            if (r0 != 0) goto L_0x028e
            com.transsnet.downloader.popup.PopupManager r0 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f71516b
            lj.b$a r2 = lj.b.f62524a
            java.lang.String r2 = r2.e()
            r0.setRootPath(r2)
        L_0x028e:
            com.transsnet.downloader.popup.PopupManager r0 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f71516b
            java.lang.String r0 = r0.getRootPath()
            kotlin.jvm.internal.Intrinsics.e(r0)
            goto L_0x0271
        L_0x029c:
            com.transsnet.downloader.popup.PopupManager r0 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f71516b
            boolean r0 = r0.isTransferFailed()
            if (r0 == 0) goto L_0x02aa
            r5 = r15
            goto L_0x02b5
        L_0x02aa:
            com.transsnet.downloader.popup.PopupManager r0 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f71516b
            int r0 = r0.getRootPathType()
            r5 = r0
        L_0x02b5:
            com.transsnet.downloader.util.DownloadUtil r0 = com.transsnet.downloader.util.DownloadUtil.f2283a
            android.content.Context r2 = r12.$context
            com.transsnet.downloader.popup.PopupManager r3 = r12.this$0
            com.transsion.baselib.db.download.DownloadBean r3 = r3.f71516b
            my.b r6 = r12.$info
            java.lang.String r6 = r6.b()
            my.b r7 = r12.$info
            int r7 = r7.e()
            com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog r8 = r12.$loadingDialog
            com.transsnet.downloader.popup.PopupManager r9 = r12.this$0
            com.transsnet.downloader.popup.o r10 = new com.transsnet.downloader.popup.o
            r10.<init>(r8, r9)
            com.transsnet.downloader.popup.PopupManager r15 = r12.this$0
            kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.Integer, kotlin.Unit> r8 = r12.$resultCallback
            my.b r9 = r12.$info
            boolean r11 = r12.$checkTransferFailed
            com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog r14 = r12.$loadingDialog
            com.transsnet.downloader.popup.p r20 = new com.transsnet.downloader.popup.p
            r19 = r14
            r14 = r20
            r16 = r8
            r17 = r9
            r18 = r11
            r14.<init>(r15, r16, r17, r18, r19)
            boolean r11 = r12.$checkTransferFailed
            r12.label = r1
            r8 = 0
            r1 = r2
            r2 = r8
            r8 = r10
            r9 = r20
            r10 = r11
            r11 = r26
            java.lang.Object r0 = r0.J(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r13) goto L_0x0301
            return r13
        L_0x0301:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.popup.PopupManager$handleTransferFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PopupManager$handleTransferFile$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

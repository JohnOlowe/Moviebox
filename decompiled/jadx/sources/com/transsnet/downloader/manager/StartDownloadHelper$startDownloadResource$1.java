package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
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
@DebugMetadata(c = "com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1", f = "StartDownloadHelper.kt", l = {98}, m = "invokeSuspend")
/* compiled from: source */
final class StartDownloadHelper$startDownloadResource$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DownloadBean> $beanList;
    int label;
    final /* synthetic */ StartDownloadHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StartDownloadHelper$startDownloadResource$1(List<? extends DownloadBean> list, StartDownloadHelper startDownloadHelper, Continuation<? super StartDownloadHelper$startDownloadResource$1> continuation) {
        super(2, continuation);
        this.$beanList = list;
        this.this$0 = startDownloadHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StartDownloadHelper$startDownloadResource$1(this.$beanList, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0145, code lost:
        if (kotlin.text.StringsKt.c0(r3, "http", false, 2, (java.lang.Object) null) == true) goto L_0x01a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            r26 = this;
            r0 = r26
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x001a
            if (r2 != r3) goto L_0x0012
            kotlin.ResultKt.b(r27)
            goto L_0x01f5
        L_0x0012:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x001a:
            kotlin.ResultKt.b(r27)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List<com.transsion.baselib.db.download.DownloadBean> r5 = r0.$beanList
            r6 = 0
            if (r5 == 0) goto L_0x01ce
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r3
            if (r5 != r3) goto L_0x01ce
            java.util.List<com.transsion.baselib.db.download.DownloadBean> r5 = r0.$beanList
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            com.transsnet.downloader.manager.StartDownloadHelper r7 = r0.this$0
            java.util.Iterator r5 = r5.iterator()
        L_0x003f:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x01ce
            java.lang.Object r8 = r5.next()
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            int r9 = r8.getSubtitleStarted()
            java.lang.String r10 = ", subjectId = "
            if (r9 != r3) goto L_0x0084
            lg.a$a r11 = lg.a.f27369a
            java.lang.String r12 = r7.f71486a
            java.lang.String r9 = r8.getName()
            java.lang.String r13 = r8.getSubjectId()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "onStartDownload，is started, do not try again, name =  "
            r14.append(r15)
            r14.append(r9)
            r14.append(r10)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r15 = 4
            r16 = 0
            r14 = 0
            lg.a.C0299a.v(r11, r12, r13, r14, r15, r16)
            r8.setStartRequested(r3)
            goto L_0x01cb
        L_0x0084:
            boolean r9 = r8.isUGCVideo()
            java.lang.String r11 = ", resourceId = "
            if (r9 == 0) goto L_0x0129
            java.lang.String r9 = r8.getUgcVideoId()
            if (r9 == 0) goto L_0x0105
            int r9 = r9.length()
            if (r9 != 0) goto L_0x0099
            goto L_0x0105
        L_0x0099:
            java.lang.String r9 = r8.getResourceId()
            if (r9 == 0) goto L_0x0105
            int r9 = r9.length()
            if (r9 != 0) goto L_0x00a6
            goto L_0x0105
        L_0x00a6:
            com.transsnet.downloader.manager.UGCStartDownloadBean r9 = new com.transsnet.downloader.manager.UGCStartDownloadBean
            java.lang.String r10 = r8.getUgcVideoId()
            java.lang.String r12 = r8.getResourceId()
            java.lang.String r13 = r8.getSubtitleIdType()
            r9.<init>(r10, r12, r13)
            r2.add(r9)
            r8.setStartRequested(r3)
            lg.a$a r14 = lg.a.f27369a
            java.lang.String r15 = r7.f71486a
            java.lang.String r9 = r8.getName()
            java.lang.String r10 = r8.getUgcVideoId()
            java.lang.String r12 = r8.getResourceId()
            java.lang.String r8 = r8.getSubtitleIdType()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r3 = "onStartDownload UGC, name = "
            r13.append(r3)
            r13.append(r9)
            java.lang.String r3 = ", ugcVideoId = "
            r13.append(r3)
            r13.append(r10)
            r13.append(r11)
            r13.append(r12)
            java.lang.String r3 = ", idType = "
            r13.append(r3)
            r13.append(r8)
            java.lang.String r16 = r13.toString()
            r18 = 4
            r19 = 0
            r17 = 0
            lg.a.C0299a.f(r14, r15, r16, r17, r18, r19)
            goto L_0x01cb
        L_0x0105:
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r9 = r7.f71486a
            java.lang.String r8 = r8.getName()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "onStartDownload fail， has no ugcVideoId or resourceId, name = "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            r12 = 4
            r13 = 0
            r11 = 0
            r8 = r3
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            goto L_0x01cb
        L_0x0129:
            java.lang.String r3 = r8.getResourceId()
            if (r3 == 0) goto L_0x01a9
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0136
            goto L_0x01a9
        L_0x0136:
            java.lang.String r3 = r8.getResourceId()
            if (r3 == 0) goto L_0x0148
            r9 = 0
            r12 = 2
            java.lang.String r13 = "http"
            boolean r3 = kotlin.text.StringsKt.c0(r3, r13, r9, r12, r6)
            r9 = 1
            if (r3 != r9) goto L_0x0149
            goto L_0x01a9
        L_0x0148:
            r9 = 1
        L_0x0149:
            com.transsnet.downloader.bean.StartlDownloadBean r3 = new com.transsnet.downloader.bean.StartlDownloadBean
            java.lang.String r12 = r8.getSubjectId()
            java.lang.String r13 = r8.getResourceId()
            int r14 = r8.getEpse()
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.d(r14)
            r3.<init>(r12, r13, r14)
            r4.add(r3)
            r8.setStartRequested(r9)
            lg.a$a r20 = lg.a.f27369a
            java.lang.String r21 = r7.f71486a
            java.lang.String r3 = r8.getName()
            java.lang.String r9 = r8.getSubjectId()
            java.lang.String r12 = r8.getResourceId()
            int r8 = r8.getEpse()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "onStartDownload, name = "
            r13.append(r14)
            r13.append(r3)
            r13.append(r10)
            r13.append(r9)
            r13.append(r11)
            r13.append(r12)
            java.lang.String r3 = ", episode = "
            r13.append(r3)
            r13.append(r8)
            java.lang.String r22 = r13.toString()
            r24 = 4
            r25 = 0
            r23 = 0
            lg.a.C0299a.f(r20, r21, r22, r23, r24, r25)
            goto L_0x01cb
        L_0x01a9:
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r9 = r7.f71486a
            java.lang.String r8 = r8.getName()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "onStartDownload fail， has no resourceId, name = "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            r12 = 4
            r13 = 0
            r11 = 0
            r8 = r3
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
        L_0x01cb:
            r3 = 1
            goto L_0x003f
        L_0x01ce:
            com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$2 r3 = new com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$2
            com.transsnet.downloader.manager.StartDownloadHelper r5 = r0.this$0
            r3.<init>(r2, r5, r4, r6)
            kotlinx.coroutines.flow.b r2 = kotlinx.coroutines.flow.d.s(r3)
            com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$3 r3 = new com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$3
            com.transsnet.downloader.manager.StartDownloadHelper r4 = r0.this$0
            r3.<init>(r4, r6)
            kotlinx.coroutines.flow.b r2 = kotlinx.coroutines.flow.d.f(r2, r3)
            com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$4 r3 = new com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$4
            java.util.List<com.transsion.baselib.db.download.DownloadBean> r4 = r0.$beanList
            r3.<init>(r4)
            r4 = 1
            r0.label = r4
            java.lang.Object r2 = r2.a(r3, r0)
            if (r2 != r1) goto L_0x01f5
            return r1
        L_0x01f5:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((StartDownloadHelper$startDownloadResource$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

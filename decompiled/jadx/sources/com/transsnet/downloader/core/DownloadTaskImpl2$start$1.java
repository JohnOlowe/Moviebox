package com.transsnet.downloader.core;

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
@DebugMetadata(c = "com.transsnet.downloader.core.DownloadTaskImpl2$start$1", f = "DownloadTaskImpl2.kt", l = {107, 114, 134}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadTaskImpl2$start$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ DownloadTaskImpl2 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTaskImpl2$start$1(DownloadTaskImpl2 downloadTaskImpl2, Continuation<? super DownloadTaskImpl2$start$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadTaskImpl2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadTaskImpl2$start$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x010f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r13.label
            r2 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x0031
            if (r1 == r6) goto L_0x0029
            if (r1 == r5) goto L_0x0020
            if (r1 != r4) goto L_0x0018
            kotlin.ResultKt.b(r14)
            goto L_0x017c
        L_0x0018:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0020:
            java.lang.Object r1 = r13.L$0
            com.transsnet.downloader.core.DownloadTaskImpl2 r1 = (com.transsnet.downloader.core.DownloadTaskImpl2) r1
            kotlin.ResultKt.b(r14)
            goto L_0x009c
        L_0x0029:
            java.lang.Object r1 = r13.L$0
            com.transsnet.downloader.core.DownloadTaskImpl2 r1 = (com.transsnet.downloader.core.DownloadTaskImpl2) r1
            kotlin.ResultKt.b(r14)
            goto L_0x0051
        L_0x0031:
            kotlin.ResultKt.b(r14)
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r14 = r14.f70681c
            java.lang.String r14 = r14.getResourceId()
            if (r14 == 0) goto L_0x00b0
            com.transsnet.downloader.core.DownloadTaskImpl2 r1 = r13.this$0
            lj.n0 r7 = r1.t()
            r13.L$0 = r1
            r13.label = r6
            java.lang.Object r14 = r7.c(r14, r13)
            if (r14 != r0) goto L_0x0051
            return r0
        L_0x0051:
            java.util.List r14 = (java.util.List) r14
            if (r14 == 0) goto L_0x00b0
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Collection r14 = (java.util.Collection) r14
            r11.addAll(r14)
            com.transsion.baselib.db.download.DownloadBean r14 = r1.f70681c
            java.lang.Long r14 = r14.getSize()
            if (r14 == 0) goto L_0x006e
            long r7 = r14.longValue()
            goto L_0x006f
        L_0x006e:
            r7 = r2
        L_0x006f:
            long r9 = r1.f70684f
            long r7 = r7 / r9
            r9 = 1
            long r7 = r7 + r9
            int r14 = r11.size()
            boolean r9 = r11.isEmpty()
            if (r9 != 0) goto L_0x009f
            long r9 = (long) r14
            int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r14 <= 0) goto L_0x009f
            com.transsnet.downloader.core.task.DownloadTaskUtil r7 = com.transsnet.downloader.core.task.DownloadTaskUtil.f70712a
            long r8 = r1.f70684f
            com.transsion.baselib.db.download.DownloadBean r10 = r1.f70681c
            r13.L$0 = r1
            r13.label = r5
            r12 = r13
            java.lang.Object r14 = r7.d(r8, r10, r11, r12)
            if (r14 != r0) goto L_0x009c
            return r0
        L_0x009c:
            r11 = r14
            java.util.List r11 = (java.util.List) r11
        L_0x009f:
            com.transsion.baselib.db.download.DownloadBean r14 = r1.f70681c
            java.util.List r14 = r14.getDownloadRanges()
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r14 = r14.addAll(r11)
            kotlin.coroutines.jvm.internal.Boxing.a(r14)
        L_0x00b0:
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r14 = r14.f70681c
            java.util.List r14 = r14.getDownloadRanges()
            java.util.Collection r14 = (java.util.Collection) r14
            boolean r14 = r14.isEmpty()
            java.lang.String r1 = "download"
            if (r14 != 0) goto L_0x010f
            lg.a$a r14 = lg.a.f27369a
            com.transsnet.downloader.core.DownloadTaskImpl2 r0 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f70681c
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "DownloadTask2 has task, name = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r14.p(r1, r0, r6)
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            com.transsnet.downloader.core.task.c r14 = r14.f70683e
            if (r14 == 0) goto L_0x00fa
            com.transsnet.downloader.core.DownloadTaskImpl2 r0 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f70681c
            r1 = 0
            r14.c(r0, r1)
        L_0x00fa:
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            r14.u()
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            com.transsnet.downloader.core.c r14 = r14.f70679a
            com.transsnet.downloader.core.DownloadTaskImpl2 r0 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r0 = r0.f70681c
            r14.a(r0)
            goto L_0x017c
        L_0x010f:
            lg.a$a r14 = lg.a.f27369a
            com.transsnet.downloader.core.DownloadTaskImpl2 r5 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r5 = r5.f70681c
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "DownloadTask2 stat new task, name = "
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r14.c(r1, r5, r6)
            com.transsnet.downloader.core.task.DownloadTaskUtil r14 = com.transsnet.downloader.core.task.DownloadTaskUtil.f70712a
            com.transsnet.downloader.core.DownloadTaskImpl2 r1 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r1 = r1.f70681c
            r14.e(r1)
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r14 = r14.f70681c
            long r7 = r14.getDownloadHeaderSize()
            int r14 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r14 > 0) goto L_0x015d
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r14 = r14.f70681c
            com.transsnet.downloader.util.DownloadUtil r1 = com.transsnet.downloader.util.DownloadUtil.f2283a
            com.transsnet.downloader.core.DownloadTaskImpl2 r2 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r2 = r2.f70681c
            long r1 = r1.o(r2)
            r14.setDownloadHeaderSize(r1)
        L_0x015d:
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            com.transsnet.downloader.core.task.c r14 = r14.f70683e
            if (r14 == 0) goto L_0x016e
            com.transsnet.downloader.core.DownloadTaskImpl2 r1 = r13.this$0
            com.transsion.baselib.db.download.DownloadBean r1 = r1.f70681c
            r14.c(r1, r6)
        L_0x016e:
            com.transsnet.downloader.core.DownloadTaskImpl2 r14 = r13.this$0
            r1 = 0
            r13.L$0 = r1
            r13.label = r4
            java.lang.Object r14 = r14.s(r13)
            if (r14 != r0) goto L_0x017c
            return r0
        L_0x017c:
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl2$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadTaskImpl2$start$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

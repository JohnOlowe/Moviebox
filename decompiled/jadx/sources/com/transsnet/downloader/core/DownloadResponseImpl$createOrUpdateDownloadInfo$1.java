package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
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
@DebugMetadata(c = "com.transsnet.downloader.core.DownloadResponseImpl$createOrUpdateDownloadInfo$1", f = "DownloadResponseImpl.kt", l = {183, 184, 190, 198, 209}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadResponseImpl$createOrUpdateDownloadInfo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $downloadInfo;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadResponseImpl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadResponseImpl$createOrUpdateDownloadInfo$1(DownloadBean downloadBean, DownloadResponseImpl downloadResponseImpl, Continuation<? super DownloadResponseImpl$createOrUpdateDownloadInfo$1> continuation) {
        super(2, continuation);
        this.$downloadInfo = downloadBean;
        this.this$0 = downloadResponseImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadResponseImpl$createOrUpdateDownloadInfo$1(this.$downloadInfo, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x010b A[Catch:{ all -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0196 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r14.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L_0x0043
            if (r1 == r7) goto L_0x003f
            if (r1 == r5) goto L_0x003a
            if (r1 == r4) goto L_0x002a
            if (r1 == r3) goto L_0x0025
            if (r1 != r2) goto L_0x001d
            kotlin.ResultKt.b(r15)
            goto L_0x0197
        L_0x001d:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0025:
            kotlin.ResultKt.b(r15)
            goto L_0x0163
        L_0x002a:
            java.lang.Object r1 = r14.L$1
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r5 = r14.L$0
            com.transsnet.downloader.core.DownloadResponseImpl r5 = (com.transsnet.downloader.core.DownloadResponseImpl) r5
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x0037 }
            goto L_0x0105
        L_0x0037:
            r15 = move-exception
            goto L_0x0122
        L_0x003a:
            kotlin.ResultKt.b(r15)
            goto L_0x00c2
        L_0x003f:
            kotlin.ResultKt.b(r15)
            goto L_0x009f
        L_0x0043:
            kotlin.ResultKt.b(r15)
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            int r15 = r15.getStatus()
            r1 = 7
            if (r15 != r1) goto L_0x0052
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        L_0x0052:
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            int r15 = r15.getStatus()
            r1 = 6
            if (r15 != r1) goto L_0x008e
            nh.m r15 = nh.m.f34545a
            boolean r15 = r15.e()
            if (r15 == 0) goto L_0x008e
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            int r1 = r15.getDownloadErrorCount()
            int r1 = r1 + r7
            r15.setDownloadErrorCount(r1)
            lg.a$a r8 = lg.a.f27369a
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            int r15 = r15.getDownloadErrorCount()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r9 = "download error , save error count = "
            r1.append(r9)
            r1.append(r15)
            java.lang.String r10 = r1.toString()
            r12 = 4
            r13 = 0
            java.lang.String r9 = "DownloadImp-ResponseImpl"
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
        L_0x008e:
            com.transsnet.downloader.manager.DownloadEsHelper$a r15 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r15 = r15.a()
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$downloadInfo
            r14.label = r7
            java.lang.Object r15 = r15.T(r1, r14)
            if (r15 != r0) goto L_0x009f
            return r0
        L_0x009f:
            com.transsnet.downloader.manager.DownloadEsHelper$a r15 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r15 = r15.a()
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$downloadInfo
            java.lang.String r1 = r1.getResourceId()
            if (r1 != 0) goto L_0x00b3
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$downloadInfo
            java.lang.String r1 = r1.getUrl()
        L_0x00b3:
            com.transsion.baselib.db.download.DownloadBean r8 = r14.$downloadInfo
            int r8 = r8.getStatus()
            r14.label = r5
            java.lang.Object r15 = r15.f0(r1, r8, r14)
            if (r15 != r0) goto L_0x00c2
            return r0
        L_0x00c2:
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            java.util.List r15 = r15.getDownloadRanges()
            java.util.Collection r15 = (java.util.Collection) r15
            boolean r15 = r15.isEmpty()
            if (r15 != 0) goto L_0x013a
            lg.a$a r8 = lg.a.f27369a
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            java.util.List r15 = r15.getDownloadRanges()
            int r15 = r15.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "Response, insert ranges, size = "
            r1.append(r5)
            r1.append(r15)
            java.lang.String r10 = r1.toString()
            r12 = 4
            r13 = 0
            java.lang.String r9 = "DownloadImp-ResponseImpl"
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo     // Catch:{ all -> 0x0037 }
            java.util.List r15 = r15.getDownloadRanges()     // Catch:{ all -> 0x0037 }
            java.lang.Iterable r15 = (java.lang.Iterable) r15     // Catch:{ all -> 0x0037 }
            com.transsnet.downloader.core.DownloadResponseImpl r1 = r14.this$0     // Catch:{ all -> 0x0037 }
            java.util.Iterator r15 = r15.iterator()     // Catch:{ all -> 0x0037 }
            r5 = r1
            r1 = r15
        L_0x0105:
            boolean r15 = r1.hasNext()     // Catch:{ all -> 0x0037 }
            if (r15 == 0) goto L_0x013a
            java.lang.Object r15 = r1.next()     // Catch:{ all -> 0x0037 }
            com.transsion.baselib.db.download.DownloadRange r15 = (com.transsion.baselib.db.download.DownloadRange) r15     // Catch:{ all -> 0x0037 }
            lj.n0 r8 = r5.i()     // Catch:{ all -> 0x0037 }
            r14.L$0 = r5     // Catch:{ all -> 0x0037 }
            r14.L$1 = r1     // Catch:{ all -> 0x0037 }
            r14.label = r4     // Catch:{ all -> 0x0037 }
            java.lang.Object r15 = r8.d(r15, r14)     // Catch:{ all -> 0x0037 }
            if (r15 != r0) goto L_0x0105
            return r0
        L_0x0122:
            lg.a$a r1 = lg.a.f27369a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "createOrUpdateDownloadInfo, insert ranges error:"
            r4.append(r5)
            r4.append(r15)
            java.lang.String r15 = r4.toString()
            java.lang.String r4 = "DownloadImp-ResponseImpl"
            r1.c(r4, r15, r7)
        L_0x013a:
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            boolean r15 = r15.isCompleted()
            if (r15 == 0) goto L_0x0186
            com.transsnet.downloader.core.DownloadResponseImpl r15 = r14.this$0
            lj.n0 r15 = r15.i()
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$downloadInfo
            java.lang.String r1 = r1.getResourceId()
            if (r1 != 0) goto L_0x0156
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$downloadInfo
            java.lang.String r1 = r1.getUrl()
        L_0x0156:
            r14.L$0 = r6
            r14.L$1 = r6
            r14.label = r3
            java.lang.Object r15 = r15.b(r1, r14)
            if (r15 != r0) goto L_0x0163
            return r0
        L_0x0163:
            com.transsion.baselib.db.download.DownloadBean r15 = r14.$downloadInfo
            java.lang.String r15 = r15.getCover()
            if (r15 == 0) goto L_0x0186
            r1 = 1123024896(0x42f00000, float:120.0)
            int r1 = com.blankj.utilcode.util.a0.a(r1)
            ej.f$a r3 = ej.f.f61182a
            r12 = 4
            r13 = 0
            r10 = 0
            r11 = 1
            r7 = r3
            r8 = r15
            r9 = r1
            java.lang.String r8 = ej.f.a.e(r7, r8, r9, r10, r11, r12, r13)
            r12 = 8
            r11 = 0
            r9 = r15
            r10 = r1
            ej.f.a.j(r7, r8, r9, r10, r11, r12, r13)
        L_0x0186:
            com.transsnet.downloader.core.DownloadResponseImpl r15 = r14.this$0
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$downloadInfo
            r14.L$0 = r6
            r14.L$1 = r6
            r14.label = r2
            java.lang.Object r15 = r15.m(r1, r14)
            if (r15 != r0) goto L_0x0197
            return r0
        L_0x0197:
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadResponseImpl$createOrUpdateDownloadInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadResponseImpl$createOrUpdateDownloadInfo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

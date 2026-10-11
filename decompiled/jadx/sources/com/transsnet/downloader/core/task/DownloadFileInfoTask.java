package com.transsnet.downloader.core.task;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class DownloadFileInfoTask {
    private final void c(DownloadBean downloadBean, long j11) {
        if (j11 > 0) {
            a.C0299a aVar = a.f27369a;
            Long size = downloadBean.getSize();
            aVar.c("download", "-------try_update_download_size, net size = " + size + ", real size = " + j11, true);
            Long size2 = downloadBean.getSize();
            if (size2 == null || size2.longValue() != j11) {
                Long size3 = downloadBean.getSize();
                aVar.c("download", "-------update_download_size, net size = " + size3 + ", real size = " + j11, true);
                downloadBean.setSize(Long.valueOf(j11));
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(com.transsion.baselib.db.download.DownloadBean r13, com.transsnet.downloader.core.task.a r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.transsnet.downloader.core.task.DownloadFileInfoTask$checkWithOkhttp$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.transsnet.downloader.core.task.DownloadFileInfoTask$checkWithOkhttp$1 r0 = (com.transsnet.downloader.core.task.DownloadFileInfoTask$checkWithOkhttp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.core.task.DownloadFileInfoTask$checkWithOkhttp$1 r0 = new com.transsnet.downloader.core.task.DownloadFileInfoTask$checkWithOkhttp$1
            r0.<init>(r12, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r5) goto L_0x003c
            if (r2 == r4) goto L_0x003c
            if (r2 == r3) goto L_0x0033
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0033:
            java.lang.Object r13 = r0.L$0
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            kotlin.ResultKt.b(r15)
            goto L_0x00d9
        L_0x003c:
            kotlin.ResultKt.b(r15)
            goto L_0x00c5
        L_0x0041:
            kotlin.ResultKt.b(r15)
            r6 = 0
            r15 = 0
            r2 = 0
            com.transsnet.downloader.core.b$a r8 = com.transsnet.downloader.core.b.f70696c     // Catch:{ all -> 0x0089 }
            com.transsnet.downloader.core.b r8 = r8.a()     // Catch:{ all -> 0x0089 }
            okhttp3.OkHttpClient r8 = r8.c()     // Catch:{ all -> 0x0089 }
            okhttp3.Request$Builder r9 = new okhttp3.Request$Builder     // Catch:{ all -> 0x0089 }
            r9.<init>()     // Catch:{ all -> 0x0089 }
            java.lang.String r10 = r13.getUrl()     // Catch:{ all -> 0x0089 }
            r9.url((java.lang.String) r10)     // Catch:{ all -> 0x0089 }
            java.lang.String r10 = "Range"
            java.lang.String r11 = "bytes=0-"
            r9.addHeader(r10, r11)     // Catch:{ all -> 0x0089 }
            okhttp3.Request r9 = r9.build()     // Catch:{ all -> 0x0089 }
            okhttp3.Call r2 = r8.newCall(r9)     // Catch:{ all -> 0x0089 }
            okhttp3.Response r8 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r2)     // Catch:{ all -> 0x0089 }
            int r9 = r8.code()     // Catch:{ all -> 0x0089 }
            r10 = 200(0xc8, float:2.8E-43)
            if (r9 == r10) goto L_0x007e
            r10 = 206(0xce, float:2.89E-43)
            if (r9 == r10) goto L_0x007e
            goto L_0x0091
        L_0x007e:
            okhttp3.ResponseBody r8 = r8.body()     // Catch:{ all -> 0x0089 }
            if (r8 == 0) goto L_0x008b
            long r8 = r8.contentLength()     // Catch:{ all -> 0x0089 }
            goto L_0x008c
        L_0x0089:
            r13 = move-exception
            goto L_0x009f
        L_0x008b:
            r8 = r6
        L_0x008c:
            r12.c(r13, r8)     // Catch:{ all -> 0x0089 }
            r15 = r5
            r6 = r8
        L_0x0091:
            if (r2 == 0) goto L_0x0096
            r2.cancel()
        L_0x0096:
            r0.label = r5
            java.lang.Object r13 = r14.a(r15, r6, r0)
            if (r13 != r1) goto L_0x00c5
            return r1
        L_0x009f:
            lg.a$a r8 = lg.a.f27369a     // Catch:{ all -> 0x00c8 }
            java.lang.String r9 = "download"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c8 }
            r10.<init>()     // Catch:{ all -> 0x00c8 }
            java.lang.String r11 = "DownloadFileInfoTask --> checkWithOkhttp --> e = "
            r10.append(r11)     // Catch:{ all -> 0x00c8 }
            r10.append(r13)     // Catch:{ all -> 0x00c8 }
            java.lang.String r13 = r10.toString()     // Catch:{ all -> 0x00c8 }
            r8.i(r9, r13, r5)     // Catch:{ all -> 0x00c8 }
            if (r2 == 0) goto L_0x00bc
            r2.cancel()
        L_0x00bc:
            r0.label = r4
            java.lang.Object r13 = r14.a(r15, r6, r0)
            if (r13 != r1) goto L_0x00c5
            return r1
        L_0x00c5:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        L_0x00c8:
            r13 = move-exception
            if (r2 == 0) goto L_0x00ce
            r2.cancel()
        L_0x00ce:
            r0.L$0 = r13
            r0.label = r3
            java.lang.Object r14 = r14.a(r15, r6, r0)
            if (r14 != r1) goto L_0x00d9
            return r1
        L_0x00d9:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.task.DownloadFileInfoTask.d(com.transsion.baselib.db.download.DownloadBean, com.transsnet.downloader.core.task.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(DownloadBean downloadBean, a aVar) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(aVar, "callback");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadFileInfoTask$checkFileInfo$1(this, downloadBean, aVar, (Continuation<? super DownloadFileInfoTask$checkFileInfo$1>) null), 3, (Object) null);
    }
}

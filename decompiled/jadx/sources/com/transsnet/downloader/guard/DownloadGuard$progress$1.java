package com.transsnet.downloader.guard;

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
@DebugMetadata(c = "com.transsnet.downloader.guard.DownloadGuard$progress$1", f = "DownloadGuard.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadGuard$progress$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $downloadInfo;
    final /* synthetic */ int $nofId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadGuard$progress$1(DownloadBean downloadBean, int i11, Continuation<? super DownloadGuard$progress$1> continuation) {
        super(2, continuation);
        this.$downloadInfo = downloadBean;
        this.$nofId = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadGuard$progress$1(this.$downloadInfo, this.$nofId, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r7 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        r0 = lg.a.f27369a;
        lg.a.C0299a.f(r0, "notify", "DownloadGuard {" + r7 + "}", false, 4, (java.lang.Object) null);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x002c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r6.label
            if (r0 != 0) goto L_0x0053
            kotlin.ResultKt.b(r7)
            com.transsnet.downloader.guard.DownloadGuard r7 = com.transsnet.downloader.guard.DownloadGuard.f71449a     // Catch:{ all -> 0x002c }
            com.transsion.baselib.db.download.DownloadBean r0 = r6.$downloadInfo     // Catch:{ all -> 0x002c }
            androidx.core.app.NotificationCompat$m r7 = r7.j(r0)     // Catch:{ all -> 0x002c }
            if (r7 == 0) goto L_0x0019
            android.app.Notification r7 = r7.c()     // Catch:{ all -> 0x002c }
            goto L_0x001a
        L_0x0019:
            r7 = 0
        L_0x001a:
            if (r7 == 0) goto L_0x0050
            int r0 = r6.$nofId     // Catch:{ all -> 0x002c }
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x002c }
            androidx.core.app.t r1 = androidx.core.app.t.d(r1)     // Catch:{ all -> 0x002c }
            r1.f(r0, r7)     // Catch:{ all -> 0x002c }
            kotlin.Unit r7 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002c }
            goto L_0x0050
        L_0x002c:
            kotlin.Unit r7 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002f }
            goto L_0x0050
        L_0x002f:
            r7 = move-exception
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "DownloadGuard {"
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = "}"
            r1.append(r7)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "notify"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
        L_0x0050:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        L_0x0053:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.guard.DownloadGuard$progress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadGuard$progress$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

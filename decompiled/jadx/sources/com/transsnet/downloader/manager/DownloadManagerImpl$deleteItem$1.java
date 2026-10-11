package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.manager.DownloadManagerImpl$deleteItem$1", f = "DownloadManagerImpl.kt", l = {1449, 1454, 1465, 1470, 1472}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerImpl$deleteItem$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ DownloadBean $downloadInfo;
    Object L$0;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$deleteItem$1(DownloadBean downloadBean, DownloadManagerImpl downloadManagerImpl, Function1<? super Boolean, Unit> function1, Continuation<? super DownloadManagerImpl$deleteItem$1> continuation) {
        super(2, continuation);
        this.$downloadInfo = downloadBean;
        this.this$0 = downloadManagerImpl;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerImpl$deleteItem$1(this.$downloadInfo, this.this$0, this.$callback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0105 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r9.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x003b
            if (r1 == r6) goto L_0x0037
            if (r1 == r5) goto L_0x002e
            if (r1 == r4) goto L_0x0029
            if (r1 == r3) goto L_0x0024
            if (r1 != r2) goto L_0x001c
            kotlin.ResultKt.b(r10)
            goto L_0x0124
        L_0x001c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0024:
            kotlin.ResultKt.b(r10)
            goto L_0x0106
        L_0x0029:
            kotlin.ResultKt.b(r10)
            goto L_0x00e7
        L_0x002e:
            java.lang.Object r1 = r9.L$0
            kotlin.Unit r1 = (kotlin.Unit) r1
            kotlin.ResultKt.b(r10)
            goto L_0x00b9
        L_0x0037:
            kotlin.ResultKt.b(r10)
            goto L_0x0098
        L_0x003b:
            kotlin.ResultKt.b(r10)
            com.transsion.baselib.db.download.DownloadBean r10 = r9.$downloadInfo
            int r1 = r10.getStatus()
            r10.setPreStatus(r1)
            com.transsion.baselib.db.download.DownloadBean r10 = r9.$downloadInfo
            r1 = 7
            r10.setStatus(r1)
            com.transsnet.downloader.manager.DownloadManagerImpl r10 = r9.this$0
            java.util.Set r10 = r10.f2227r
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            com.transsion.baselib.db.download.DownloadBean r1 = r9.$downloadInfo
            java.util.Iterator r10 = r10.iterator()
        L_0x005b:
            boolean r7 = r10.hasNext()
            if (r7 == 0) goto L_0x006f
            java.lang.Object r7 = r10.next()
            lj.s0 r7 = (lj.s0) r7
            java.lang.String r8 = r1.getSubtitleResId()
            r7.a(r8)
            goto L_0x005b
        L_0x006f:
            com.transsnet.downloader.manager.DownloadEsHelper$a r10 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r10 = r10.a()
            com.transsion.baselib.db.download.DownloadBean r1 = r9.$downloadInfo
            java.lang.String r1 = r1.getResourceId()
            if (r1 != 0) goto L_0x0083
            com.transsion.baselib.db.download.DownloadBean r1 = r9.$downloadInfo
            java.lang.String r1 = r1.getUrl()
        L_0x0083:
            com.transsion.baselib.db.download.DownloadBean r7 = r9.$downloadInfo
            java.lang.String r7 = r7.getUgcVideoId()
            com.transsion.baselib.db.download.DownloadBean r8 = r9.$downloadInfo
            java.lang.String r8 = r8.getPostId()
            r9.label = r6
            java.lang.Object r10 = r10.l(r1, r7, r8, r9)
            if (r10 != r0) goto L_0x0098
            return r0
        L_0x0098:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            com.transsnet.downloader.manager.DownloadManagerImpl r10 = r9.this$0
            lj.n0 r10 = r10.r0()
            com.transsion.baselib.db.download.DownloadBean r7 = r9.$downloadInfo
            java.lang.String r7 = r7.getResourceId()
            if (r7 != 0) goto L_0x00ae
            com.transsion.baselib.db.download.DownloadBean r7 = r9.$downloadInfo
            java.lang.String r7 = r7.getUrl()
        L_0x00ae:
            r9.L$0 = r1
            r9.label = r5
            java.lang.Object r10 = r10.b(r7, r9)
            if (r10 != r0) goto L_0x00b9
            return r0
        L_0x00b9:
            lg.a$a r10 = lg.a.f27369a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "get deleteItem success "
            r7.append(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            r7 = 0
            r8 = 0
            lg.a.C0299a.g(r10, r1, r7, r5, r8)
            kotlinx.coroutines.a2 r10 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.manager.DownloadManagerImpl$deleteItem$1$2 r1 = new com.transsnet.downloader.manager.DownloadManagerImpl$deleteItem$1$2
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r5 = r9.$callback
            r1.<init>(r5, r8)
            r9.L$0 = r8
            r9.label = r4
            java.lang.Object r10 = kotlinx.coroutines.i.g(r10, r1, r9)
            if (r10 != r0) goto L_0x00e7
            return r0
        L_0x00e7:
            com.transsion.baselib.db.download.DownloadBean r10 = r9.$downloadInfo
            int r10 = r10.getType()
            if (r10 != r6) goto L_0x0124
            com.transsnet.downloader.manager.DownloadManagerImpl r10 = r9.this$0
            jj.a r10 = r10.m0()
            if (r10 == 0) goto L_0x0124
            com.transsion.baselib.db.download.DownloadBean r1 = r9.$downloadInfo
            java.lang.String r1 = r1.getUrl()
            r9.label = r3
            java.lang.Object r10 = r10.c(r1, r9)
            if (r10 != r0) goto L_0x0106
            return r0
        L_0x0106:
            com.transsion.baselib.db.audio.AudioBean r10 = (com.transsion.baselib.db.audio.AudioBean) r10
            if (r10 == 0) goto L_0x0124
            com.transsnet.downloader.manager.DownloadManagerImpl r1 = r9.this$0
            r3 = 0
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r3)
            r10.setReadProcess(r3)
            jj.a r1 = r1.m0()
            if (r1 == 0) goto L_0x0124
            r9.label = r2
            java.lang.Object r10 = r1.b(r10, r9)
            if (r10 != r0) goto L_0x0124
            return r0
        L_0x0124:
            com.transsnet.downloader.DownloadManagerApi$a r10 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r0 = r10.a()
            com.transsion.baselib.db.download.DownloadBean r10 = r9.$downloadInfo
            java.lang.String r1 = r10.getSubjectId()
            com.transsion.baselib.db.download.DownloadBean r10 = r9.$downloadInfo
            java.lang.String r2 = r10.getResourceId()
            com.transsion.baselib.db.download.DownloadBean r10 = r9.$downloadInfo
            boolean r3 = r10.isSeries()
            com.transsion.baselib.db.download.DownloadBean r10 = r9.$downloadInfo
            boolean r5 = r10.isMultiresolution()
            r6 = 8
            r7 = 0
            r4 = 0
            com.transsnet.downloader.DownloadManagerApi.B0(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadManagerImpl$deleteItem$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadManagerImpl$deleteItem$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

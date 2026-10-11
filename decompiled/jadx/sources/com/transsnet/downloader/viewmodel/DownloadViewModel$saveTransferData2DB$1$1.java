package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.DownloadViewModel$saveTransferData2DB$1$1", f = "DownloadViewModel.kt", l = {151, 152, 153}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadViewModel$saveTransferData2DB$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ DownloadBean $this_apply;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadViewModel$saveTransferData2DB$1$1(DownloadBean downloadBean, Function0<Unit> function0, Continuation<? super DownloadViewModel$saveTransferData2DB$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = downloadBean;
        this.$callback = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadViewModel$saveTransferData2DB$1$1(this.$this_apply, this.$callback, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0076 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0025
            if (r1 == r4) goto L_0x0021
            if (r1 == r3) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            kotlin.ResultKt.b(r8)
            goto L_0x0077
        L_0x0015:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001d:
            kotlin.ResultKt.b(r8)
            goto L_0x0062
        L_0x0021:
            kotlin.ResultKt.b(r8)
            goto L_0x0057
        L_0x0025:
            kotlin.ResultKt.b(r8)
            lg.a$a r8 = lg.a.f27369a
            com.transsion.baselib.db.download.DownloadBean r1 = r7.$this_apply
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "1--保存到数据库, data:"
            r5.append(r6)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.String r5 = "Transfer_d"
            r8.p(r5, r1, r4)
            com.transsnet.downloader.manager.DownloadEsHelper$a r8 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r8 = r8.a()
            com.transsion.baselib.db.download.DownloadBean r1 = r7.$this_apply
            r7.label = r4
            java.lang.Object r8 = r8.T(r1, r7)
            if (r8 != r0) goto L_0x0057
            return r0
        L_0x0057:
            r7.label = r3
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r8 = kotlinx.coroutines.u0.a(r3, r7)
            if (r8 != r0) goto L_0x0062
            return r0
        L_0x0062:
            kotlinx.coroutines.a2 r8 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.viewmodel.DownloadViewModel$saveTransferData2DB$1$1$1 r1 = new com.transsnet.downloader.viewmodel.DownloadViewModel$saveTransferData2DB$1$1$1
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r7.$callback
            r4 = 0
            r1.<init>(r3, r4)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.i.g(r8, r1, r7)
            if (r8 != r0) goto L_0x0077
            return r0
        L_0x0077:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.DownloadViewModel$saveTransferData2DB$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadViewModel$saveTransferData2DB$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$deleteItem$1", f = "UGCTransferReceivedFragment.kt", l = {151, 152, 153}, m = "invokeSuspend")
/* compiled from: source */
final class UGCTransferReceivedFragment$deleteItem$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $entity;
    int label;
    final /* synthetic */ UGCTransferReceivedFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCTransferReceivedFragment$deleteItem$1(DownloadBean downloadBean, UGCTransferReceivedFragment uGCTransferReceivedFragment, Continuation<? super UGCTransferReceivedFragment$deleteItem$1> continuation) {
        super(2, continuation);
        this.$entity = downloadBean;
        this.this$0 = uGCTransferReceivedFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCTransferReceivedFragment$deleteItem$1(this.$entity, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0056 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0025
            if (r1 == r4) goto L_0x0021
            if (r1 == r3) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            kotlin.ResultKt.b(r6)
            goto L_0x0057
        L_0x0015:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x001d:
            kotlin.ResultKt.b(r6)
            goto L_0x0044
        L_0x0021:
            kotlin.ResultKt.b(r6)
            goto L_0x0039
        L_0x0025:
            kotlin.ResultKt.b(r6)
            com.transsnet.downloader.manager.DownloadEsHelper$a r6 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r6 = r6.a()
            com.transsion.baselib.db.download.DownloadBean r1 = r5.$entity
            r5.label = r4
            java.lang.Object r6 = r6.m(r1, r5)
            if (r6 != r0) goto L_0x0039
            return r0
        L_0x0039:
            r5.label = r3
            r3 = 300(0x12c, double:1.48E-321)
            java.lang.Object r6 = kotlinx.coroutines.u0.a(r3, r5)
            if (r6 != r0) goto L_0x0044
            return r0
        L_0x0044:
            kotlinx.coroutines.a2 r6 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$deleteItem$1$1 r1 = new com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$deleteItem$1$1
            r3 = 0
            r1.<init>(r3)
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.i.g(r6, r1, r5)
            if (r6 != r0) goto L_0x0057
            return r0
        L_0x0057:
            com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment r6 = r5.this$0
            r6.loadData()
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$deleteItem$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCTransferReceivedFragment$deleteItem$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

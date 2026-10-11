package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.TransferReceivedListFragment$deleteItem$1", f = "TransferReceivedListFragment.kt", l = {133, 134, 135}, m = "invokeSuspend")
/* compiled from: source */
final class TransferReceivedListFragment$deleteItem$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ HistoricalPlayRecordMultipleEntity $entity;
    int label;
    final /* synthetic */ TransferReceivedListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TransferReceivedListFragment$deleteItem$1(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, TransferReceivedListFragment transferReceivedListFragment, Continuation<? super TransferReceivedListFragment$deleteItem$1> continuation) {
        super(2, continuation);
        this.$entity = historicalPlayRecordMultipleEntity;
        this.this$0 = transferReceivedListFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferReceivedListFragment$deleteItem$1(this.$entity, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0064 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r6.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0026
            if (r1 == r5) goto L_0x0022
            if (r1 == r4) goto L_0x001e
            if (r1 != r3) goto L_0x0016
            kotlin.ResultKt.b(r7)
            goto L_0x0065
        L_0x0016:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001e:
            kotlin.ResultKt.b(r7)
            goto L_0x0053
        L_0x0022:
            kotlin.ResultKt.b(r7)
            goto L_0x0048
        L_0x0026:
            kotlin.ResultKt.b(r7)
            com.transsnet.downloader.manager.DownloadEsHelper$a r7 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r7 = r7.a()
            com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity r1 = r6.$entity
            if (r1 == 0) goto L_0x003e
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r1 = r1.getHistorical()
            if (r1 == 0) goto L_0x003e
            com.transsion.baselib.db.download.DownloadBean r1 = r1.getVideo()
            goto L_0x003f
        L_0x003e:
            r1 = r2
        L_0x003f:
            r6.label = r5
            java.lang.Object r7 = r7.m(r1, r6)
            if (r7 != r0) goto L_0x0048
            return r0
        L_0x0048:
            r6.label = r4
            r4 = 300(0x12c, double:1.48E-321)
            java.lang.Object r7 = kotlinx.coroutines.u0.a(r4, r6)
            if (r7 != r0) goto L_0x0053
            return r0
        L_0x0053:
            kotlinx.coroutines.a2 r7 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.fragment.TransferReceivedListFragment$deleteItem$1$1 r1 = new com.transsnet.downloader.fragment.TransferReceivedListFragment$deleteItem$1$1
            r1.<init>(r2)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.i.g(r7, r1, r6)
            if (r7 != r0) goto L_0x0065
            return r0
        L_0x0065:
            com.transsnet.downloader.fragment.TransferReceivedListFragment r7 = r6.this$0
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel r7 = r7.G0()
            r7.N()
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.TransferReceivedListFragment$deleteItem$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TransferReceivedListFragment$deleteItem$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadRange;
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
@DebugMetadata(c = "com.transsnet.downloader.core.DownloadTaskImpl$updateDBRanges$1", f = "DownloadTaskImpl.kt", l = {754}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadTaskImpl$updateDBRanges$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DownloadRange> $downloadRanges;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ DownloadTaskImpl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTaskImpl$updateDBRanges$1(DownloadTaskImpl downloadTaskImpl, List<DownloadRange> list, Continuation<? super DownloadTaskImpl$updateDBRanges$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadTaskImpl;
        this.$downloadRanges = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadTaskImpl$updateDBRanges$1(this.this$0, this.$downloadRanges, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0072 A[Catch:{ all -> 0x0105 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            java.lang.String r3 = "updateDBRanges, size= "
            r4 = 1
            if (r2 == 0) goto L_0x002b
            if (r2 != r4) goto L_0x0023
            java.lang.Object r2 = r0.L$3
            com.transsion.baselib.db.download.DownloadRange r2 = (com.transsion.baselib.db.download.DownloadRange) r2
            java.lang.Object r5 = r0.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$1
            com.transsnet.downloader.core.DownloadTaskImpl r6 = (com.transsnet.downloader.core.DownloadTaskImpl) r6
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.b(r24)     // Catch:{ all -> 0x0105 }
            goto L_0x008d
        L_0x0023:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x002b:
            kotlin.ResultKt.b(r24)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List<com.transsion.baselib.db.download.DownloadRange> r5 = r0.$downloadRanges
            java.util.Collection r5 = (java.util.Collection) r5
            r2.addAll(r5)
            lg.a$a r6 = lg.a.f27369a     // Catch:{ all -> 0x0105 }
            com.transsnet.downloader.core.DownloadTaskImpl r5 = r0.this$0     // Catch:{ all -> 0x0105 }
            java.lang.String r7 = r5.f70671l     // Catch:{ all -> 0x0105 }
            int r5 = r2.size()     // Catch:{ all -> 0x0105 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0105 }
            r8.<init>()     // Catch:{ all -> 0x0105 }
            r8.append(r3)     // Catch:{ all -> 0x0105 }
            r8.append(r5)     // Catch:{ all -> 0x0105 }
            java.lang.String r5 = " ------------------start"
            r8.append(r5)     // Catch:{ all -> 0x0105 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0105 }
            r10 = 4
            r11 = 0
            r9 = 0
            lg.a.C0299a.v(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0105 }
            com.transsnet.downloader.core.DownloadTaskImpl r5 = r0.this$0     // Catch:{ all -> 0x0105 }
            java.util.Iterator r6 = r2.iterator()     // Catch:{ all -> 0x0105 }
            r7 = r2
            r22 = r6
            r6 = r5
            r5 = r22
        L_0x006c:
            boolean r2 = r5.hasNext()     // Catch:{ all -> 0x0105 }
            if (r2 == 0) goto L_0x00dc
            java.lang.Object r2 = r5.next()     // Catch:{ all -> 0x0105 }
            com.transsion.baselib.db.download.DownloadRange r2 = (com.transsion.baselib.db.download.DownloadRange) r2     // Catch:{ all -> 0x0105 }
            lj.n0 r8 = r6.w()     // Catch:{ all -> 0x0105 }
            r0.L$0 = r7     // Catch:{ all -> 0x0105 }
            r0.L$1 = r6     // Catch:{ all -> 0x0105 }
            r0.L$2 = r5     // Catch:{ all -> 0x0105 }
            r0.L$3 = r2     // Catch:{ all -> 0x0105 }
            r0.label = r4     // Catch:{ all -> 0x0105 }
            java.lang.Object r8 = r8.d(r2, r0)     // Catch:{ all -> 0x0105 }
            if (r8 != r1) goto L_0x008d
            return r1
        L_0x008d:
            lg.a$a r8 = lg.a.f27369a     // Catch:{ all -> 0x0105 }
            java.lang.String r9 = r6.f70671l     // Catch:{ all -> 0x0105 }
            int r10 = r2.getRangeId()     // Catch:{ all -> 0x0105 }
            long r11 = r2.getStart()     // Catch:{ all -> 0x0105 }
            long r13 = r2.getEnd()     // Catch:{ all -> 0x0105 }
            r24 = r5
            long r4 = r2.getProgress()     // Catch:{ all -> 0x0105 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0105 }
            r2.<init>()     // Catch:{ all -> 0x0105 }
            java.lang.String r15 = "updateDBRanges,rangeId = "
            r2.append(r15)     // Catch:{ all -> 0x0105 }
            r2.append(r10)     // Catch:{ all -> 0x0105 }
            java.lang.String r10 = ", start = "
            r2.append(r10)     // Catch:{ all -> 0x0105 }
            r2.append(r11)     // Catch:{ all -> 0x0105 }
            java.lang.String r10 = ", end = "
            r2.append(r10)     // Catch:{ all -> 0x0105 }
            r2.append(r13)     // Catch:{ all -> 0x0105 }
            java.lang.String r10 = ", progress = "
            r2.append(r10)     // Catch:{ all -> 0x0105 }
            r2.append(r4)     // Catch:{ all -> 0x0105 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0105 }
            java.lang.String[] r10 = new java.lang.String[]{r2}     // Catch:{ all -> 0x0105 }
            r12 = 4
            r13 = 0
            r11 = 0
            lg.a.C0299a.r(r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x0105 }
            r5 = r24
            r4 = 1
            goto L_0x006c
        L_0x00dc:
            lg.a$a r16 = lg.a.f27369a     // Catch:{ all -> 0x0105 }
            com.transsnet.downloader.core.DownloadTaskImpl r1 = r0.this$0     // Catch:{ all -> 0x0105 }
            java.lang.String r17 = r1.f70671l     // Catch:{ all -> 0x0105 }
            int r1 = r7.size()     // Catch:{ all -> 0x0105 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0105 }
            r2.<init>()     // Catch:{ all -> 0x0105 }
            r2.append(r3)     // Catch:{ all -> 0x0105 }
            r2.append(r1)     // Catch:{ all -> 0x0105 }
            java.lang.String r1 = " ------------------end"
            r2.append(r1)     // Catch:{ all -> 0x0105 }
            java.lang.String r18 = r2.toString()     // Catch:{ all -> 0x0105 }
            r20 = 4
            r21 = 0
            r19 = 0
            lg.a.C0299a.v(r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x0105 }
        L_0x0105:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadTaskImpl$updateDBRanges$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadTaskImpl$updateDBRanges$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

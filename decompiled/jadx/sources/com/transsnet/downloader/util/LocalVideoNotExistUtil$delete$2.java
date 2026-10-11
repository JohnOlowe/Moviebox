package com.transsnet.downloader.util;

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
@DebugMetadata(c = "com.transsnet.downloader.util.LocalVideoNotExistUtil$delete$2", f = "LocalVideoNotExistUtil.kt", l = {229, 236, 237, 240}, m = "invokeSuspend")
/* compiled from: source */
final class LocalVideoNotExistUtil$delete$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ String $path;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ int $seriesPosition;
    final /* synthetic */ String $subjectId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalVideoNotExistUtil$delete$2(String str, String str2, boolean z10, int i11, String str3, Continuation<? super LocalVideoNotExistUtil$delete$2> continuation) {
        super(2, continuation);
        this.$resourceId = str;
        this.$path = str2;
        this.$isSeries = z10;
        this.$seriesPosition = i11;
        this.$subjectId = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalVideoNotExistUtil$delete$2(this.$resourceId, this.$path, this.$isSeries, this.$seriesPosition, this.$subjectId, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0095 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r14.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L_0x002e
            if (r1 == r6) goto L_0x002a
            if (r1 == r4) goto L_0x0026
            if (r1 == r3) goto L_0x0022
            if (r1 != r2) goto L_0x001a
            kotlin.ResultKt.b(r15)
            goto L_0x00a1
        L_0x001a:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0022:
            kotlin.ResultKt.b(r15)
            goto L_0x0096
        L_0x0026:
            kotlin.ResultKt.b(r15)
            goto L_0x0082
        L_0x002a:
            kotlin.ResultKt.b(r15)
            goto L_0x005f
        L_0x002e:
            kotlin.ResultKt.b(r15)
            lg.a$a r7 = lg.a.f27369a
            java.lang.String r15 = r14.$resourceId
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r8 = "2 delete, resourceId = "
            r1.append(r8)
            r1.append(r15)
            java.lang.String r9 = r1.toString()
            r11 = 4
            r12 = 0
            java.lang.String r8 = "LocalVideoNotExistUtil"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            com.transsnet.downloader.manager.DownloadEsHelper$a r15 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r15 = r15.a()
            java.lang.String r1 = r14.$resourceId
            r14.label = r6
            java.lang.Object r15 = r15.l(r1, r5, r5, r14)
            if (r15 != r0) goto L_0x005f
            return r0
        L_0x005f:
            java.lang.String r15 = r14.$path
            if (r15 == 0) goto L_0x0071
            java.io.File r1 = new java.io.File
            r1.<init>(r15)
            boolean r15 = r1.exists()
            if (r15 == 0) goto L_0x0071
            r1.delete()
        L_0x0071:
            com.transsnet.downloader.util.LocalVideoNotExistUtil r15 = com.transsnet.downloader.util.LocalVideoNotExistUtil.f71876a
            lj.n0 r15 = r15.r()
            java.lang.String r1 = r14.$resourceId
            r14.label = r4
            java.lang.Object r15 = r15.b(r1, r14)
            if (r15 != r0) goto L_0x0082
            return r0
        L_0x0082:
            kotlinx.coroutines.a2 r15 = kotlinx.coroutines.y0.c()
            com.transsnet.downloader.util.LocalVideoNotExistUtil$delete$2$2 r1 = new com.transsnet.downloader.util.LocalVideoNotExistUtil$delete$2$2
            java.lang.String r4 = r14.$resourceId
            r1.<init>(r4, r5)
            r14.label = r3
            java.lang.Object r15 = kotlinx.coroutines.i.g(r15, r1, r14)
            if (r15 != r0) goto L_0x0096
            return r0
        L_0x0096:
            r14.label = r2
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r15 = kotlinx.coroutines.u0.a(r1, r14)
            if (r15 != r0) goto L_0x00a1
            return r0
        L_0x00a1:
            lg.a$a r7 = lg.a.f27369a
            r11 = 4
            r12 = 0
            java.lang.String r8 = "LocalVideoNotExistUtil"
            java.lang.String r9 = "2 delete, 刷新列表"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            boolean r15 = r14.$isSeries
            if (r15 == 0) goto L_0x00b8
            com.transsnet.downloader.util.LocalVideoNotExistUtil r15 = com.transsnet.downloader.util.LocalVideoNotExistUtil.f71876a
            int r0 = r14.$seriesPosition
            r15.u(r0)
        L_0x00b8:
            my.e r15 = new my.e
            r0 = 0
            r15.<init>(r6, r0)
            com.transsnet.flow.event.AppScopeVMlProvider r0 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r1 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r2 = r0.getApplicationScopeViewModel(r1)
            com.transsnet.flow.event.FlowEventBus r2 = (com.transsnet.flow.event.FlowEventBus) r2
            java.lang.Class<my.e> r3 = my.e.class
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r5 = 0
            r2.postEvent(r3, r15, r5)
            com.transsnet.flow.event.sync.event.DownloadRefreshEvent r15 = new com.transsnet.flow.event.sync.event.DownloadRefreshEvent
            r12 = 12
            r13 = 0
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            r10 = 0
            r11 = 0
            r7 = r15
            r7.<init>(r8, r9, r10, r11, r12, r13)
            androidx.lifecycle.t0 r0 = r0.getApplicationScopeViewModel(r1)
            com.transsnet.flow.event.FlowEventBus r0 = (com.transsnet.flow.event.FlowEventBus) r0
            java.lang.Class<com.transsnet.flow.event.sync.event.DownloadRefreshEvent> r1 = com.transsnet.flow.event.sync.event.DownloadRefreshEvent.class
            java.lang.String r1 = r1.getName()
            kotlin.jvm.internal.Intrinsics.g(r1, r4)
            r0.postEvent(r1, r15, r5)
            com.transsnet.downloader.DownloadManagerApi$a r15 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r0 = r15.a()
            java.lang.String r1 = r14.$subjectId
            java.lang.String r2 = r14.$resourceId
            boolean r3 = r14.$isSeries
            r6 = 24
            r7 = 0
            r4 = 0
            r5 = 0
            com.transsnet.downloader.DownloadManagerApi.B0(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.util.LocalVideoNotExistUtil$delete$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalVideoNotExistUtil$delete$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

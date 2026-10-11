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
@DebugMetadata(c = "com.transsnet.downloader.util.LocalVideoNotExistUtil$download$1", f = "LocalVideoNotExistUtil.kt", l = {163, 182, 201}, m = "invokeSuspend")
/* compiled from: source */
final class LocalVideoNotExistUtil$download$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ String $path;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ int $seriesPosition;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalVideoNotExistUtil$download$1(String str, String str2, boolean z10, int i11, Continuation<? super LocalVideoNotExistUtil$download$1> continuation) {
        super(2, continuation);
        this.$resourceId = str;
        this.$path = str2;
        this.$isSeries = z10;
        this.$seriesPosition = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalVideoNotExistUtil$download$1(this.$resourceId, this.$path, this.$isSeries, this.$seriesPosition, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0128 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0139  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 0
            r3 = 3
            r4 = 1
            r5 = 2
            if (r1 == 0) goto L_0x002c
            if (r1 == r4) goto L_0x0028
            if (r1 == r5) goto L_0x001f
            if (r1 != r3) goto L_0x0017
            kotlin.ResultKt.b(r13)
            goto L_0x0129
        L_0x0017:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x001f:
            java.lang.Object r1 = r12.L$0
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            kotlin.ResultKt.b(r13)
            goto L_0x00b0
        L_0x0028:
            kotlin.ResultKt.b(r13)
            goto L_0x005d
        L_0x002c:
            kotlin.ResultKt.b(r13)
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r13 = r12.$resourceId
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r7 = "2 download, resourceId = "
            r1.append(r7)
            r1.append(r13)
            java.lang.String r8 = r1.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "LocalVideoNotExistUtil"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            com.transsnet.downloader.manager.DownloadEsHelper$a r13 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r13 = r13.a()
            java.lang.String r1 = r12.$resourceId
            r12.label = r4
            java.lang.Object r13 = r13.p(r1, r12)
            if (r13 != r0) goto L_0x005d
            return r0
        L_0x005d:
            r1 = r13
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            if (r1 == 0) goto L_0x010a
            java.lang.String r13 = r12.$path
            java.lang.String r6 = r12.$resourceId
            if (r13 == 0) goto L_0x0096
            int r7 = r1.getRootPathType()
            java.lang.String r8 = "getApp(...)"
            r9 = 29
            if (r7 == r5) goto L_0x0086
            if (r7 == r3) goto L_0x0075
            goto L_0x0096
        L_0x0075:
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r9) goto L_0x0096
            com.transsnet.downloader.y r7 = com.transsnet.downloader.y.f72193a
            android.app.Application r9 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r9, r8)
            r7.d(r9, r13)
            goto L_0x0096
        L_0x0086:
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r9) goto L_0x0096
            com.transsnet.downloader.y r7 = com.transsnet.downloader.y.f72193a
            android.app.Application r9 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r9, r8)
            r7.e(r9, r13)
        L_0x0096:
            r13 = 0
            r1.setStatus(r13)
            com.transsnet.downloader.util.DownloadUtil r13 = com.transsnet.downloader.util.DownloadUtil.f2283a
            r13.H(r1)
            com.transsnet.downloader.util.LocalVideoNotExistUtil r13 = com.transsnet.downloader.util.LocalVideoNotExistUtil.f71876a
            lj.n0 r13 = r13.r()
            r12.L$0 = r1
            r12.label = r5
            java.lang.Object r13 = r13.b(r6, r12)
            if (r13 != r0) goto L_0x00b0
            return r0
        L_0x00b0:
            lg.a$a r6 = lg.a.f27369a
            r10 = 4
            r11 = 0
            java.lang.String r7 = "LocalVideoNotExistUtil"
            java.lang.String r8 = "2 download, 加入下载队列"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            int r13 = r1.getRootPathType()
            if (r13 == r4) goto L_0x00fd
            int r13 = android.os.Build.VERSION.SDK_INT
            r4 = 28
            if (r13 > r4) goto L_0x00d8
            int r13 = r1.getRootPathType()
            if (r13 != r5) goto L_0x00d8
            com.transsnet.downloader.util.DownloadUtil r13 = com.transsnet.downloader.util.DownloadUtil.f2283a
            java.lang.String r13 = r13.s(r1)
            r1.setPath(r13)
            goto L_0x00fd
        L_0x00d8:
            java.lang.String r4 = r1.getPath()
            if (r4 == 0) goto L_0x00f9
            java.lang.String r13 = r1.getRootPath()
            if (r13 != 0) goto L_0x00ea
            lj.b$a r13 = lj.b.f62524a
            java.lang.String r13 = r13.e()
        L_0x00ea:
            r5 = r13
            lj.b$a r13 = lj.b.f62524a
            java.lang.String r6 = r13.e()
            r8 = 4
            r9 = 0
            r7 = 0
            java.lang.String r13 = kotlin.text.StringsKt.Q(r4, r5, r6, r7, r8, r9)
            goto L_0x00fa
        L_0x00f9:
            r13 = r2
        L_0x00fa:
            r1.setPath(r13)
        L_0x00fd:
            com.transsnet.downloader.manager.p$a r13 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r13 = r13.a(r4)
            r13.p(r1)
        L_0x010a:
            java.lang.String r13 = r12.$path
            if (r13 == 0) goto L_0x011c
            java.io.File r1 = new java.io.File
            r1.<init>(r13)
            boolean r13 = r1.exists()
            if (r13 == 0) goto L_0x011c
            r1.delete()
        L_0x011c:
            r12.L$0 = r2
            r12.label = r3
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r13 = kotlinx.coroutines.u0.a(r1, r12)
            if (r13 != r0) goto L_0x0129
            return r0
        L_0x0129:
            lg.a$a r1 = lg.a.f27369a
            r5 = 4
            r6 = 0
            java.lang.String r2 = "LocalVideoNotExistUtil"
            java.lang.String r3 = "2 download, 刷新列表"
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            boolean r13 = r12.$isSeries
            if (r13 == 0) goto L_0x0140
            com.transsnet.downloader.util.LocalVideoNotExistUtil r13 = com.transsnet.downloader.util.LocalVideoNotExistUtil.f71876a
            int r0 = r12.$seriesPosition
            r13.u(r0)
        L_0x0140:
            com.transsnet.flow.event.sync.event.DownloadRefreshEvent r13 = new com.transsnet.flow.event.sync.event.DownloadRefreshEvent
            r6 = 12
            r7 = 0
            java.lang.String r2 = ""
            java.lang.String r3 = ""
            r4 = 0
            r5 = 0
            r1 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.transsnet.flow.event.AppScopeVMlProvider r0 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r1 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r0 = r0.getApplicationScopeViewModel(r1)
            com.transsnet.flow.event.FlowEventBus r0 = (com.transsnet.flow.event.FlowEventBus) r0
            java.lang.Class<com.transsnet.flow.event.sync.event.DownloadRefreshEvent> r1 = com.transsnet.flow.event.sync.event.DownloadRefreshEvent.class
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            r2 = 0
            r0.postEvent(r1, r13, r2)
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.util.LocalVideoNotExistUtil$download$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalVideoNotExistUtil$download$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

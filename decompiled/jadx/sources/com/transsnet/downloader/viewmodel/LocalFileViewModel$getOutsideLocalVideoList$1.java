package com.transsnet.downloader.viewmodel;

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
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.LocalFileViewModel$getOutsideLocalVideoList$1", f = "LocalFileViewModel.kt", l = {46, 51}, m = "invokeSuspend")
/* compiled from: source */
final class LocalFileViewModel$getOutsideLocalVideoList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $fromDb;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ LocalFileViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalFileViewModel$getOutsideLocalVideoList$1(LocalFileViewModel localFileViewModel, boolean z10, Continuation<? super LocalFileViewModel$getOutsideLocalVideoList$1> continuation) {
        super(2, continuation);
        this.this$0 = localFileViewModel;
        this.$fromDb = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalFileViewModel$getOutsideLocalVideoList$1(this.this$0, this.$fromDb, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0116 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0044
            if (r1 == r3) goto L_0x002d
            if (r1 != r2) goto L_0x0025
            boolean r1 = r14.Z$0
            java.lang.Object r4 = r14.L$3
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            java.lang.Object r5 = r14.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r14.L$1
            com.transsnet.downloader.viewmodel.LocalFileViewModel r6 = (com.transsnet.downloader.viewmodel.LocalFileViewModel) r6
            java.lang.Object r7 = r14.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.b(r15)
            goto L_0x0117
        L_0x0025:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x002d:
            boolean r1 = r14.Z$0
            java.lang.Object r4 = r14.L$3
            com.transsnet.downloader.viewmodel.j0 r4 = (com.transsnet.downloader.viewmodel.j0) r4
            java.lang.Object r5 = r14.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r14.L$1
            com.transsnet.downloader.viewmodel.LocalFileViewModel r6 = (com.transsnet.downloader.viewmodel.LocalFileViewModel) r6
            java.lang.Object r7 = r14.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.b(r15)
            goto L_0x00e4
        L_0x0044:
            kotlin.ResultKt.b(r15)
            com.transsnet.downloader.viewmodel.a0 r15 = com.transsnet.downloader.viewmodel.a0.f72043a
            boolean r1 = r15.a()
            if (r1 != 0) goto L_0x005c
            com.transsnet.downloader.viewmodel.LocalFileViewModel r15 = r14.this$0
            androidx.lifecycle.b0 r15 = r15.f72037d
            r0 = 0
            r15.n(r0)
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        L_0x005c:
            long r4 = java.lang.System.currentTimeMillis()
            lg.a$a r1 = lg.a.f27369a
            com.transsnet.downloader.viewmodel.LocalFileViewModel r6 = r14.this$0
            java.lang.String r7 = r6.f()
            r10 = 4
            r11 = 0
            java.lang.String r8 = "开始获取站外视频 "
            r9 = 0
            r6 = r1
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            java.util.List r15 = r15.n()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            com.transsnet.downloader.viewmodel.LocalFileViewModel r6 = r14.this$0
            java.lang.String r7 = r6.f()
            int r6 = r15.size()
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "getOutsideVideoDownloadList --> videos = "
            r4.append(r5)
            r4.append(r6)
            java.lang.String r5 = " --- consume = "
            r4.append(r5)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            r9 = 0
            r6 = r1
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            boolean r1 = r14.$fromDb
            com.transsnet.downloader.viewmodel.LocalFileViewModel r4 = r14.this$0
            java.util.Iterator r15 = r15.iterator()
        L_0x00b1:
            boolean r5 = r15.hasNext()
            if (r5 == 0) goto L_0x011b
            java.lang.Object r5 = r15.next()
            com.transsnet.downloader.viewmodel.j0 r5 = (com.transsnet.downloader.viewmodel.j0) r5
            com.transsnet.downloader.manager.DownloadEsHelper$a r6 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r6 = r6.a()
            java.lang.String r7 = r5.e()
            if (r7 != 0) goto L_0x00cb
            java.lang.String r7 = ""
        L_0x00cb:
            r14.L$0 = r12
            r14.L$1 = r4
            r14.L$2 = r15
            r14.L$3 = r5
            r14.Z$0 = r1
            r14.label = r3
            java.lang.Object r6 = r6.E(r7, r1, r14)
            if (r6 != r0) goto L_0x00de
            return r0
        L_0x00de:
            r7 = r12
            r13 = r5
            r5 = r15
            r15 = r6
            r6 = r4
            r4 = r13
        L_0x00e4:
            com.transsion.baselib.db.download.DownloadBean r15 = (com.transsion.baselib.db.download.DownloadBean) r15
            if (r15 == 0) goto L_0x00fa
            java.lang.String r8 = r15.getCover()
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L_0x00f3
            goto L_0x00fa
        L_0x00f3:
            r7.add(r15)
        L_0x00f6:
            r15 = r5
            r4 = r6
            r12 = r7
            goto L_0x00b1
        L_0x00fa:
            com.transsion.baselib.db.download.DownloadBean r4 = r6.c(r4)
            com.transsnet.downloader.manager.DownloadEsHelper$a r15 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r15 = r15.a()
            r14.L$0 = r7
            r14.L$1 = r6
            r14.L$2 = r5
            r14.L$3 = r4
            r14.Z$0 = r1
            r14.label = r2
            java.lang.Object r15 = r15.T(r4, r14)
            if (r15 != r0) goto L_0x0117
            return r0
        L_0x0117:
            r7.add(r4)
            goto L_0x00f6
        L_0x011b:
            com.transsnet.downloader.viewmodel.LocalFileViewModel r15 = r14.this$0
            androidx.lifecycle.b0 r15 = r15.f72037d
            r15.n(r12)
            lg.a$a r0 = lg.a.f27369a
            com.transsnet.downloader.viewmodel.LocalFileViewModel r15 = r14.this$0
            java.lang.String r1 = r15.f()
            com.transsnet.downloader.viewmodel.LocalFileViewModel r15 = r14.this$0
            java.util.concurrent.CopyOnWriteArrayList r15 = r15.d()
            int r15 = r15.size()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "需要加载的封面 coverVideoList = "
            r2.append(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            com.transsnet.downloader.viewmodel.LocalFileViewModel r15 = r14.this$0
            r15.g()
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.LocalFileViewModel$getOutsideLocalVideoList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalFileViewModel$getOutsideLocalVideoList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

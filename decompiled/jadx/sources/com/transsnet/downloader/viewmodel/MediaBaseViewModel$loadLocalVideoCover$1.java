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
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.MediaBaseViewModel$loadLocalVideoCover$1", f = "MediaBaseViewModel.kt", l = {91, 95}, m = "invokeSuspend")
/* compiled from: source */
final class MediaBaseViewModel$loadLocalVideoCover$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaBaseViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MediaBaseViewModel$loadLocalVideoCover$1(MediaBaseViewModel mediaBaseViewModel, Continuation<? super MediaBaseViewModel$loadLocalVideoCover$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaBaseViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaBaseViewModel$loadLocalVideoCover$1(this.this$0, continuation);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0054 A[Catch:{ all -> 0x001f }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a1 A[Catch:{ all -> 0x001f }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c3 A[SYNTHETIC] */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r13.label
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 == r8) goto L_0x002a
            if (r1 != r7) goto L_0x0022
            java.lang.Object r1 = r13.L$2
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.Object r2 = r13.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r13.L$0
            com.transsnet.downloader.viewmodel.MediaBaseViewModel r3 = (com.transsnet.downloader.viewmodel.MediaBaseViewModel) r3
            kotlin.ResultKt.b(r14)     // Catch:{ all -> 0x001f }
            goto L_0x00b9
        L_0x001f:
            r0 = move-exception
            goto L_0x00ca
        L_0x0022:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x002a:
            java.lang.Object r1 = r13.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r13.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r13.L$0
            com.transsnet.downloader.viewmodel.MediaBaseViewModel r3 = (com.transsnet.downloader.viewmodel.MediaBaseViewModel) r3
            kotlin.ResultKt.b(r14)     // Catch:{ all -> 0x001f }
            r11 = r1
            r1 = r14
            goto L_0x009d
        L_0x003d:
            kotlin.ResultKt.b(r14)
            com.transsnet.downloader.viewmodel.MediaBaseViewModel r1 = r13.this$0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x001f }
            java.util.concurrent.CopyOnWriteArrayList r2 = r1.d()     // Catch:{ all -> 0x001f }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x001f }
            r9 = r1
            r10 = r2
        L_0x004e:
            boolean r1 = r10.hasNext()     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x00c3
            java.lang.Object r1 = r10.next()     // Catch:{ all -> 0x001f }
            com.transsnet.downloader.viewmodel.j0 r1 = (com.transsnet.downloader.viewmodel.j0) r1     // Catch:{ all -> 0x001f }
            com.transsnet.downloader.viewmodel.a0 r2 = com.transsnet.downloader.viewmodel.a0.f72043a     // Catch:{ all -> 0x001f }
            kotlin.jvm.internal.Intrinsics.e(r1)     // Catch:{ all -> 0x001f }
            android.graphics.Bitmap r3 = r2.m(r1)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x004e
            java.lang.String r4 = r1.e()     // Catch:{ all -> 0x001f }
            java.lang.String r5 = ""
            if (r4 != 0) goto L_0x006e
            r4 = r5
        L_0x006e:
            java.lang.String r4 = r2.k(r4)     // Catch:{ all -> 0x001f }
            java.lang.String r11 = r2.w(r4, r3)     // Catch:{ all -> 0x001f }
            com.transsnet.downloader.manager.DownloadEsHelper$a r2 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m     // Catch:{ all -> 0x001f }
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r2.a()     // Catch:{ all -> 0x001f }
            java.lang.String r1 = r1.e()     // Catch:{ all -> 0x001f }
            if (r1 != 0) goto L_0x0083
            goto L_0x0084
        L_0x0083:
            r5 = r1
        L_0x0084:
            r13.L$0 = r9     // Catch:{ all -> 0x001f }
            r13.L$1 = r10     // Catch:{ all -> 0x001f }
            r13.L$2 = r11     // Catch:{ all -> 0x001f }
            r13.label = r8     // Catch:{ all -> 0x001f }
            r3 = 0
            r6 = 2
            r12 = 0
            r1 = r2
            r2 = r5
            r4 = r13
            r5 = r6
            r6 = r12
            java.lang.Object r1 = com.transsnet.downloader.manager.DownloadEsHelper.F(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x001f }
            if (r1 != r0) goto L_0x009b
            return r0
        L_0x009b:
            r3 = r9
            r2 = r10
        L_0x009d:
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1     // Catch:{ all -> 0x001f }
            if (r1 == 0) goto L_0x00c0
            r1.setCover(r11)     // Catch:{ all -> 0x001f }
            com.transsnet.downloader.manager.DownloadEsHelper$a r4 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m     // Catch:{ all -> 0x001f }
            com.transsnet.downloader.manager.DownloadEsHelper r4 = r4.a()     // Catch:{ all -> 0x001f }
            r13.L$0 = r3     // Catch:{ all -> 0x001f }
            r13.L$1 = r2     // Catch:{ all -> 0x001f }
            r13.L$2 = r1     // Catch:{ all -> 0x001f }
            r13.label = r7     // Catch:{ all -> 0x001f }
            java.lang.Object r4 = r4.b0(r1, r13)     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x00b9
            return r0
        L_0x00b9:
            androidx.lifecycle.b0 r4 = r3.f72039b     // Catch:{ all -> 0x001f }
            r4.n(r1)     // Catch:{ all -> 0x001f }
        L_0x00c0:
            r10 = r2
            r9 = r3
            goto L_0x004e
        L_0x00c3:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x001f }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x001f }
            goto L_0x00d4
        L_0x00ca:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x00d4:
            com.transsnet.downloader.viewmodel.MediaBaseViewModel r1 = r13.this$0
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x00dd
            goto L_0x00fa
        L_0x00dd:
            lg.a$a r7 = lg.a.f27369a
            java.lang.String r8 = r1.f()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "loadVideoCover --> it = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r9 = r1.toString()
            r11 = 4
            r12 = 0
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
        L_0x00fa:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.MediaBaseViewModel$loadLocalVideoCover$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MediaBaseViewModel$loadLocalVideoCover$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

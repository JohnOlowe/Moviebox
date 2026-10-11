package com.transsion.ugcvideodetail.hepler;

import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$getPlayInfo$1", f = "UGCVideoFloatManager.kt", l = {206, 212, 221}, m = "invokeSuspend")
/* compiled from: source */
final class UGCVideoFloatManager$getPlayInfo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<UGCVideoPlayInfo, Unit> $callback;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCVideoFloatManager$getPlayInfo$1(String str, Function1<? super UGCVideoPlayInfo, Unit> function1, Continuation<? super UGCVideoFloatManager$getPlayInfo$1> continuation) {
        super(2, continuation);
        this.$ugcVideoId = str;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UGCVideoFloatManager$getPlayInfo$1 uGCVideoFloatManager$getPlayInfo$1 = new UGCVideoFloatManager$getPlayInfo$1(this.$ugcVideoId, this.$callback, continuation);
        uGCVideoFloatManager$getPlayInfo$1.L$0 = obj;
        return uGCVideoFloatManager$getPlayInfo$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0103  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x003a
            if (r1 == r4) goto L_0x0034
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r0 = r12.L$0
            kotlin.ResultKt.b(r13)
            goto L_0x00fa
        L_0x0019:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0021:
            java.lang.Object r1 = r12.L$3
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream r1 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream) r1
            java.lang.Object r3 = r12.L$2
            com.tn.lib.net.bean.BaseDto r3 = (com.tn.lib.net.bean.BaseDto) r3
            java.lang.Object r6 = r12.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r7 = r12.L$0
            kotlin.ResultKt.b(r13)
            goto L_0x00ab
        L_0x0034:
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x0038 }
            goto L_0x0058
        L_0x0038:
            r13 = move-exception
            goto L_0x005f
        L_0x003a:
            kotlin.ResultKt.b(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.n0 r13 = (kotlinx.coroutines.n0) r13
            java.lang.String r7 = r12.$ugcVideoId
            kotlin.Result$Companion r13 = kotlin.Result.Companion     // Catch:{ all -> 0x0038 }
            com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager r13 = com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager.f68425b     // Catch:{ all -> 0x0038 }
            rv.a r6 = r13.l()     // Catch:{ all -> 0x0038 }
            r12.label = r4     // Catch:{ all -> 0x0038 }
            r8 = 0
            r10 = 2
            r11 = 0
            r9 = r12
            java.lang.Object r13 = rv.a.C0841a.i(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0038 }
            if (r13 != r0) goto L_0x0058
            return r0
        L_0x0058:
            com.tn.lib.net.bean.BaseDto r13 = (com.tn.lib.net.bean.BaseDto) r13     // Catch:{ all -> 0x0038 }
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)     // Catch:{ all -> 0x0038 }
            goto L_0x0069
        L_0x005f:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r13 = kotlin.ResultKt.a(r13)
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)
        L_0x0069:
            java.lang.String r1 = r12.$ugcVideoId
            kotlin.jvm.functions.Function1<com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo, kotlin.Unit> r6 = r12.$callback
            boolean r7 = kotlin.Result.m8isSuccessimpl(r13)
            if (r7 == 0) goto L_0x00fb
            r7 = r13
            com.tn.lib.net.bean.BaseDto r7 = (com.tn.lib.net.bean.BaseDto) r7
            java.lang.Object r8 = r7.getData()
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r8 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r8
            if (r8 == 0) goto L_0x00fb
            java.util.List r8 = r8.getResources()
            java.lang.Object r8 = kotlin.collections.CollectionsKt.k0(r8)
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream r8 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream) r8
            if (r8 != 0) goto L_0x008c
            goto L_0x00fb
        L_0x008c:
            com.transsnet.downloader.manager.p$a r9 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r10 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r9 = r9.a(r10)
            r12.L$0 = r13
            r12.L$1 = r6
            r12.L$2 = r7
            r12.L$3 = r8
            r12.label = r3
            java.lang.Object r1 = r9.j(r1, r12)
            if (r1 != r0) goto L_0x00a7
            return r0
        L_0x00a7:
            r3 = r7
            r7 = r13
            r13 = r1
            r1 = r8
        L_0x00ab:
            com.transsion.baselib.db.download.DownloadBean r13 = (com.transsion.baselib.db.download.DownloadBean) r13
            if (r13 == 0) goto L_0x00df
            java.lang.String r8 = r13.getPath()
            if (r8 == 0) goto L_0x00df
            java.lang.String r9 = r1.getFormat()
            java.lang.String r10 = "DEFAULT"
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r9, r10)
            if (r9 == 0) goto L_0x00df
            java.lang.String r9 = r1.getResolutions()
            int r13 = r13.getResolution()
            java.lang.String r13 = java.lang.String.valueOf(r13)
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r9, r13)
            if (r13 == 0) goto L_0x00df
            r1.setUrl(r8)
            lg.a$a r13 = lg.a.f27369a
            java.lang.String r1 = "VideoFloat"
            java.lang.String r8 = "getVideoPlayInfo 有下载地址，直接用下载地址"
            r13.c(r1, r8, r4)
        L_0x00df:
            kotlinx.coroutines.a2 r13 = kotlinx.coroutines.y0.c()
            com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$getPlayInfo$1$2$1$2 r1 = new com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$getPlayInfo$1$2$1$2
            r1.<init>(r6, r3, r5)
            r12.L$0 = r7
            r12.L$1 = r5
            r12.L$2 = r5
            r12.L$3 = r5
            r12.label = r2
            java.lang.Object r13 = kotlinx.coroutines.i.g(r13, r1, r12)
            if (r13 != r0) goto L_0x00f9
            return r0
        L_0x00f9:
            r0 = r7
        L_0x00fa:
            r13 = r0
        L_0x00fb:
            kotlin.jvm.functions.Function1<com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo, kotlin.Unit> r0 = r12.$callback
            java.lang.Throwable r13 = kotlin.Result.m4exceptionOrNullimpl(r13)
            if (r13 == 0) goto L_0x0106
            r0.invoke(r5)
        L_0x0106:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$getPlayInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCVideoFloatManager$getPlayInfo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

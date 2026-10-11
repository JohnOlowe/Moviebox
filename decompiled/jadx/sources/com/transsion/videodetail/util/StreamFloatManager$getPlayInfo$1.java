package com.transsion.videodetail.util;

import com.transsion.videodetail.bean.VideoDetailStreamList;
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
@DebugMetadata(c = "com.transsion.videodetail.util.StreamFloatManager$getPlayInfo$1", f = "StreamFloatManager.kt", l = {220, 227, 237}, m = "invokeSuspend")
/* compiled from: source */
final class StreamFloatManager$getPlayInfo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<VideoDetailStreamList, Unit> $callback;
    final /* synthetic */ int $ep;
    final /* synthetic */ int $se;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StreamFloatManager$getPlayInfo$1(String str, int i11, int i12, Function1<? super VideoDetailStreamList, Unit> function1, Continuation<? super StreamFloatManager$getPlayInfo$1> continuation) {
        super(2, continuation);
        this.$subjectId = str;
        this.$se = i11;
        this.$ep = i12;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StreamFloatManager$getPlayInfo$1 streamFloatManager$getPlayInfo$1 = new StreamFloatManager$getPlayInfo$1(this.$subjectId, this.$se, this.$ep, this.$callback, continuation);
        streamFloatManager$getPlayInfo$1.L$0 = obj;
        return streamFloatManager$getPlayInfo$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0124 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00f8 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r14.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0042
            if (r1 == r4) goto L_0x003c
            if (r1 == r3) goto L_0x0025
            if (r1 != r2) goto L_0x001d
            java.lang.Object r0 = r14.L$1
            com.transsion.videodetail.bean.VideoDetailStreamList r0 = (com.transsion.videodetail.bean.VideoDetailStreamList) r0
            java.lang.Object r0 = r14.L$0
            kotlin.ResultKt.b(r15)
            goto L_0x0126
        L_0x001d:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0025:
            java.lang.Object r1 = r14.L$4
            com.transsion.videodetail.bean.VideoDetailStreamList r1 = (com.transsion.videodetail.bean.VideoDetailStreamList) r1
            java.lang.Object r3 = r14.L$3
            com.transsion.videodetail.bean.VideoDetailStreamList r3 = (com.transsion.videodetail.bean.VideoDetailStreamList) r3
            java.lang.Object r6 = r14.L$2
            com.tn.lib.net.bean.BaseDto r6 = (com.tn.lib.net.bean.BaseDto) r6
            java.lang.Object r7 = r14.L$1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r8 = r14.L$0
            kotlin.ResultKt.b(r15)
            goto L_0x00b8
        L_0x003c:
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x0040 }
            goto L_0x0065
        L_0x0040:
            r15 = move-exception
            goto L_0x006c
        L_0x0042:
            kotlin.ResultKt.b(r15)
            java.lang.Object r15 = r14.L$0
            kotlinx.coroutines.n0 r15 = (kotlinx.coroutines.n0) r15
            java.lang.String r7 = r14.$subjectId
            int r8 = r14.$se
            int r9 = r14.$ep
            kotlin.Result$Companion r15 = kotlin.Result.Companion     // Catch:{ all -> 0x0040 }
            com.transsion.videodetail.util.StreamFloatManager r15 = com.transsion.videodetail.util.StreamFloatManager.f69980b     // Catch:{ all -> 0x0040 }
            com.transsion.videodetail.b r6 = r15.m()     // Catch:{ all -> 0x0040 }
            r14.label = r4     // Catch:{ all -> 0x0040 }
            r10 = 0
            r12 = 8
            r13 = 0
            r11 = r14
            java.lang.Object r15 = com.transsion.videodetail.b.a.a(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x0040 }
            if (r15 != r0) goto L_0x0065
            return r0
        L_0x0065:
            com.tn.lib.net.bean.BaseDto r15 = (com.tn.lib.net.bean.BaseDto) r15     // Catch:{ all -> 0x0040 }
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r15)     // Catch:{ all -> 0x0040 }
            goto L_0x0076
        L_0x006c:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r15 = kotlin.ResultKt.a(r15)
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r15)
        L_0x0076:
            int r1 = r14.$se
            int r6 = r14.$ep
            java.lang.String r7 = r14.$subjectId
            kotlin.jvm.functions.Function1<com.transsion.videodetail.bean.VideoDetailStreamList, kotlin.Unit> r8 = r14.$callback
            boolean r9 = kotlin.Result.m8isSuccessimpl(r15)
            if (r9 == 0) goto L_0x0127
            r9 = r15
            com.tn.lib.net.bean.BaseDto r9 = (com.tn.lib.net.bean.BaseDto) r9
            java.lang.Object r10 = r9.getData()
            com.transsion.videodetail.bean.VideoDetailStreamList r10 = (com.transsion.videodetail.bean.VideoDetailStreamList) r10
            if (r10 == 0) goto L_0x0127
            r10.setSe(r1)
            r10.setEp(r6)
            com.transsnet.downloader.manager.p$a r11 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r12 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r11 = r11.a(r12)
            r14.L$0 = r15
            r14.L$1 = r8
            r14.L$2 = r9
            r14.L$3 = r10
            r14.L$4 = r10
            r14.label = r3
            java.lang.Object r1 = r11.u(r7, r1, r6, r14)
            if (r1 != r0) goto L_0x00b2
            return r0
        L_0x00b2:
            r7 = r8
            r6 = r9
            r3 = r10
            r8 = r15
            r15 = r1
            r1 = r3
        L_0x00b8:
            com.transsion.baselib.db.download.DownloadBean r15 = (com.transsion.baselib.db.download.DownloadBean) r15
            if (r15 == 0) goto L_0x0109
            java.lang.String r9 = r15.getPath()
            if (r9 == 0) goto L_0x0109
            java.util.List r1 = r1.getStreams()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x00cc:
            boolean r10 = r1.hasNext()
            if (r10 == 0) goto L_0x00f8
            java.lang.Object r10 = r1.next()
            r11 = r10
            com.transsion.videodetail.bean.VideoDetailStream r11 = (com.transsion.videodetail.bean.VideoDetailStream) r11
            java.lang.String r12 = r11.getFormat()
            java.lang.String r13 = "DEFAULT"
            boolean r12 = kotlin.jvm.internal.Intrinsics.c(r12, r13)
            if (r12 == 0) goto L_0x00cc
            java.lang.String r11 = r11.getResolutions()
            int r12 = r15.getResolution()
            java.lang.String r12 = java.lang.String.valueOf(r12)
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r12)
            if (r11 == 0) goto L_0x00cc
            goto L_0x00f9
        L_0x00f8:
            r10 = r5
        L_0x00f9:
            com.transsion.videodetail.bean.VideoDetailStream r10 = (com.transsion.videodetail.bean.VideoDetailStream) r10
            if (r10 == 0) goto L_0x0109
            r10.setUrl(r9)
            lg.a$a r15 = lg.a.f27369a
            java.lang.String r1 = "VideoFloat"
            java.lang.String r9 = "getVideoPlayInfo 有下载地址，直接用下载地址"
            r15.c(r1, r9, r4)
        L_0x0109:
            kotlinx.coroutines.a2 r15 = kotlinx.coroutines.y0.c()
            com.transsion.videodetail.util.StreamFloatManager$getPlayInfo$1$2$1$2 r1 = new com.transsion.videodetail.util.StreamFloatManager$getPlayInfo$1$2$1$2
            r1.<init>(r7, r6, r5)
            r14.L$0 = r8
            r14.L$1 = r3
            r14.L$2 = r5
            r14.L$3 = r5
            r14.L$4 = r5
            r14.label = r2
            java.lang.Object r15 = kotlinx.coroutines.i.g(r15, r1, r14)
            if (r15 != r0) goto L_0x0125
            return r0
        L_0x0125:
            r0 = r8
        L_0x0126:
            r15 = r0
        L_0x0127:
            kotlin.jvm.functions.Function1<com.transsion.videodetail.bean.VideoDetailStreamList, kotlin.Unit> r0 = r14.$callback
            java.lang.Throwable r15 = kotlin.Result.m4exceptionOrNullimpl(r15)
            if (r15 == 0) goto L_0x0132
            r0.invoke(r5)
        L_0x0132:
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.util.StreamFloatManager$getPlayInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((StreamFloatManager$getPlayInfo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

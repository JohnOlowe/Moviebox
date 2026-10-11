package com.transsnet.downloader;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.DownloadManagerApi$opnAudio$1", f = "DownloadManagerApi.kt", l = {945, 945}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerApi$opnAudio$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;
    final /* synthetic */ DownloadManagerApi this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerApi$opnAudio$1(DownloadManagerApi downloadManagerApi, Context context, Continuation<? super DownloadManagerApi$opnAudio$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadManagerApi;
        this.$context = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerApi$opnAudio$1(this.this$0, this.$context, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0194  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            r29 = this;
            r0 = r29
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L_0x002e
            if (r2 == r4) goto L_0x0024
            if (r2 != r5) goto L_0x001c
            java.lang.Object r1 = r0.L$0
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            kotlin.ResultKt.b(r30)
            r4 = r30
            goto L_0x00ad
        L_0x001c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0024:
            java.lang.Object r2 = r0.L$0
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            kotlin.ResultKt.b(r30)
            r4 = r30
            goto L_0x008a
        L_0x002e:
            kotlin.ResultKt.b(r30)
            com.transsnet.downloader.DownloadManagerApi r2 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r2 = r2.f2159e
            if (r2 != 0) goto L_0x003c
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x003c:
            android.content.Context r2 = r0.$context
            boolean r6 = r2 instanceof androidx.appcompat.app.AppCompatActivity
            if (r6 == 0) goto L_0x0045
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            goto L_0x0046
        L_0x0045:
            r2 = r3
        L_0x0046:
            if (r2 != 0) goto L_0x004b
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x004b:
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsnet.downloader.manager.g r6 = r6.n0()
            com.transsnet.downloader.DownloadManagerApi r7 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r7 = r7.f2159e
            kotlin.jvm.internal.Intrinsics.e(r7)
            r6.k(r7)
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            jj.a r6 = r6.m0()
            com.transsnet.downloader.DownloadManagerApi r7 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r7 = r7.f2159e
            kotlin.jvm.internal.Intrinsics.e(r7)
            java.lang.String r7 = r7.getResourceId()
            if (r7 != 0) goto L_0x007f
            com.transsnet.downloader.DownloadManagerApi r7 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r7 = r7.f2159e
            kotlin.jvm.internal.Intrinsics.e(r7)
            java.lang.String r7 = r7.getUrl()
        L_0x007f:
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r4 = r6.d(r7, r0)
            if (r4 != r1) goto L_0x008a
            return r1
        L_0x008a:
            com.transsion.baselib.db.audio.AudioBean r4 = (com.transsion.baselib.db.audio.AudioBean) r4
            if (r4 != 0) goto L_0x00b0
            com.transsnet.downloader.DownloadManagerApi r4 = r0.this$0
            jj.a r4 = r4.m0()
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r6 = r6.getUrl()
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r4 = r4.c(r6, r0)
            if (r4 != r1) goto L_0x00ac
            return r1
        L_0x00ac:
            r1 = r2
        L_0x00ad:
            com.transsion.baselib.db.audio.AudioBean r4 = (com.transsion.baselib.db.audio.AudioBean) r4
            r2 = r1
        L_0x00b0:
            r1 = 0
            if (r4 != 0) goto L_0x017c
            com.transsion.baselib.db.audio.AudioBean r4 = new com.transsion.baselib.db.audio.AudioBean
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r7 = r6.getUrl()
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r8 = r6.getCover()
            r9 = 0
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.e(r9)
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.Long r10 = r6.getSize()
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r11 = r6.getUrl()
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r12 = r6.getName()
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            if (r6 == 0) goto L_0x010b
            int r6 = r6.getSe()
            r25 = r6
            goto L_0x010d
        L_0x010b:
            r25 = r1
        L_0x010d:
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            if (r6 == 0) goto L_0x011c
            int r6 = r6.getEp()
            r26 = r6
            goto L_0x011e
        L_0x011c:
            r26 = r1
        L_0x011e:
            r27 = 262080(0x3ffc0, float:3.67252E-40)
            r28 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r6 = r6.getPostId()
            r4.setPostId(r6)
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r6 = r6.getResourceId()
            r4.setResourceId(r6)
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r6 = r6.getSubjectId()
            r4.setSubjectId(r6)
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.baselib.db.download.DownloadBean r6 = r6.f2159e
            kotlin.jvm.internal.Intrinsics.e(r6)
            java.lang.String r6 = r6.getGroupId()
            r4.setGroupId(r6)
        L_0x017c:
            com.transsnet.downloader.DownloadManagerApi r6 = r0.this$0
            com.transsion.room.api.IFloatingApi r6 = r6.p0()
            if (r6 == 0) goto L_0x018c
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            r7.<init>(r2)
            r6.a(r7, r4)
        L_0x018c:
            com.transsnet.downloader.DownloadManagerApi r2 = r0.this$0
            com.transsion.room.api.IAudioApi r2 = r2.o0()
            if (r2 == 0) goto L_0x0197
            com.transsion.room.api.IAudioApi.a.a(r2, r4, r1, r5, r3)
        L_0x0197:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.DownloadManagerApi$opnAudio$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadManagerApi$opnAudio$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

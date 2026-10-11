package com.transsnet.downloader.ugc.util;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil$openSubjectAudio$1", f = "UGCDownloadOpenUtil.kt", l = {78, 78}, m = "invokeSuspend")
/* compiled from: source */
final class UGCDownloadOpenUtil$openSubjectAudio$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ DownloadBean $item;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCDownloadOpenUtil$openSubjectAudio$1(DownloadBean downloadBean, AppCompatActivity appCompatActivity, Continuation<? super UGCDownloadOpenUtil$openSubjectAudio$1> continuation) {
        super(2, continuation);
        this.$item = downloadBean;
        this.$activity = appCompatActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCDownloadOpenUtil$openSubjectAudio$1(this.$item, this.$activity, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x012a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            r28 = this;
            r0 = r28
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L_0x0024
            if (r2 == r3) goto L_0x001e
            if (r2 != r4) goto L_0x0016
            kotlin.ResultKt.b(r29)
            r2 = r29
            goto L_0x0066
        L_0x0016:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x001e:
            kotlin.ResultKt.b(r29)
            r2 = r29
            goto L_0x004d
        L_0x0024:
            kotlin.ResultKt.b(r29)
            com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil r2 = com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil.f71823a
            com.transsnet.downloader.manager.g r5 = r2.l()
            com.transsion.baselib.db.download.DownloadBean r6 = r0.$item
            r5.k(r6)
            jj.a r2 = r2.k()
            com.transsion.baselib.db.download.DownloadBean r5 = r0.$item
            java.lang.String r5 = r5.getResourceId()
            if (r5 != 0) goto L_0x0044
            com.transsion.baselib.db.download.DownloadBean r5 = r0.$item
            java.lang.String r5 = r5.getUrl()
        L_0x0044:
            r0.label = r3
            java.lang.Object r2 = r2.d(r5, r0)
            if (r2 != r1) goto L_0x004d
            return r1
        L_0x004d:
            com.transsion.baselib.db.audio.AudioBean r2 = (com.transsion.baselib.db.audio.AudioBean) r2
            if (r2 != 0) goto L_0x0068
            com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil r2 = com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil.f71823a
            jj.a r2 = r2.k()
            com.transsion.baselib.db.download.DownloadBean r5 = r0.$item
            java.lang.String r5 = r5.getUrl()
            r0.label = r4
            java.lang.Object r2 = r2.c(r5, r0)
            if (r2 != r1) goto L_0x0066
            return r1
        L_0x0066:
            com.transsion.baselib.db.audio.AudioBean r2 = (com.transsion.baselib.db.audio.AudioBean) r2
        L_0x0068:
            if (r2 != 0) goto L_0x00e9
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r6 = r1.getUrl()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r7 = r1.getCover()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.Long r9 = r1.getSize()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r10 = r1.getUrl()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r11 = r1.getName()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r20 = r1.getSubjectId()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r19 = r1.getPostId()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            int r24 = r1.getSe()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            int r25 = r1.getEp()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r23 = r1.getSubjectName()
            com.transsion.baselib.db.audio.AudioBean r2 = new com.transsion.baselib.db.audio.AudioBean
            r5 = r2
            r12 = 0
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.e(r12)
            r26 = 106432(0x19fc0, float:1.49143E-40)
            r27 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r21 = 0
            r22 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r1 = r1.getPostId()
            r2.setPostId(r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r1 = r1.getResourceId()
            r2.setResourceId(r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r1 = r1.getSubjectId()
            r2.setSubjectId(r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r1 = r1.getGroupId()
            r2.setGroupId(r1)
        L_0x00e9:
            com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil r1 = com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil.f71823a
            com.transsion.room.api.IAudioApi r5 = r1.m()
            r6 = 0
            r7 = 0
            if (r5 == 0) goto L_0x011b
            boolean r5 = r5.f()
            if (r5 != r3) goto L_0x011b
            com.transsion.room.api.IAudioApi r3 = r1.m()
            if (r3 == 0) goto L_0x0104
            boolean r3 = r3.b(r2)
            goto L_0x0105
        L_0x0104:
            r3 = r7
        L_0x0105:
            if (r3 == 0) goto L_0x0111
            com.transsion.room.api.IAudioApi r3 = r1.m()
            if (r3 == 0) goto L_0x0124
            r3.pause()
            goto L_0x0124
        L_0x0111:
            com.transsion.room.api.IAudioApi r3 = r1.m()
            if (r3 == 0) goto L_0x0124
            com.transsion.room.api.IAudioApi.a.a(r3, r2, r7, r4, r6)
            goto L_0x0124
        L_0x011b:
            com.transsion.room.api.IAudioApi r3 = r1.m()
            if (r3 == 0) goto L_0x0124
            com.transsion.room.api.IAudioApi.a.a(r3, r2, r7, r4, r6)
        L_0x0124:
            com.transsion.room.api.IFloatingApi r1 = r1.n()
            if (r1 == 0) goto L_0x0134
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            androidx.appcompat.app.AppCompatActivity r4 = r0.$activity
            r3.<init>(r4)
            r1.a(r3, r2)
        L_0x0134:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil$openSubjectAudio$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCDownloadOpenUtil$openSubjectAudio$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

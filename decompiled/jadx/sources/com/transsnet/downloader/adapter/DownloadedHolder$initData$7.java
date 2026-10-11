package com.transsnet.downloader.adapter;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import n6.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.adapter.DownloadedHolder$initData$7", f = "DownloadedHolder.kt", l = {279}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadedHolder$initData$7 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $item;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ DownloadedHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadedHolder$initData$7(a aVar, DownloadedHolder downloadedHolder, int i11, Continuation<? super DownloadedHolder$initData$7> continuation) {
        super(2, continuation);
        this.$item = aVar;
        this.this$0 = downloadedHolder;
        this.$position = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadedHolder$initData$7(this.$item, this.this$0, this.$position, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0136  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            r27 = this;
            r0 = r27
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x001b
            if (r2 != r3) goto L_0x0013
            kotlin.ResultKt.b(r28)
            r2 = r28
            goto L_0x003d
        L_0x0013:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x001b:
            kotlin.ResultKt.b(r28)
            n6.a r2 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
            java.lang.String r2 = r2.getUrl()
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L_0x015b
            com.transsnet.downloader.adapter.DownloadedHolder r4 = r0.this$0
            jj.a r4 = r4.A()
            if (r4 == 0) goto L_0x0040
            r0.label = r3
            java.lang.Object r2 = r4.c(r2, r0)
            if (r2 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.transsion.baselib.db.audio.AudioBean r2 = (com.transsion.baselib.db.audio.AudioBean) r2
            goto L_0x0041
        L_0x0040:
            r2 = 0
        L_0x0041:
            if (r2 != 0) goto L_0x00c5
            com.transsion.baselib.db.audio.AudioBean r2 = new com.transsion.baselib.db.audio.AudioBean
            r4 = r2
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r5 = r1.getUrl()
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r6 = r1.getCover()
            r7 = 0
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.e(r7)
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.Long r8 = r1.getSize()
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r9 = r1.getPath()
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r10 = r1.getName()
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r22 = r1.getSubjectName()
            r25 = 917440(0xdffc0, float:1.285607E-39)
            r26 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r1 = r1.getPostId()
            r2.setPostId(r1)
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r1 = r1.getResourceId()
            r2.setResourceId(r1)
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r1 = r1.getSubjectId()
            r2.setSubjectId(r1)
            n6.a r1 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.String r1 = r1.getGroupId()
            r2.setGroupId(r1)
        L_0x00c5:
            lg.a$a r4 = lg.a.f27369a
            int r1 = r0.$position
            n6.a r5 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            java.lang.String r5 = r5.getName()
            n6.a r6 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6
            int r6 = r6.getAudioStatus()
            int r7 = r2.getStatus()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "registerAudioListener,adapterPosition = "
            r8.append(r9)
            r8.append(r1)
            java.lang.String r1 = ", name = "
            r8.append(r1)
            r8.append(r5)
            java.lang.String r1 = ", audioStatus = "
            r8.append(r1)
            r8.append(r6)
            java.lang.String r1 = ", status = "
            r8.append(r1)
            r8.append(r7)
            java.lang.String r6 = r8.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "audioPlay"
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            com.transsnet.downloader.adapter.DownloadedHolder r1 = r0.this$0
            com.transsion.room.api.IAudioApi r1 = r1.B()
            if (r1 == 0) goto L_0x0136
            boolean r1 = r1.b(r2)
            if (r1 != r3) goto L_0x0136
            com.transsnet.downloader.adapter.DownloadedHolder r1 = r0.this$0
            com.transsion.room.api.IAudioApi r1 = r1.B()
            if (r1 == 0) goto L_0x0136
            boolean r1 = r1.f()
            if (r1 != r3) goto L_0x0136
            r1 = 3
            r2.setStatus(r1)
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            r4.setAudioStatus(r1)
            goto L_0x0141
        L_0x0136:
            r1 = 4
            r2.setStatus(r1)
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            r4.setAudioStatus(r1)
        L_0x0141:
            com.transsnet.downloader.adapter.DownloadedHolder r1 = r0.this$0
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            r1.T(r4, r2)
            com.transsnet.downloader.adapter.DownloadedHolder r1 = r0.this$0
            java.lang.Long r4 = r2.getReadProcess()
            java.lang.Long r5 = r2.getDuration()
            int r2 = r2.getStatus()
            r1.P(r4, r5, r2, r3)
        L_0x015b:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.DownloadedHolder$initData$7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadedHolder$initData$7) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.audio.fragment;

import com.transsion.moviedetailapi.DownloadItem;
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
@DebugMetadata(c = "com.transsion.audio.fragment.SubjectListFragment$initView$1$3$onPlayItem$1", f = "SubjectListFragment.kt", l = {147}, m = "invokeSuspend")
/* compiled from: source */
final class SubjectListFragment$initView$1$3$onPlayItem$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadItem $download;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubjectListFragment$initView$1$3$onPlayItem$1(DownloadItem downloadItem, SubjectListFragment subjectListFragment, Continuation<? super SubjectListFragment$initView$1$3$onPlayItem$1> continuation) {
        super(2, continuation);
        this.$download = downloadItem;
        this.this$0 = subjectListFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubjectListFragment$initView$1$3$onPlayItem$1(this.$download, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            r31 = this;
            r0 = r31
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x001b
            if (r2 != r3) goto L_0x0013
            kotlin.ResultKt.b(r32)
            r2 = r32
            goto L_0x0038
        L_0x0013:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x001b:
            kotlin.ResultKt.b(r32)
            com.transsion.moviedetailapi.DownloadItem r2 = r0.$download
            java.lang.String r2 = r2.getUrl()
            r4 = 0
            if (r2 == 0) goto L_0x003b
            com.transsion.audio.fragment.SubjectListFragment r5 = r0.this$0
            jj.a r5 = r5.v0()
            if (r5 == 0) goto L_0x003b
            r0.label = r3
            java.lang.Object r2 = r5.c(r2, r0)
            if (r2 != r1) goto L_0x0038
            return r1
        L_0x0038:
            r4 = r2
            com.transsion.baselib.db.audio.AudioBean r4 = (com.transsion.baselib.db.audio.AudioBean) r4
        L_0x003b:
            r1 = 0
            java.lang.Class<com.transsion.room.api.IAudioApi> r5 = com.transsion.room.api.IAudioApi.class
            r6 = 3
            r7 = 0
            if (r4 == 0) goto L_0x00f1
            com.transsion.audio.player.AudioPlayer$a r8 = com.transsion.audio.player.AudioPlayer.f52190i
            com.transsion.audio.player.AudioPlayer r8 = r8.a()
            boolean r8 = r8.y(r4)
            if (r8 == 0) goto L_0x009e
            int r1 = r4.getStatus()
            if (r1 != r6) goto L_0x007a
            com.transsion.audio.fragment.SubjectListFragment r1 = r0.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f52177p
            r1.set(r3)
            r1 = 4
            r4.setStatus(r1)
            com.transsion.moviedetailapi.DownloadItem r2 = r0.$download
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)
            r2.setStatus(r1)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.Object r1 = com.therouter.TheRouter.d(r5, r1)
            com.transsion.room.api.IAudioApi r1 = (com.transsion.room.api.IAudioApi) r1
            if (r1 == 0) goto L_0x0173
            r1.stop()
            goto L_0x0173
        L_0x007a:
            com.transsion.audio.fragment.SubjectListFragment r1 = r0.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f52177p
            r1.set(r7)
            r4.setStatus(r6)
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
            r1.setStatus(r2)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.Object r1 = com.therouter.TheRouter.d(r5, r1)
            com.transsion.room.api.IAudioApi r1 = (com.transsion.room.api.IAudioApi) r1
            if (r1 == 0) goto L_0x0173
            r1.prepare()
            goto L_0x0173
        L_0x009e:
            java.lang.Long r8 = r4.getReadProcess()
            if (r8 == 0) goto L_0x00a9
            long r8 = r8.longValue()
            goto L_0x00aa
        L_0x00a9:
            r8 = r1
        L_0x00aa:
            java.lang.Long r10 = r4.getDuration()
            if (r10 == 0) goto L_0x00b5
            long r10 = r10.longValue()
            goto L_0x00b7
        L_0x00b5:
            r10 = -500(0xfffffffffffffe0c, double:NaN)
        L_0x00b7:
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 < 0) goto L_0x00bc
            goto L_0x00bd
        L_0x00bc:
            r3 = r7
        L_0x00bd:
            int r8 = r4.getStatus()
            r9 = 6
            if (r8 == r9) goto L_0x00c6
            if (r3 == 0) goto L_0x00cd
        L_0x00c6:
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.e(r1)
            r4.setReadProcess(r1)
        L_0x00cd:
            com.transsion.audio.fragment.SubjectListFragment r1 = r0.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f52177p
            r1.set(r7)
            r4.setStatus(r6)
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
            r1.setStatus(r2)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.Object r1 = com.therouter.TheRouter.d(r5, r1)
            com.transsion.room.api.IAudioApi r1 = (com.transsion.room.api.IAudioApi) r1
            if (r1 == 0) goto L_0x0173
            r1.d(r4, r7)
            goto L_0x0173
        L_0x00f1:
            com.transsion.baselib.db.audio.AudioBean r4 = new com.transsion.baselib.db.audio.AudioBean
            com.transsion.moviedetailapi.DownloadItem r3 = r0.$download
            java.lang.String r3 = r3.getUrl()
            if (r3 != 0) goto L_0x00fd
            java.lang.String r3 = ""
        L_0x00fd:
            r9 = r3
            com.transsion.audio.fragment.SubjectListFragment r3 = r0.this$0
            java.lang.String r10 = r3.f52162a
            java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.e(r1)
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.Long r12 = r1.getSize()
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.String r13 = r1.getUrl()
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.String r14 = r1.getName()
            java.lang.Integer r16 = kotlin.coroutines.jvm.internal.Boxing.d(r7)
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.String r21 = r1.getResourceId()
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.String r22 = r1.getPostId()
            com.transsion.audio.fragment.SubjectListFragment r1 = r0.this$0
            java.lang.String r23 = r1.f52164c
            com.transsion.audio.fragment.SubjectListFragment r1 = r0.this$0
            java.lang.String r24 = r1.f52165d
            com.transsion.audio.fragment.SubjectListFragment r1 = r0.this$0
            java.lang.String r26 = r1.f52166e
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            int r27 = r1.getSe()
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            int r28 = r1.getEp()
            r29 = 67328(0x10700, float:9.4347E-41)
            r30 = 0
            java.lang.String r15 = ""
            r17 = 0
            r18 = 0
            r19 = 0
            java.lang.String r20 = ""
            r25 = 0
            r8 = r4
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            com.transsion.moviedetailapi.DownloadItem r1 = r0.$download
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
            r1.setStatus(r2)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.Object r1 = com.therouter.TheRouter.d(r5, r1)
            com.transsion.room.api.IAudioApi r1 = (com.transsion.room.api.IAudioApi) r1
            if (r1 == 0) goto L_0x0173
            r1.d(r4, r7)
        L_0x0173:
            com.transsion.audio.fragment.SubjectListFragment r1 = r0.this$0
            com.transsion.moviedetailapi.DownloadItem r2 = r0.$download
            r1.H0(r2, r4)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.audio.fragment.SubjectListFragment$initView$1$3$onPlayItem$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubjectListFragment$initView$1$3$onPlayItem$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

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
@DebugMetadata(c = "com.transsnet.downloader.adapter.DownloadExpandAdapter$upDateAudioName$1", f = "DownloadExpandAdapter.kt", l = {226, 237}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadExpandAdapter$upDateAudioName$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $item;
    int label;
    final /* synthetic */ DownloadExpandAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadExpandAdapter$upDateAudioName$1(a aVar, DownloadExpandAdapter downloadExpandAdapter, Continuation<? super DownloadExpandAdapter$upDateAudioName$1> continuation) {
        super(2, continuation);
        this.$item = aVar;
        this.this$0 = downloadExpandAdapter;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadExpandAdapter$upDateAudioName$1(this.$item, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            r27 = this;
            r0 = r27
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0023
            if (r2 == r4) goto L_0x001d
            if (r2 != r3) goto L_0x0015
            kotlin.ResultKt.b(r28)
            goto L_0x00e3
        L_0x0015:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x001d:
            kotlin.ResultKt.b(r28)
            r2 = r28
            goto L_0x0045
        L_0x0023:
            kotlin.ResultKt.b(r28)
            n6.a r2 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
            java.lang.String r2 = r2.getUrl()
            boolean r5 = android.text.TextUtils.isEmpty(r2)
            if (r5 != 0) goto L_0x00e3
            com.transsnet.downloader.adapter.DownloadExpandAdapter r5 = r0.this$0
            jj.a r5 = r5.N1()
            if (r5 == 0) goto L_0x0048
            r0.label = r4
            java.lang.Object r2 = r5.c(r2, r0)
            if (r2 != r1) goto L_0x0045
            return r1
        L_0x0045:
            com.transsion.baselib.db.audio.AudioBean r2 = (com.transsion.baselib.db.audio.AudioBean) r2
            goto L_0x0049
        L_0x0048:
            r2 = 0
        L_0x0049:
            if (r2 != 0) goto L_0x00c7
            com.transsion.baselib.db.audio.AudioBean r2 = new com.transsion.baselib.db.audio.AudioBean
            r4 = r2
            n6.a r5 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            java.lang.String r5 = r5.getUrl()
            n6.a r6 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6
            java.lang.String r6 = r6.getCover()
            r7 = 0
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.e(r7)
            n6.a r8 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            java.lang.Long r8 = r8.getSize()
            n6.a r9 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r9 = (com.transsion.baselib.db.download.DownloadBean) r9
            java.lang.String r9 = r9.getPath()
            n6.a r10 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r10 = (com.transsion.baselib.db.download.DownloadBean) r10
            java.lang.String r10 = r10.getName()
            r25 = 1048512(0xfffc0, float:1.469278E-39)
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
            r22 = 0
            r23 = 0
            r24 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            java.lang.String r4 = r4.getPostId()
            r2.setPostId(r4)
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            java.lang.String r4 = r4.getResourceId()
            r2.setResourceId(r4)
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            java.lang.String r4 = r4.getSubjectId()
            r2.setSubjectId(r4)
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            java.lang.String r4 = r4.getGroupId()
            r2.setGroupId(r4)
        L_0x00c7:
            n6.a r4 = r0.$item
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            java.lang.String r4 = r4.getName()
            r2.setTitle(r4)
            com.transsnet.downloader.adapter.DownloadExpandAdapter r4 = r0.this$0
            jj.a r4 = r4.N1()
            if (r4 == 0) goto L_0x00e3
            r0.label = r3
            java.lang.Object r2 = r4.f(r2, r0)
            if (r2 != r1) goto L_0x00e3
            return r1
        L_0x00e3:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.DownloadExpandAdapter$upDateAudioName$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadExpandAdapter$upDateAudioName$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

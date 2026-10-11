package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadedBaseFragment$openMedia$1", f = "DownloadedBaseFragment.kt", l = {166, 166}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadedBaseFragment$openMedia$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $item;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadedBaseFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadedBaseFragment$openMedia$1(DownloadedBaseFragment downloadedBaseFragment, DownloadBean downloadBean, Continuation<? super DownloadedBaseFragment$openMedia$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadedBaseFragment;
        this.$item = downloadBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadedBaseFragment$openMedia$1(this.this$0, this.$item, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0064, code lost:
        if (r6 != null) goto L_0x008b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x01d9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            r31 = this;
            r1 = r31
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r1.label
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L_0x0036
            if (r2 == r3) goto L_0x0027
            if (r2 != r5) goto L_0x001f
            java.lang.Object r0 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            java.lang.Object r2 = r1.L$0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            kotlin.ResultKt.b(r32)
            r6 = r32
            goto L_0x0085
        L_0x001f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0027:
            java.lang.Object r2 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r6 = r1.L$0
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            kotlin.ResultKt.b(r32)
            r7 = r6
            r6 = r32
            goto L_0x0062
        L_0x0036:
            kotlin.ResultKt.b(r32)
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.transsnet.downloader.fragment.DownloadedBaseFragment r6 = r1.this$0
            jj.a r6 = r6.Q0()
            if (r6 == 0) goto L_0x0067
            com.transsion.baselib.db.download.DownloadBean r7 = r1.$item
            java.lang.String r7 = r7.getResourceId()
            if (r7 != 0) goto L_0x0054
            com.transsion.baselib.db.download.DownloadBean r7 = r1.$item
            java.lang.String r7 = r7.getUrl()
        L_0x0054:
            r1.L$0 = r2
            r1.L$1 = r2
            r1.label = r3
            java.lang.Object r6 = r6.d(r7, r1)
            if (r6 != r0) goto L_0x0061
            return r0
        L_0x0061:
            r7 = r2
        L_0x0062:
            com.transsion.baselib.db.audio.AudioBean r6 = (com.transsion.baselib.db.audio.AudioBean) r6
            if (r6 == 0) goto L_0x0068
            goto L_0x008b
        L_0x0067:
            r7 = r2
        L_0x0068:
            com.transsnet.downloader.fragment.DownloadedBaseFragment r6 = r1.this$0
            jj.a r6 = r6.Q0()
            if (r6 == 0) goto L_0x008a
            com.transsion.baselib.db.download.DownloadBean r8 = r1.$item
            java.lang.String r8 = r8.getUrl()
            r1.L$0 = r7
            r1.L$1 = r2
            r1.label = r5
            java.lang.Object r6 = r6.c(r8, r1)
            if (r6 != r0) goto L_0x0083
            return r0
        L_0x0083:
            r0 = r2
            r2 = r7
        L_0x0085:
            com.transsion.baselib.db.audio.AudioBean r6 = (com.transsion.baselib.db.audio.AudioBean) r6
            r7 = r2
            r2 = r0
            goto L_0x008b
        L_0x008a:
            r6 = r4
        L_0x008b:
            r2.element = r6
            T r0 = r7.element
            if (r0 != 0) goto L_0x0162
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.String r9 = r0.getUrl()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.String r10 = r0.getCover()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.Long r12 = r0.getSize()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.String r13 = r0.getPath()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.String r14 = r0.getName()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.String r23 = r0.getSubjectId()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.String r22 = r0.getPostId()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            int r27 = r0.getSe()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            int r28 = r0.getEp()
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            java.lang.String r26 = r0.getSubjectName()
            com.transsion.baselib.db.audio.AudioBean r0 = new com.transsion.baselib.db.audio.AudioBean
            r8 = r0
            r15 = 0
            java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.e(r15)
            r29 = 106432(0x19fc0, float:1.49143E-40)
            r30 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            r25 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r7.element = r0
            com.transsion.baselib.db.download.DownloadBean r2 = r1.$item
            java.lang.String r2 = r2.getPostId()
            r0.setPostId(r2)
            T r0 = r7.element
            com.transsion.baselib.db.audio.AudioBean r0 = (com.transsion.baselib.db.audio.AudioBean) r0
            com.transsion.baselib.db.download.DownloadBean r2 = r1.$item
            java.lang.String r2 = r2.getResourceId()
            r0.setResourceId(r2)
            T r0 = r7.element
            com.transsion.baselib.db.audio.AudioBean r0 = (com.transsion.baselib.db.audio.AudioBean) r0
            com.transsion.baselib.db.download.DownloadBean r2 = r1.$item
            java.lang.String r2 = r2.getSubjectId()
            r0.setSubjectId(r2)
            T r0 = r7.element
            com.transsion.baselib.db.audio.AudioBean r0 = (com.transsion.baselib.db.audio.AudioBean) r0
            com.transsion.baselib.db.download.DownloadBean r2 = r1.$item
            java.lang.String r2 = r2.getGroupId()
            r0.setGroupId(r2)
            com.transsion.baselib.db.download.DownloadBean r0 = r1.$item
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0146 }
            int r2 = r0.getEpse()     // Catch:{ all -> 0x0146 }
            r6 = 100
            if (r2 <= r6) goto L_0x0148
            int r2 = r0.getEpse()     // Catch:{ all -> 0x0146 }
            int r2 = r2 / r6
            int r0 = r0.getEpse()     // Catch:{ all -> 0x0146 }
            int r0 = r0 % r6
            T r6 = r7.element     // Catch:{ all -> 0x0146 }
            com.transsion.baselib.db.audio.AudioBean r6 = (com.transsion.baselib.db.audio.AudioBean) r6     // Catch:{ all -> 0x0146 }
            r6.setSe(r2)     // Catch:{ all -> 0x0146 }
            T r2 = r7.element     // Catch:{ all -> 0x0146 }
            com.transsion.baselib.db.audio.AudioBean r2 = (com.transsion.baselib.db.audio.AudioBean) r2     // Catch:{ all -> 0x0146 }
            r2.setEp(r0)     // Catch:{ all -> 0x0146 }
            goto L_0x0153
        L_0x0146:
            r0 = move-exception
            goto L_0x0159
        L_0x0148:
            T r2 = r7.element     // Catch:{ all -> 0x0146 }
            com.transsion.baselib.db.audio.AudioBean r2 = (com.transsion.baselib.db.audio.AudioBean) r2     // Catch:{ all -> 0x0146 }
            int r0 = r0.getEpse()     // Catch:{ all -> 0x0146 }
            r2.setEp(r0)     // Catch:{ all -> 0x0146 }
        L_0x0153:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0146 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0146 }
            goto L_0x0162
        L_0x0159:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x0162:
            T r0 = r7.element
            com.transsion.baselib.db.audio.AudioBean r0 = (com.transsion.baselib.db.audio.AudioBean) r0
            java.lang.String r0 = r0.getUrl()
            com.transsion.baselib.db.download.DownloadBean r2 = r1.$item
            java.lang.String r2 = r2.getPath()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
            if (r0 != 0) goto L_0x0183
            T r0 = r7.element
            com.transsion.baselib.db.audio.AudioBean r0 = (com.transsion.baselib.db.audio.AudioBean) r0
            com.transsion.baselib.db.download.DownloadBean r2 = r1.$item
            java.lang.String r2 = r2.getPath()
            r0.setUrl(r2)
        L_0x0183:
            com.transsnet.downloader.fragment.DownloadedBaseFragment r0 = r1.this$0
            com.transsion.room.api.IAudioApi r0 = r0.getMAudioApi()
            r2 = 0
            if (r0 == 0) goto L_0x01c2
            boolean r0 = r0.f()
            if (r0 != r3) goto L_0x01c2
            com.transsnet.downloader.fragment.DownloadedBaseFragment r0 = r1.this$0
            com.transsion.room.api.IAudioApi r0 = r0.getMAudioApi()
            if (r0 == 0) goto L_0x01a3
            T r3 = r7.element
            com.transsion.baselib.db.audio.AudioBean r3 = (com.transsion.baselib.db.audio.AudioBean) r3
            boolean r0 = r0.b(r3)
            goto L_0x01a4
        L_0x01a3:
            r0 = r2
        L_0x01a4:
            if (r0 == 0) goto L_0x01b2
            com.transsnet.downloader.fragment.DownloadedBaseFragment r0 = r1.this$0
            com.transsion.room.api.IAudioApi r0 = r0.getMAudioApi()
            if (r0 == 0) goto L_0x01d1
            r0.pause()
            goto L_0x01d1
        L_0x01b2:
            com.transsnet.downloader.fragment.DownloadedBaseFragment r0 = r1.this$0
            com.transsion.room.api.IAudioApi r0 = r0.getMAudioApi()
            if (r0 == 0) goto L_0x01d1
            T r3 = r7.element
            com.transsion.baselib.db.audio.AudioBean r3 = (com.transsion.baselib.db.audio.AudioBean) r3
            com.transsion.room.api.IAudioApi.a.a(r0, r3, r2, r5, r4)
            goto L_0x01d1
        L_0x01c2:
            com.transsnet.downloader.fragment.DownloadedBaseFragment r0 = r1.this$0
            com.transsion.room.api.IAudioApi r0 = r0.getMAudioApi()
            if (r0 == 0) goto L_0x01d1
            T r3 = r7.element
            com.transsion.baselib.db.audio.AudioBean r3 = (com.transsion.baselib.db.audio.AudioBean) r3
            com.transsion.room.api.IAudioApi.a.a(r0, r3, r2, r5, r4)
        L_0x01d1:
            com.transsnet.downloader.fragment.DownloadedBaseFragment r0 = r1.this$0
            com.transsion.room.api.IFloatingApi r0 = r0.getMFloatApi()
            if (r0 == 0) goto L_0x01f3
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            com.transsnet.downloader.fragment.DownloadedBaseFragment r3 = r1.this$0
            android.view.View r3 = r3.getView()
            if (r3 == 0) goto L_0x01e7
            android.content.Context r4 = r3.getContext()
        L_0x01e7:
            android.app.Activity r4 = (android.app.Activity) r4
            r2.<init>(r4)
            T r3 = r7.element
            com.transsion.baselib.db.audio.AudioBean r3 = (com.transsion.baselib.db.audio.AudioBean) r3
            r0.a(r2, r3)
        L_0x01f3:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadedBaseFragment$openMedia$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadedBaseFragment$openMedia$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

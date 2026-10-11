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
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadingListFragment$openAudio$1", f = "DownloadingListFragment.kt", l = {393, 393}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadingListFragment$openAudio$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $item;
    Object L$0;
    int label;
    final /* synthetic */ DownloadingListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadingListFragment$openAudio$1(DownloadingListFragment downloadingListFragment, DownloadBean downloadBean, Continuation<? super DownloadingListFragment$openAudio$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadingListFragment;
        this.$item = downloadBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadingListFragment$openAudio$1(this.this$0, this.$item, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0162  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            r29 = this;
            r0 = r29
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L_0x002e
            if (r2 == r3) goto L_0x0024
            if (r2 != r5) goto L_0x001c
            java.lang.Object r1 = r0.L$0
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
            kotlin.ResultKt.b(r30)
            r6 = r30
            goto L_0x0092
        L_0x001c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0024:
            java.lang.Object r2 = r0.L$0
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            kotlin.ResultKt.b(r30)
            r6 = r30
            goto L_0x0076
        L_0x002e:
            kotlin.ResultKt.b(r30)
            com.transsnet.downloader.fragment.DownloadingListFragment r2 = r0.this$0
            android.view.View r2 = r2.getView()
            if (r2 == 0) goto L_0x003e
            android.content.Context r2 = r2.getContext()
            goto L_0x003f
        L_0x003e:
            r2 = r4
        L_0x003f:
            boolean r6 = r2 instanceof androidx.appcompat.app.AppCompatActivity
            if (r6 == 0) goto L_0x0046
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            goto L_0x0047
        L_0x0046:
            r2 = r4
        L_0x0047:
            if (r2 != 0) goto L_0x004c
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x004c:
            com.transsnet.downloader.fragment.DownloadingListFragment r6 = r0.this$0
            com.transsnet.downloader.manager.g r6 = r6.Y0()
            com.transsion.baselib.db.download.DownloadBean r7 = r0.$item
            r6.k(r7)
            com.transsnet.downloader.fragment.DownloadingListFragment r6 = r0.this$0
            jj.a r6 = r6.X0()
            com.transsion.baselib.db.download.DownloadBean r7 = r0.$item
            java.lang.String r7 = r7.getResourceId()
            if (r7 != 0) goto L_0x006b
            com.transsion.baselib.db.download.DownloadBean r7 = r0.$item
            java.lang.String r7 = r7.getUrl()
        L_0x006b:
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.d(r7, r0)
            if (r6 != r1) goto L_0x0076
            return r1
        L_0x0076:
            com.transsion.baselib.db.audio.AudioBean r6 = (com.transsion.baselib.db.audio.AudioBean) r6
            if (r6 != 0) goto L_0x0095
            com.transsnet.downloader.fragment.DownloadingListFragment r6 = r0.this$0
            jj.a r6 = r6.X0()
            com.transsion.baselib.db.download.DownloadBean r7 = r0.$item
            java.lang.String r7 = r7.getUrl()
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r6 = r6.c(r7, r0)
            if (r6 != r1) goto L_0x0091
            return r1
        L_0x0091:
            r1 = r2
        L_0x0092:
            com.transsion.baselib.db.audio.AudioBean r6 = (com.transsion.baselib.db.audio.AudioBean) r6
            r2 = r1
        L_0x0095:
            if (r6 != 0) goto L_0x0118
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r7 = r1.getUrl()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r8 = r1.getCover()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.Long r10 = r1.getSize()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r11 = r1.getUrl()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r12 = r1.getName()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r21 = r1.getSubjectId()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r20 = r1.getPostId()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            int r25 = r1.getSe()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            int r26 = r1.getEp()
            com.transsion.baselib.db.download.DownloadBean r1 = r0.$item
            java.lang.String r24 = r1.getSubjectName()
            com.transsion.baselib.db.audio.AudioBean r1 = new com.transsion.baselib.db.audio.AudioBean
            r6 = r1
            r13 = 0
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.e(r13)
            r27 = 106432(0x19fc0, float:1.49143E-40)
            r28 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            com.transsion.baselib.db.download.DownloadBean r6 = r0.$item
            java.lang.String r6 = r6.getPostId()
            r1.setPostId(r6)
            com.transsion.baselib.db.download.DownloadBean r6 = r0.$item
            java.lang.String r6 = r6.getResourceId()
            r1.setResourceId(r6)
            com.transsion.baselib.db.download.DownloadBean r6 = r0.$item
            java.lang.String r6 = r6.getSubjectId()
            r1.setSubjectId(r6)
            com.transsion.baselib.db.download.DownloadBean r6 = r0.$item
            java.lang.String r6 = r6.getGroupId()
            r1.setGroupId(r6)
            r6 = r1
        L_0x0118:
            com.transsnet.downloader.fragment.DownloadingListFragment r1 = r0.this$0
            com.transsion.room.api.IAudioApi r1 = r1.getMAudioApi()
            r7 = 0
            if (r1 == 0) goto L_0x014f
            boolean r1 = r1.f()
            if (r1 != r3) goto L_0x014f
            com.transsnet.downloader.fragment.DownloadingListFragment r1 = r0.this$0
            com.transsion.room.api.IAudioApi r1 = r1.getMAudioApi()
            if (r1 == 0) goto L_0x0134
            boolean r1 = r1.b(r6)
            goto L_0x0135
        L_0x0134:
            r1 = r7
        L_0x0135:
            if (r1 == 0) goto L_0x0143
            com.transsnet.downloader.fragment.DownloadingListFragment r1 = r0.this$0
            com.transsion.room.api.IAudioApi r1 = r1.getMAudioApi()
            if (r1 == 0) goto L_0x015a
            r1.pause()
            goto L_0x015a
        L_0x0143:
            com.transsnet.downloader.fragment.DownloadingListFragment r1 = r0.this$0
            com.transsion.room.api.IAudioApi r1 = r1.getMAudioApi()
            if (r1 == 0) goto L_0x015a
            com.transsion.room.api.IAudioApi.a.a(r1, r6, r7, r5, r4)
            goto L_0x015a
        L_0x014f:
            com.transsnet.downloader.fragment.DownloadingListFragment r1 = r0.this$0
            com.transsion.room.api.IAudioApi r1 = r1.getMAudioApi()
            if (r1 == 0) goto L_0x015a
            com.transsion.room.api.IAudioApi.a.a(r1, r6, r7, r5, r4)
        L_0x015a:
            com.transsnet.downloader.fragment.DownloadingListFragment r1 = r0.this$0
            com.transsion.room.api.IFloatingApi r1 = r1.getMFloatApi()
            if (r1 == 0) goto L_0x016a
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r2)
            r1.a(r3, r6)
        L_0x016a:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadingListFragment$openAudio$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadingListFragment$openAudio$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

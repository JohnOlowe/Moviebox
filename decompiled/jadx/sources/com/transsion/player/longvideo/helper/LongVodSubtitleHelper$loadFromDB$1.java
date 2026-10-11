package com.transsion.player.longvideo.helper;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.helper.LongVodSubtitleHelper$loadFromDB$1", f = "LongVodSubtitleHelper.kt", l = {186, 189, 193, 201}, m = "invokeSuspend")
/* compiled from: source */
final class LongVodSubtitleHelper$loadFromDB$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $bean;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LongVodSubtitleHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVodSubtitleHelper$loadFromDB$1(DownloadBean downloadBean, LongVodSubtitleHelper longVodSubtitleHelper, Continuation<? super LongVodSubtitleHelper$loadFromDB$1> continuation) {
        super(2, continuation);
        this.$bean = downloadBean;
        this.this$0 = longVodSubtitleHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVodSubtitleHelper$loadFromDB$1(this.$bean, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0146 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r14.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L_0x003f
            if (r1 == r5) goto L_0x003b
            if (r1 == r4) goto L_0x002f
            if (r1 == r3) goto L_0x0022
            if (r1 != r2) goto L_0x001a
            kotlin.ResultKt.b(r15)
            goto L_0x0147
        L_0x001a:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0022:
            java.lang.Object r1 = r14.L$1
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.Object r3 = r14.L$0
            java.util.List r3 = (java.util.List) r3
            kotlin.ResultKt.b(r15)
            goto L_0x00b1
        L_0x002f:
            java.lang.Object r1 = r14.L$1
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            java.lang.Object r3 = r14.L$0
            java.util.List r3 = (java.util.List) r3
            kotlin.ResultKt.b(r15)
            goto L_0x0082
        L_0x003b:
            kotlin.ResultKt.b(r15)
            goto L_0x0057
        L_0x003f:
            kotlin.ResultKt.b(r15)
            com.transsion.subtitle.h$a r15 = com.transsion.subtitle.h.f2110a
            com.transsion.subtitle.h r15 = r15.b()
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$bean
            java.lang.String r1 = r1.getSubtitleResId()
            r14.label = r5
            java.lang.Object r15 = r15.a(r1, r14)
            if (r15 != r0) goto L_0x0057
            return r0
        L_0x0057:
            java.util.List r15 = (java.util.List) r15
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$bean
            boolean r1 = r1.isUGCVideo()
            if (r1 == 0) goto L_0x0091
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$bean
            java.lang.String r1 = r1.getUgcVideoCollectionId()
            if (r1 == 0) goto L_0x00bf
            com.transsion.baselib.db.download.DownloadBean r3 = r14.$bean
            com.transsion.player.longvideo.helper.LongVodSubtitleHelper r5 = r14.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r5 = r5.N()
            r14.L$0 = r15
            r14.L$1 = r3
            r14.label = r4
            java.lang.Object r1 = r5.c(r1, r14)
            if (r1 != r0) goto L_0x007e
            return r0
        L_0x007e:
            r13 = r3
            r3 = r15
            r15 = r1
            r1 = r13
        L_0x0082:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r15 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r15
            if (r15 == 0) goto L_0x008b
            java.lang.String r15 = r15.getSubtitleSelectId()
            goto L_0x008c
        L_0x008b:
            r15 = r6
        L_0x008c:
            r1.setSubtitleSelectId(r15)
        L_0x008f:
            r15 = r3
            goto L_0x00bf
        L_0x0091:
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$bean
            java.lang.String r1 = r1.getSubjectId()
            if (r1 == 0) goto L_0x00bf
            com.transsion.baselib.db.download.DownloadBean r4 = r14.$bean
            com.transsion.player.longvideo.helper.LongVodSubtitleHelper r5 = r14.this$0
            com.transsion.baselib.db.video.VideoDetailPlayDao r5 = r5.O()
            r14.L$0 = r15
            r14.L$1 = r4
            r14.label = r3
            java.lang.Object r1 = r5.c(r1, r14)
            if (r1 != r0) goto L_0x00ae
            return r0
        L_0x00ae:
            r3 = r15
            r15 = r1
            r1 = r4
        L_0x00b1:
            com.transsion.baselib.db.video.VideoDetailPlayBean r15 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r15
            if (r15 == 0) goto L_0x00ba
            java.lang.String r15 = r15.getSubtitleSelectId()
            goto L_0x00bb
        L_0x00ba:
            r15 = r6
        L_0x00bb:
            r1.setSubtitleSelectId(r15)
            goto L_0x008f
        L_0x00bf:
            com.transsion.player.longvideo.helper.LongVodSubtitleHelper r1 = r14.this$0
            com.transsion.player.longvideo.helper.x r1 = r1.f56831d
            com.transsion.baselib.db.download.DownloadBean r3 = r14.$bean
            java.lang.String r3 = r3.getSubtitleSelectId()
            r1.f(r3)
            lg.a$a r7 = lg.a.f27369a
            com.transsion.baselib.db.download.DownloadBean r1 = r14.$bean
            boolean r1 = r1.isUGCVideo()
            com.transsion.baselib.db.download.DownloadBean r3 = r14.$bean
            java.lang.String r3 = r3.getSubtitleSelectId()
            com.transsion.baselib.db.download.DownloadBean r4 = r14.$bean
            java.lang.String r4 = r4.getSubjectId()
            com.transsion.baselib.db.download.DownloadBean r5 = r14.$bean
            java.lang.String r5 = r5.getSubtitleResId()
            if (r15 == 0) goto L_0x00f3
            int r8 = r15.size()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r8)
            goto L_0x00f4
        L_0x00f3:
            r8 = r6
        L_0x00f4:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "loadFromDB ,isUGCVideo:"
            r9.append(r10)
            r9.append(r1)
            java.lang.String r1 = ",subtitleSelectId:"
            r9.append(r1)
            r9.append(r3)
            java.lang.String r1 = ", subjectId:"
            r9.append(r1)
            r9.append(r4)
            java.lang.String r1 = ", id:"
            r9.append(r1)
            r9.append(r5)
            java.lang.String r1 = ", size:"
            r9.append(r1)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            r11 = 4
            r12 = 0
            java.lang.String r8 = "LongVodPlayerView"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            kotlinx.coroutines.a2 r1 = kotlinx.coroutines.y0.c()
            com.transsion.player.longvideo.helper.LongVodSubtitleHelper$loadFromDB$1$3 r3 = new com.transsion.player.longvideo.helper.LongVodSubtitleHelper$loadFromDB$1$3
            com.transsion.player.longvideo.helper.LongVodSubtitleHelper r4 = r14.this$0
            com.transsion.baselib.db.download.DownloadBean r5 = r14.$bean
            r3.<init>(r15, r4, r5, r6)
            r14.L$0 = r6
            r14.L$1 = r6
            r14.label = r2
            java.lang.Object r15 = kotlinx.coroutines.i.g(r1, r3, r14)
            if (r15 != r0) goto L_0x0147
            return r0
        L_0x0147:
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.helper.LongVodSubtitleHelper$loadFromDB$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LongVodSubtitleHelper$loadFromDB$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

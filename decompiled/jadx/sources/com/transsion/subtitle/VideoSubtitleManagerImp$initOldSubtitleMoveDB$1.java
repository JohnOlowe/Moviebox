package com.transsion.subtitle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.subtitle.VideoSubtitleManagerImp$initOldSubtitleMoveDB$1", f = "VideoSubtitleManagerImp.kt", l = {372, 392, 445}, m = "invokeSuspend")
/* compiled from: source */
final class VideoSubtitleManagerImp$initOldSubtitleMoveDB$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VideoSubtitleManagerImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoSubtitleManagerImp$initOldSubtitleMoveDB$1(VideoSubtitleManagerImp videoSubtitleManagerImp, Continuation<? super VideoSubtitleManagerImp$initOldSubtitleMoveDB$1> continuation) {
        super(2, continuation);
        this.this$0 = videoSubtitleManagerImp;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoSubtitleManagerImp$initOldSubtitleMoveDB$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01ba  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0265  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x026c  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x026f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            r41 = this;
            r0 = r41
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0046
            if (r2 == r5) goto L_0x0040
            if (r2 == r4) goto L_0x002d
            if (r2 != r3) goto L_0x0025
            java.lang.Object r2 = r0.L$2
            com.transsion.subtitle_download.db.SubtitleDownloadTable r2 = (com.transsion.subtitle_download.db.SubtitleDownloadTable) r2
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r42)
        L_0x0022:
            r4 = r3
            goto L_0x0267
        L_0x0025:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x002d:
            java.lang.Object r2 = r0.L$2
            com.transsion.baselib.db.download.SubtitleBean r2 = (com.transsion.baselib.db.download.SubtitleBean) r2
            java.lang.Object r6 = r0.L$1
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.b(r42)
            r8 = r42
            goto L_0x00d5
        L_0x0040:
            kotlin.ResultKt.b(r42)
            r2 = r42
            goto L_0x0058
        L_0x0046:
            kotlin.ResultKt.b(r42)
            com.transsion.subtitle.VideoSubtitleManagerImp r2 = r0.this$0
            lj.v0 r2 = r2.A()
            r0.label = r5
            java.lang.Object r2 = r2.b(r0)
            if (r2 != r1) goto L_0x0058
            return r1
        L_0x0058:
            java.util.List r2 = (java.util.List) r2
            com.transsion.baselib.report.launch.b r6 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r6 = r6.b()
            java.lang.String r7 = "subtitle_old_db_move"
            r6.putBoolean(r7, r5)
            r6 = r2
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L_0x026f
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0072
            goto L_0x026f
        L_0x0072:
            java.util.Locale r6 = com.transsion.subtitle.helper.e.a()
            java.lang.String r6 = r6.getLanguage()
            kotlin.jvm.internal.Intrinsics.e(r6)
            boolean r7 = com.transsion.subtitle.helper.e.c(r6, r2)
            if (r7 != 0) goto L_0x008d
            java.lang.String r6 = "en"
            boolean r7 = com.transsion.subtitle.helper.e.c(r6, r2)
            if (r7 == 0) goto L_0x008c
            goto L_0x008d
        L_0x008c:
            r6 = 0
        L_0x008d:
            java.util.Iterator r2 = r2.iterator()
        L_0x0091:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x026c
            java.lang.Object r7 = r2.next()
            com.transsion.baselib.db.download.SubtitleBean r7 = (com.transsion.baselib.db.download.SubtitleBean) r7
            java.lang.String r8 = r7.getSubjectId()
            if (r8 == 0) goto L_0x0022
            int r8 = r8.length()
            if (r8 != 0) goto L_0x00ab
            goto L_0x0022
        L_0x00ab:
            com.transsnet.downloader.manager.DownloadEsHelper$a r8 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r8 = r8.a()
            java.lang.String r9 = r7.getSubjectId()
            kotlin.jvm.internal.Intrinsics.e(r9)
            int r10 = r7.getSe()
            int r11 = r7.getEp()
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r8.J(r9, r10, r11, r0)
            if (r8 != r1) goto L_0x00cf
            return r1
        L_0x00cf:
            r40 = r6
            r6 = r2
            r2 = r7
            r7 = r40
        L_0x00d5:
            com.transsion.baselib.db.download.DownloadBean r8 = (com.transsion.baselib.db.download.DownloadBean) r8
            if (r8 != 0) goto L_0x0103
            lg.a$a r8 = lg.a.f27369a
            com.transsion.baselib.report.a r9 = com.transsion.baselib.report.a.f52567a
            java.lang.String r9 = r9.a()
            com.transsion.subtitle.VideoSubtitleManagerImp r10 = r0.this$0
            java.lang.String r10 = r10.f2106d
            java.lang.String r2 = r2.getSubjectId()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = " 转移数据库,资源为空，subjectId:"
            r11.append(r10)
            r11.append(r2)
            java.lang.String r2 = r11.toString()
            r8.c(r9, r2, r5)
            goto L_0x0115
        L_0x0103:
            if (r7 == 0) goto L_0x0119
            java.lang.String r9 = r2.getLan()
            boolean r9 = kotlin.jvm.internal.Intrinsics.c(r7, r9)
            if (r9 != 0) goto L_0x0119
            boolean r9 = r2.isDownloaded()
            if (r9 == 0) goto L_0x0119
        L_0x0115:
            r2 = r6
            r6 = r7
            goto L_0x0091
        L_0x0119:
            boolean r9 = r8.isUGCVideo()
            r10 = 4
            if (r9 == 0) goto L_0x0122
            r13 = r10
            goto L_0x012b
        L_0x0122:
            boolean r9 = r8.isStream()
            if (r9 == 0) goto L_0x012a
            r13 = r4
            goto L_0x012b
        L_0x012a:
            r13 = r5
        L_0x012b:
            java.lang.String r12 = r2.getResourceId()
            java.lang.String r14 = r8.getSubtitleResId()
            boolean r9 = r8.isOutside()
            if (r9 == 0) goto L_0x0140
            java.lang.String r9 = r8.getPostIdNotNull()
        L_0x013d:
            r22 = r9
            goto L_0x014b
        L_0x0140:
            java.lang.String r9 = r8.getPostId()
            if (r9 != 0) goto L_0x013d
            java.lang.String r9 = r8.getResourceId()
            goto L_0x013d
        L_0x014b:
            java.lang.String r9 = r2.getUrl()
            java.lang.String r11 = ""
            if (r9 != 0) goto L_0x0156
            r17 = r11
            goto L_0x0158
        L_0x0156:
            r17 = r9
        L_0x0158:
            java.lang.String r31 = r2.getPath()
            java.lang.String r15 = r2.getLan()
            java.lang.String r16 = r2.getLanName()
            java.lang.String r23 = r2.getName()
            java.lang.Long r18 = r2.getSize()
            java.lang.String r9 = r8.getSubjectId()
            if (r9 != 0) goto L_0x0176
            java.lang.String r9 = r2.getSubjectId()
        L_0x0176:
            r24 = r9
            int r25 = r2.getEp()
            int r26 = r2.getSe()
            java.lang.String r9 = r8.getName()
            if (r9 != 0) goto L_0x0189
            r28 = r11
            goto L_0x018b
        L_0x0189:
            r28 = r9
        L_0x018b:
            int r9 = r2.getStatus()
            r11 = 5
            if (r9 == r5) goto L_0x01a0
            if (r9 == r4) goto L_0x019d
            if (r9 == r3) goto L_0x019a
            r9 = 0
        L_0x0197:
            r29 = r9
            goto L_0x01a2
        L_0x019a:
            r29 = r4
            goto L_0x01a2
        L_0x019d:
            r29 = r11
            goto L_0x01a2
        L_0x01a0:
            r9 = 6
            goto L_0x0197
        L_0x01a2:
            int r2 = r2.getType()
            if (r2 == r4) goto L_0x01ba
            if (r2 == r3) goto L_0x01b7
            if (r2 == r10) goto L_0x01b4
            if (r2 == r11) goto L_0x01b1
            r21 = r5
            goto L_0x01bc
        L_0x01b1:
            r21 = r11
            goto L_0x01bc
        L_0x01b4:
            r21 = r10
            goto L_0x01bc
        L_0x01b7:
            r21 = r3
            goto L_0x01bc
        L_0x01ba:
            r21 = r4
        L_0x01bc:
            java.lang.String r35 = r8.getUgcVideoId()
            java.lang.String r36 = r8.getUgcVideoCollectionId()
            java.lang.String r37 = r8.getOps()
            com.transsion.subtitle_download.db.SubtitleDownloadTable r2 = new com.transsion.subtitle_download.db.SubtitleDownloadTable
            r11 = r2
            r38 = 7635328(0x748180, float:1.0699373E-38)
            r39 = 0
            r19 = 0
            r20 = 0
            r27 = 0
            r30 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            com.transsion.subtitle.VideoSubtitleManagerImp r8 = r0.this$0
            lg.a$a r9 = lg.a.f27369a
            com.transsion.baselib.report.a r10 = com.transsion.baselib.report.a.f52567a
            java.lang.String r10 = r10.a()
            java.lang.String r8 = r8.f2106d
            java.lang.String r11 = r2.getName()
            java.lang.String r12 = r2.getSubjectId()
            int r13 = r2.getEp()
            int r14 = r2.getSe()
            java.lang.String r15 = r2.getLan()
            int r4 = r2.getType()
            int r3 = r2.getStatus()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r8)
            java.lang.String r8 = " 转移数据库,name = "
            r5.append(r8)
            r5.append(r11)
            java.lang.String r8 = " subjectId:"
            r5.append(r8)
            r5.append(r12)
            java.lang.String r8 = " ep:"
            r5.append(r8)
            r5.append(r13)
            java.lang.String r8 = " se:"
            r5.append(r8)
            r5.append(r14)
            java.lang.String r8 = "，subLan:"
            r5.append(r8)
            r5.append(r15)
            java.lang.String r8 = "，type:"
            r5.append(r8)
            r5.append(r4)
            java.lang.String r4 = "，status:"
            r5.append(r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4 = 1
            r9.c(r10, r3, r4)
            com.transsion.subtitle_download.SubtitleDownloadManager r3 = com.transsion.subtitle_download.SubtitleDownloadManager.f2118a
            r0.L$0 = r7
            r0.L$1 = r6
            r0.L$2 = r2
            r4 = 3
            r0.label = r4
            java.lang.Object r2 = r3.m(r2, r0)
            if (r2 != r1) goto L_0x0265
            return r1
        L_0x0265:
            r2 = r6
            r6 = r7
        L_0x0267:
            r3 = r4
            r4 = 2
            r5 = 1
            goto L_0x0091
        L_0x026c:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x026f:
            lg.a$a r1 = lg.a.f27369a
            com.transsion.baselib.report.a r2 = com.transsion.baselib.report.a.f52567a
            java.lang.String r2 = r2.a()
            com.transsion.subtitle.VideoSubtitleManagerImp r3 = r0.this$0
            java.lang.String r3 = r3.f2106d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = " 转移数据库, 原始数据库列表为空"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r4 = 1
            r1.c(r2, r3, r4)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.VideoSubtitleManagerImp$initOldSubtitleMoveDB$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoSubtitleManagerImp$initOldSubtitleMoveDB$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.videodetail;

import com.transsion.moviedetailapi.bean.ResourcesSeason;
import java.util.List;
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
@DebugMetadata(c = "com.transsion.videodetail.VideoDetailViewModel$fetchEpisodeMediaList$1", f = "VideoDetailViewModel.kt", l = {161, 169, 177, 196, 207}, m = "invokeSuspend")
/* compiled from: source */
final class VideoDetailViewModel$fetchEpisodeMediaList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ResourcesSeason> $seasons;
    final /* synthetic */ String $subjectId;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoDetailViewModel$fetchEpisodeMediaList$1(VideoDetailViewModel videoDetailViewModel, List<ResourcesSeason> list, String str, Continuation<? super VideoDetailViewModel$fetchEpisodeMediaList$1> continuation) {
        super(2, continuation);
        this.this$0 = videoDetailViewModel;
        this.$seasons = list;
        this.$subjectId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoDetailViewModel$fetchEpisodeMediaList$1(this.this$0, this.$seasons, this.$subjectId, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x04a5  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x04ac  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x04b1  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x04c4  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x053d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0238  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0293 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0294  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x02a4  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0326 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0327  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0395  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x03f2  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0405  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x046e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x046f  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x048d  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0499  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            r29 = this;
            r0 = r29
            r2 = 1
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r0.label
            java.lang.String r5 = ","
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 0
            if (r4 == 0) goto L_0x0153
            if (r4 == r2) goto L_0x0136
            if (r4 == r9) goto L_0x00fd
            if (r4 == r8) goto L_0x00c7
            if (r4 == r7) goto L_0x0079
            if (r4 != r6) goto L_0x0071
            int r4 = r0.I$3
            int r8 = r0.I$2
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r12 = r0.L$11
            androidx.lifecycle.b0 r12 = (androidx.lifecycle.b0) r12
            java.lang.Object r13 = r0.L$10
            com.transsion.videodetail.bean.VideoDetailMediaSource r13 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r13
            java.lang.Object r14 = r0.L$9
            com.transsion.videodetail.bean.VideoDetailMediaSource r14 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r14
            java.lang.Object r15 = r0.L$8
            java.lang.Integer r15 = (java.lang.Integer) r15
            java.lang.Object r7 = r0.L$7
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r6 = r0.L$6
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r1 = r0.L$5
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r11 = r0.L$4
            java.util.Map r11 = (java.util.Map) r11
            java.lang.Object r2 = r0.L$3
            com.transsion.moviedetailapi.bean.ResourcesSeason r2 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r2
            r17 = r1
            java.lang.Object r1 = r0.L$2
            java.util.List r1 = (java.util.List) r1
            r18 = r1
            java.lang.Object r1 = r0.L$1
            com.transsion.videodetail.VideoDetailViewModel r1 = (com.transsion.videodetail.VideoDetailViewModel) r1
            r19 = r1
            java.lang.Object r1 = r0.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r30)
            r16 = r5
            r5 = r3
            r3 = r1
            r1 = r17
            r17 = r15
            r15 = r14
            r14 = r13
            r13 = r11
            r11 = r6
            r6 = r19
            r19 = r2
            r2 = r30
            goto L_0x047b
        L_0x0071:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0079:
            int r1 = r0.I$4
            int r2 = r0.I$3
            int r4 = r0.I$2
            int r6 = r0.I$1
            int r7 = r0.I$0
            java.lang.Object r8 = r0.L$9
            androidx.lifecycle.b0 r8 = (androidx.lifecycle.b0) r8
            java.lang.Object r9 = r0.L$8
            com.transsion.videodetail.bean.VideoDetailMediaSource r9 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r9
            java.lang.Object r10 = r0.L$7
            com.transsion.videodetail.bean.VideoDetailMediaSource r10 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r10
            java.lang.Object r11 = r0.L$6
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r0.L$5
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r13 = r0.L$4
            java.util.Map r13 = (java.util.Map) r13
            java.lang.Object r14 = r0.L$3
            com.transsion.moviedetailapi.bean.ResourcesSeason r14 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r14
            java.lang.Object r15 = r0.L$2
            java.util.List r15 = (java.util.List) r15
            r17 = r1
            java.lang.Object r1 = r0.L$1
            com.transsion.videodetail.VideoDetailViewModel r1 = (com.transsion.videodetail.VideoDetailViewModel) r1
            r18 = r1
            java.lang.Object r1 = r0.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r30)
            r16 = r5
            r5 = r3
            r3 = r30
            r28 = r2
            r2 = r1
            r1 = r17
            r17 = r14
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r6
        L_0x00c2:
            r6 = r4
            r4 = r28
            goto L_0x054e
        L_0x00c7:
            java.lang.Object r1 = r0.L$10
            androidx.lifecycle.b0 r1 = (androidx.lifecycle.b0) r1
            java.lang.Object r2 = r0.L$9
            com.transsion.videodetail.bean.VideoDetailMediaSource r2 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r2
            java.lang.Object r4 = r0.L$8
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r6 = r0.L$7
            com.transsion.videodetail.bean.VideoDetailMediaSource r6 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r6
            java.lang.Object r7 = r0.L$6
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r11 = r0.L$5
            com.transsion.moviedetailapi.bean.ResourcesSeason r11 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r11
            java.lang.Object r12 = r0.L$4
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r13 = r0.L$3
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r14 = r0.L$2
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r15 = r0.L$1
            com.transsion.videodetail.VideoDetailViewModel r15 = (com.transsion.videodetail.VideoDetailViewModel) r15
            java.lang.Object r9 = r0.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.b(r30)
            r10 = r8
            r8 = r7
            r7 = r6
            r6 = r30
            goto L_0x0297
        L_0x00fd:
            int r1 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$9
            androidx.lifecycle.b0 r4 = (androidx.lifecycle.b0) r4
            java.lang.Object r6 = r0.L$8
            com.transsion.videodetail.bean.VideoDetailMediaSource r6 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r6
            java.lang.Object r7 = r0.L$7
            com.transsion.videodetail.bean.VideoDetailMediaSource r7 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r7
            java.lang.Object r9 = r0.L$6
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r11 = r0.L$5
            com.transsion.moviedetailapi.bean.ResourcesSeason r11 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r11
            java.lang.Object r12 = r0.L$4
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r13 = r0.L$3
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r14 = r0.L$2
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r15 = r0.L$1
            com.transsion.videodetail.VideoDetailViewModel r15 = (com.transsion.videodetail.VideoDetailViewModel) r15
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r30)
            r20 = r4
            r10 = r9
            r4 = 2
            r9 = r8
            r8 = r7
            r7 = r30
            goto L_0x032b
        L_0x0136:
            java.lang.Object r1 = r0.L$4
            androidx.lifecycle.b0 r1 = (androidx.lifecycle.b0) r1
            java.lang.Object r2 = r0.L$3
            com.transsion.videodetail.bean.VideoDetailMediaSource r2 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r2
            java.lang.Object r3 = r0.L$2
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r4 = r0.L$1
            com.transsion.videodetail.bean.VideoDetailMediaSource r4 = (com.transsion.videodetail.bean.VideoDetailMediaSource) r4
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.b(r30)
            r7 = r5
            r5 = r2
            r2 = r30
            goto L_0x01d2
        L_0x0153:
            kotlin.ResultKt.b(r30)
            com.transsion.videodetail.VideoDetailViewModel r1 = r0.this$0
            androidx.lifecycle.b0 r1 = r1.f69750d
            java.util.List<com.transsion.moviedetailapi.bean.ResourcesSeason> r2 = r0.$seasons
            if (r2 == 0) goto L_0x05d0
            java.lang.String r4 = r0.$subjectId
            com.transsion.videodetail.VideoDetailViewModel r6 = r0.this$0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            boolean r8 = r2.isEmpty()
            if (r8 == 0) goto L_0x0174
            kotlin.Unit r2 = kotlin.Unit.f74408a
        L_0x0171:
            r11 = r7
            goto L_0x05d1
        L_0x0174:
            int r8 = r2.size()
            r9 = 1
            if (r8 != r9) goto L_0x01df
            java.lang.Object r8 = r2.get(r10)
            com.transsion.moviedetailapi.bean.ResourcesSeason r8 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r8
            int r9 = r8.getSe()
            if (r9 != 0) goto L_0x01df
            int r8 = r8.getMaxEp()
            if (r8 != 0) goto L_0x01df
            com.transsion.videodetail.bean.VideoDetailMediaSource r5 = new com.transsion.videodetail.bean.VideoDetailMediaSource
            java.lang.Object r2 = r2.get(r10)
            com.transsion.moviedetailapi.bean.ResourcesSeason r2 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r2
            com.transsion.baselib.db.download.VipInfo r24 = r2.getVipInfo()
            r25 = 8
            r26 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r19 = r5
            r20 = r4
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            com.transsnet.downloader.manager.p$a r2 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r6 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r2 = r2.a(r6)
            int r6 = r5.getSe()
            int r8 = r5.getEp()
            r0.L$0 = r7
            r0.L$1 = r5
            r0.L$2 = r7
            r0.L$3 = r5
            r0.L$4 = r1
            r9 = 1
            r0.label = r9
            java.lang.Object r2 = r2.u(r4, r6, r8, r0)
            if (r2 != r3) goto L_0x01d0
            return r3
        L_0x01d0:
            r4 = r5
            r3 = r7
        L_0x01d2:
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
            r5.setDownloadBean(r2)
            boolean r2 = r3.add(r4)
            kotlin.coroutines.jvm.internal.Boxing.a(r2)
            goto L_0x0171
        L_0x01df:
            java.util.Iterator r8 = r2.iterator()
        L_0x01e3:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0350
            java.lang.Object r9 = r8.next()
            com.transsion.moviedetailapi.bean.ResourcesSeason r9 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r9
            java.lang.String r11 = r9.getAllEp()
            if (r11 == 0) goto L_0x01fb
            int r11 = r11.length()
            if (r11 != 0) goto L_0x01fe
        L_0x01fb:
            r10 = 3
            goto L_0x02b6
        L_0x01fe:
            java.lang.String r19 = r9.getAllEp()
            if (r19 == 0) goto L_0x02b4
            java.lang.String[] r20 = new java.lang.String[]{r5}
            r23 = 6
            r24 = 0
            r21 = 0
            r22 = 0
            java.util.List r11 = kotlin.text.StringsKt.S0(r19, r20, r21, r22, r23, r24)
            if (r11 == 0) goto L_0x02b4
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r14 = r2
            r15 = r6
            r12 = r8
            r28 = r9
            r9 = r4
            r4 = r7
            r7 = r11
            r11 = r28
        L_0x0226:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L_0x02a8
            java.lang.Object r2 = r7.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Integer r2 = kotlin.text.StringsKt.v(r2)
            if (r2 == 0) goto L_0x02a4
            int r22 = r2.intValue()
            com.transsion.videodetail.bean.VideoDetailMediaSource r2 = new com.transsion.videodetail.bean.VideoDetailMediaSource
            int r21 = r11.getSe()
            com.transsion.baselib.db.download.VipInfo r24 = r11.getVipInfo()
            r25 = 8
            r26 = 0
            r23 = 0
            r19 = r2
            r20 = r9
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            int r6 = r2.getEp()
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
            java.lang.String r6 = r15.o(r6)
            r2.setName(r6)
            com.transsnet.downloader.manager.p$a r6 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r8 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r6 = r6.a(r8)
            int r8 = r2.getSe()
            int r13 = r2.getEp()
            r0.L$0 = r9
            r0.L$1 = r15
            r0.L$2 = r14
            r0.L$3 = r4
            r0.L$4 = r12
            r0.L$5 = r11
            r0.L$6 = r7
            r0.L$7 = r2
            r0.L$8 = r4
            r0.L$9 = r2
            r0.L$10 = r1
            r10 = 3
            r0.label = r10
            java.lang.Object r6 = r6.u(r9, r8, r13, r0)
            if (r6 != r3) goto L_0x0294
            return r3
        L_0x0294:
            r13 = r4
            r8 = r7
            r7 = r2
        L_0x0297:
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6
            r2.setDownloadBean(r6)
            r4.add(r7)
            kotlin.Unit r2 = kotlin.Unit.f74408a
            r7 = r8
            r4 = r13
            goto L_0x02a5
        L_0x02a4:
            r10 = 3
        L_0x02a5:
            r10 = 0
            goto L_0x0226
        L_0x02a8:
            r10 = 3
            kotlin.Unit r2 = kotlin.Unit.f74408a
            r7 = r4
            r4 = r9
            r8 = r12
            r2 = r14
            r6 = r15
        L_0x02b0:
            r9 = 2
            r10 = 1
            goto L_0x034d
        L_0x02b4:
            r10 = 3
            goto L_0x02b0
        L_0x02b6:
            int r11 = r9.getMaxEp()
            r12 = 1
            if (r12 > r11) goto L_0x0349
            r14 = r2
            r15 = r6
            r12 = r8
            r2 = 1
            r8 = r4
            r4 = r1
            r1 = r11
            r11 = r9
            r9 = r7
        L_0x02c6:
            com.transsion.videodetail.bean.VideoDetailMediaSource r6 = new com.transsion.videodetail.bean.VideoDetailMediaSource
            int r22 = r11.getSe()
            com.transsion.baselib.db.download.VipInfo r25 = r11.getVipInfo()
            r26 = 8
            r27 = 0
            r24 = 0
            r20 = r6
            r21 = r8
            r23 = r2
            r20.<init>(r21, r22, r23, r24, r25, r26, r27)
            int r7 = r6.getEp()
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.d(r7)
            java.lang.String r7 = r15.o(r7)
            r6.setName(r7)
            com.transsnet.downloader.manager.p$a r7 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r13 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r7 = r7.a(r13)
            int r13 = r6.getSe()
            int r10 = r6.getEp()
            r0.L$0 = r8
            r0.L$1 = r15
            r0.L$2 = r14
            r0.L$3 = r9
            r0.L$4 = r12
            r0.L$5 = r11
            r0.L$6 = r9
            r0.L$7 = r6
            r0.L$8 = r6
            r0.L$9 = r4
            r20 = r4
            r4 = 0
            r0.L$10 = r4
            r0.I$0 = r2
            r0.I$1 = r1
            r4 = 2
            r0.label = r4
            java.lang.Object r7 = r7.u(r8, r13, r10, r0)
            if (r7 != r3) goto L_0x0327
            return r3
        L_0x0327:
            r10 = r9
            r13 = r10
            r9 = r8
            r8 = r6
        L_0x032b:
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            r6.setDownloadBean(r7)
            r10.add(r8)
            r10 = 1
            if (r2 == r1) goto L_0x033d
            int r2 = r2 + r10
            r8 = r9
            r9 = r13
            r4 = r20
            r10 = 3
            goto L_0x02c6
        L_0x033d:
            r8 = r12
            r7 = r13
            r2 = r14
            r6 = r15
            r1 = r20
            r28 = r9
            r9 = r4
            r4 = r28
            goto L_0x034b
        L_0x0349:
            r10 = r12
            r9 = 2
        L_0x034b:
            kotlin.Unit r11 = kotlin.Unit.f74408a
        L_0x034d:
            r10 = 0
            goto L_0x01e3
        L_0x0350:
            r10 = 1
            int r8 = r2.size()
            if (r8 != r10) goto L_0x05cc
            java.lang.Object r8 = kotlin.collections.CollectionsKt.i0(r2)
            com.transsion.moviedetailapi.bean.ResourcesSeason r8 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r8
            int r8 = r8.getMaxEp()
            r9 = 50
            if (r8 <= r9) goto L_0x05cc
            java.lang.Object r2 = kotlin.collections.CollectionsKt.i0(r2)
            com.transsion.moviedetailapi.bean.ResourcesSeason r2 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r2
            int r8 = r2.getMaxEp()
            int r8 = r8 + 49
            int r8 = r8 / r9
            lg.a$a r10 = lg.a.f27369a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r11 = "--------单季超过50集, titleCount:"
            r9.append(r11)
            r9.append(r8)
            java.lang.String r12 = r9.toString()
            r14 = 4
            r15 = 0
            java.lang.String r11 = "VideoDetailEpisode"
            r13 = 0
            lg.a.C0299a.v(r10, r11, r12, r13, r14, r15)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r10 = 0
        L_0x0393:
            if (r10 >= r8) goto L_0x05cc
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r12 = 50
            int r13 = r10 * 50
            r14 = 1
            int r15 = r13 + 1
            int r13 = r13 + r12
            int r14 = r2.getMaxEp()
            int r13 = kotlin.ranges.RangesKt.i(r13, r14)
            java.lang.String r14 = r2.getAllEp()
            if (r14 == 0) goto L_0x03b6
            int r14 = r14.length()
            if (r14 != 0) goto L_0x03bb
        L_0x03b6:
            r16 = r5
            r5 = r3
            goto L_0x04c2
        L_0x03bb:
            java.lang.String r17 = r2.getAllEp()
            kotlin.jvm.internal.Intrinsics.e(r17)
            java.lang.String[] r18 = new java.lang.String[]{r5}
            r21 = 6
            r22 = 0
            r19 = 0
            r20 = 0
            java.util.List r14 = kotlin.text.StringsKt.S0(r17, r18, r19, r20, r21, r22)
            java.util.Iterator r14 = r14.iterator()
            r28 = r15
            r15 = r1
            r1 = r4
            r4 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r8 = r28
        L_0x03e0:
            boolean r16 = r14.hasNext()
            if (r16 == 0) goto L_0x04b1
            java.lang.Object r16 = r14.next()
            java.lang.String r16 = (java.lang.String) r16
            java.lang.Integer r12 = kotlin.text.StringsKt.v(r16)
            if (r12 == 0) goto L_0x04ac
            r16 = r5
            kotlin.ranges.IntRange r5 = new kotlin.ranges.IntRange
            r5.<init>(r8, r4)
            r25 = r3
            int r3 = r12.intValue()
            boolean r3 = r5.o(r3)
            if (r3 == 0) goto L_0x048d
            com.transsion.videodetail.bean.VideoDetailMediaSource r3 = new com.transsion.videodetail.bean.VideoDetailMediaSource
            int r19 = r2.getSe()
            int r20 = r12.intValue()
            com.transsion.baselib.db.download.VipInfo r22 = r2.getVipInfo()
            r23 = 8
            r24 = 0
            r21 = 0
            r17 = r3
            r18 = r1
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)
            java.lang.String r5 = r6.o(r12)
            r3.setName(r5)
            com.transsnet.downloader.manager.p$a r5 = com.transsnet.downloader.manager.p.f71502a
            r17 = r4
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r4 = r5.a(r4)
            int r5 = r3.getSe()
            r18 = r4
            int r4 = r12.intValue()
            r0.L$0 = r1
            r0.L$1 = r6
            r0.L$2 = r7
            r0.L$3 = r2
            r0.L$4 = r13
            r0.L$5 = r11
            r0.L$6 = r11
            r0.L$7 = r14
            r0.L$8 = r12
            r0.L$9 = r3
            r0.L$10 = r3
            r0.L$11 = r15
            r0.I$0 = r10
            r0.I$1 = r9
            r0.I$2 = r8
            r19 = r2
            r2 = r17
            r0.I$3 = r2
            r2 = 5
            r0.label = r2
            r2 = r18
            java.lang.Object r2 = r2.u(r1, r5, r4, r0)
            r5 = r25
            if (r2 != r5) goto L_0x046f
            return r5
        L_0x046f:
            r18 = r7
            r7 = r14
            r4 = r17
            r14 = r3
            r17 = r12
            r12 = r15
            r15 = r14
            r3 = r1
            r1 = r11
        L_0x047b:
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
            r14.setDownloadBean(r2)
            r1.add(r15)
            r1 = r3
            r14 = r7
            r15 = r12
            r12 = r17
            r7 = r18
            r2 = r19
            goto L_0x0493
        L_0x048d:
            r19 = r2
            r17 = r4
            r5 = r25
        L_0x0493:
            int r3 = r12.intValue()
            if (r3 <= r4) goto L_0x04a5
            r28 = r4
            r4 = r1
            r1 = r15
            r15 = r8
            r8 = r10
            r10 = r9
            r9 = r13
            r13 = r28
            goto L_0x0575
        L_0x04a5:
            r3 = r5
            r5 = r16
        L_0x04a8:
            r12 = 50
            goto L_0x03e0
        L_0x04ac:
            r19 = r2
            r17 = r4
            goto L_0x04a8
        L_0x04b1:
            r19 = r2
            r17 = r4
            r16 = r5
            r4 = r1
            r5 = r3
            r1 = r15
            r15 = r8
            r8 = r10
            r10 = r9
            r9 = r13
            r13 = r17
            goto L_0x0575
        L_0x04c2:
            if (r15 > r13) goto L_0x0575
            r14 = r2
            r3 = r7
            r7 = r8
            r2 = r13
            r8 = r1
            r1 = r4
            r13 = r9
            r4 = r15
        L_0x04cc:
            com.transsion.videodetail.bean.VideoDetailMediaSource r9 = new com.transsion.videodetail.bean.VideoDetailMediaSource
            int r19 = r14.getSe()
            com.transsion.baselib.db.download.VipInfo r22 = r14.getVipInfo()
            r23 = 8
            r24 = 0
            r21 = 0
            r17 = r9
            r18 = r1
            r20 = r15
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)
            int r12 = r9.getEp()
            java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.d(r12)
            java.lang.String r12 = r6.o(r12)
            r9.setName(r12)
            com.transsnet.downloader.manager.p$a r12 = com.transsnet.downloader.manager.p.f71502a
            r25 = r5
            android.app.Application r5 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r5 = r12.a(r5)
            int r12 = r9.getSe()
            r17 = r5
            int r5 = r9.getEp()
            r0.L$0 = r1
            r0.L$1 = r6
            r0.L$2 = r3
            r0.L$3 = r14
            r0.L$4 = r13
            r0.L$5 = r11
            r0.L$6 = r11
            r0.L$7 = r9
            r0.L$8 = r9
            r0.L$9 = r8
            r18 = r3
            r3 = 0
            r0.L$10 = r3
            r0.L$11 = r3
            r0.I$0 = r7
            r0.I$1 = r10
            r0.I$2 = r4
            r0.I$3 = r2
            r0.I$4 = r15
            r3 = 4
            r0.label = r3
            r3 = r17
            java.lang.Object r3 = r3.u(r1, r12, r5, r0)
            r5 = r25
            if (r3 != r5) goto L_0x053d
            return r5
        L_0x053d:
            r12 = r11
            r17 = r14
            r11 = r10
            r14 = r13
            r10 = r9
            r13 = r12
            r28 = r2
            r2 = r1
            r1 = r15
            r15 = r18
            r18 = r6
            goto L_0x00c2
        L_0x054e:
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            r9.setDownloadBean(r3)
            r13.add(r10)
            if (r1 == r4) goto L_0x0568
            r3 = 1
            int r1 = r1 + r3
            r10 = r11
            r11 = r12
            r13 = r14
            r3 = r15
            r14 = r17
            r15 = r1
            r1 = r2
            r2 = r4
            r4 = r6
            r6 = r18
            goto L_0x04cc
        L_0x0568:
            r13 = r4
            r1 = r8
            r10 = r11
            r11 = r12
            r9 = r14
            r4 = r2
            r8 = r7
            r7 = r15
            r2 = r17
            r15 = r6
            r6 = r18
        L_0x0575:
            lg.a$a r17 = lg.a.f27369a
            int r3 = r11.size()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r14 = "--------title:"
            r12.append(r14)
            r12.append(r15)
            java.lang.String r14 = "-"
            r12.append(r14)
            r12.append(r13)
            java.lang.String r0 = ", list:"
            r12.append(r0)
            r12.append(r3)
            java.lang.String r19 = r12.toString()
            r21 = 4
            r22 = 0
            java.lang.String r18 = "VideoDetailEpisode"
            r20 = 0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r15)
            r0.append(r14)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            r9.put(r0, r11)
            androidx.lifecycle.b0 r0 = r6.f69751e
            r0.q(r9)
            r0 = 1
            int r10 = r10 + r0
            r0 = r29
            r3 = r5
            r5 = r16
            goto L_0x0393
        L_0x05cc:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            goto L_0x0171
        L_0x05d0:
            r11 = 0
        L_0x05d1:
            r1.q(r11)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.VideoDetailViewModel$fetchEpisodeMediaList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoDetailViewModel$fetchEpisodeMediaList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

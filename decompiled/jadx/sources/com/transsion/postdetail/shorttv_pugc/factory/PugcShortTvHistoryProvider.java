package com.transsion.postdetail.shorttv_pugc.factory;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import st.f;

/* compiled from: source */
public final class PugcShortTvHistoryProvider implements f {
    public Object a(String str, List list, Continuation continuation) {
        if (list.isEmpty()) {
            return Unit.f74408a;
        }
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Object a12 = g1Var.b(a11).B1().a(str, list, continuation);
        if (a12 == IntrinsicsKt.f()) {
            return a12;
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(com.transsion.shorttv_pugc.ShorttvModel.UGCVideo r58, long r59, kotlin.coroutines.Continuation r61) {
        /*
            r57 = this;
            r0 = r61
            boolean r1 = r0 instanceof com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$saveHistory$1
            if (r1 == 0) goto L_0x0018
            r1 = r0
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$saveHistory$1 r1 = (com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$saveHistory$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0018
            int r2 = r2 - r3
            r1.label = r2
            r2 = r57
        L_0x0016:
            r11 = r1
            goto L_0x0020
        L_0x0018:
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$saveHistory$1 r1 = new com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$saveHistory$1
            r2 = r57
            r1.<init>(r2, r0)
            goto L_0x0016
        L_0x0020:
            java.lang.Object r0 = r11.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r11.label
            r4 = 3
            r5 = 2
            java.lang.String r6 = "getApp(...)"
            r12 = 1
            r7 = 0
            if (r3 == 0) goto L_0x005b
            if (r3 == r12) goto L_0x0044
            if (r3 == r5) goto L_0x003f
            if (r3 != r4) goto L_0x0037
            goto L_0x003f
        L_0x0037:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003f:
            kotlin.ResultKt.b(r0)
            goto L_0x0182
        L_0x0044:
            long r8 = r11.J$0
            java.lang.Object r3 = r11.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r10 = r11.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r13 = r11.L$0
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r13 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r13
            kotlin.ResultKt.b(r0)
            r15 = r3
            r17 = r8
            r16 = r10
            goto L_0x00af
        L_0x005b:
            kotlin.ResultKt.b(r0)
            java.lang.String r0 = r58.getUgcVideoId()
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection r3 = r58.getBelongToCollection()
            if (r3 == 0) goto L_0x006d
            java.lang.String r3 = r3.getCollectionId()
            goto L_0x006e
        L_0x006d:
            r3 = r7
        L_0x006e:
            if (r0 == 0) goto L_0x01a5
            int r8 = r0.length()
            if (r8 != 0) goto L_0x0078
            goto L_0x01a5
        L_0x0078:
            if (r3 == 0) goto L_0x01a5
            int r8 = r3.length()
            if (r8 != 0) goto L_0x0082
            goto L_0x01a5
        L_0x0082:
            com.transsion.baselib.db.AppDatabase$g1 r8 = com.transsion.baselib.db.AppDatabase.f1616p
            android.app.Application r9 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r9, r6)
            com.transsion.baselib.db.AppDatabase r8 = r8.b(r9)
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r8 = r8.C1()
            r9 = r58
            r11.L$0 = r9
            r11.L$1 = r0
            r11.L$2 = r3
            r13 = r59
            r11.J$0 = r13
            r11.label = r12
            java.lang.Object r8 = r8.c(r3, r11)
            if (r8 != r1) goto L_0x00a8
            return r1
        L_0x00a8:
            r16 = r0
            r15 = r3
            r0 = r8
            r17 = r13
            r13 = r9
        L_0x00af:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r0 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r0
            if (r0 != 0) goto L_0x0154
            long r3 = r13.getDurationMillis()
            java.lang.String r19 = r13.getTitle()
            long r28 = java.lang.System.currentTimeMillis()
            com.transsion.shorttv_pugc.bean.Cover r0 = r13.getCover()
            if (r0 == 0) goto L_0x00cc
            java.lang.String r0 = r0.getUrl()
            r20 = r0
            goto L_0x00ce
        L_0x00cc:
            r20 = r7
        L_0x00ce:
            com.transsion.shorttv_pugc.bean.Cover r0 = r13.getCover()
            if (r0 == 0) goto L_0x00db
            java.lang.String r0 = r0.getThumbnail()
            r21 = r0
            goto L_0x00dd
        L_0x00db:
            r21 = r7
        L_0x00dd:
            java.lang.String r23 = r13.getCategory()
            com.transsion.baselib.utils.PlayMode r0 = com.transsion.baselib.utils.PlayMode.STREAM
            java.lang.String r36 = r0.getValue()
            java.lang.String r47 = r13.getOps()
            int r22 = r13.getEp()
            ak.o r0 = ak.o.f50104a
            java.lang.String r53 = r0.d()
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r0 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean
            r14 = r0
            java.lang.Long r31 = kotlin.coroutines.jvm.internal.Boxing.e(r3)
            r55 = 7
            r56 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r30 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r54 = -537415936(0xffffffffdff7af00, float:-3.5694968E19)
            r14.<init>(r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56)
            com.transsion.baselib.db.AppDatabase$g1 r3 = com.transsion.baselib.db.AppDatabase.f1616p
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r4, r6)
            com.transsion.baselib.db.AppDatabase r3 = r3.b(r4)
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r3 = r3.C1()
            r11.L$0 = r7
            r11.L$1 = r7
            r11.L$2 = r7
            r11.label = r5
            java.lang.Object r0 = r3.n(r0, r11)
            if (r0 != r1) goto L_0x0182
            return r1
        L_0x0154:
            com.transsion.baselib.db.AppDatabase$g1 r0 = com.transsion.baselib.db.AppDatabase.f1616p
            android.app.Application r3 = com.blankj.utilcode.util.Utils.a()
            kotlin.jvm.internal.Intrinsics.g(r3, r6)
            com.transsion.baselib.db.AppDatabase r0 = r0.b(r3)
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r3 = r0.C1()
            long r8 = java.lang.System.currentTimeMillis()
            int r10 = r13.getEp()
            r11.L$0 = r7
            r11.L$1 = r7
            r11.L$2 = r7
            r11.label = r4
            r4 = r15
            r5 = r16
            r6 = r8
            r8 = r17
            java.lang.Object r0 = r3.e(r4, r5, r6, r8, r10, r11)
            if (r0 != r1) goto L_0x0182
            return r1
        L_0x0182:
            my.e r0 = new my.e
            r1 = 0
            r0.<init>(r12, r1)
            com.transsnet.flow.event.AppScopeVMlProvider r1 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r3 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r1 = r1.getApplicationScopeViewModel(r3)
            com.transsnet.flow.event.FlowEventBus r1 = (com.transsnet.flow.event.FlowEventBus) r1
            java.lang.Class<my.e> r3 = my.e.class
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r4 = 0
            r1.postEvent(r3, r0, r4)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x01a5:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider.b(com.transsion.shorttv_pugc.ShorttvModel$UGCVideo, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object c(java.lang.String r40, kotlin.coroutines.Continuation r41) {
        /*
            r39 = this;
            r0 = r40
            r1 = r41
            boolean r2 = r1 instanceof com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$getHistory$1
            if (r2 == 0) goto L_0x0019
            r2 = r1
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$getHistory$1 r2 = (com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$getHistory$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.label = r3
            r3 = r39
            goto L_0x0020
        L_0x0019:
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$getHistory$1 r2 = new com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider$getHistory$1
            r3 = r39
            r2.<init>(r3, r1)
        L_0x0020:
            java.lang.Object r1 = r2.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r2.label
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r5 == 0) goto L_0x005b
            if (r5 == r8) goto L_0x0049
            if (r5 == r7) goto L_0x0041
            if (r5 != r6) goto L_0x0039
            kotlin.ResultKt.b(r1)
            goto L_0x00ae
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0041:
            java.lang.Object r0 = r2.L$0
            com.transsion.baselib.db.AppDatabase r0 = (com.transsion.baselib.db.AppDatabase) r0
            kotlin.ResultKt.b(r1)
            goto L_0x009b
        L_0x0049:
            java.lang.Object r0 = r2.L$1
            com.transsion.baselib.db.AppDatabase r0 = (com.transsion.baselib.db.AppDatabase) r0
            java.lang.Object r5 = r2.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.b(r1)
            r38 = r1
            r1 = r0
            r0 = r5
            r5 = r38
            goto L_0x0081
        L_0x005b:
            kotlin.ResultKt.b(r1)
            if (r0 != 0) goto L_0x0061
            return r9
        L_0x0061:
            com.transsion.baselib.db.AppDatabase$g1 r1 = com.transsion.baselib.db.AppDatabase.f1616p
            android.app.Application r5 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r10 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r10)
            com.transsion.baselib.db.AppDatabase r1 = r1.b(r5)
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r5 = r1.C1()
            r2.L$0 = r0
            r2.L$1 = r1
            r2.label = r8
            java.lang.Object r5 = r5.r(r0, r2)
            if (r5 != r4) goto L_0x0081
            return r4
        L_0x0081:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r5 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r5
            if (r5 != 0) goto L_0x00b3
            com.transsion.baselib.db.video.UGCCollectionVideoGroupDao r5 = r1.B1()
            r2.L$0 = r1
            r2.L$1 = r9
            r2.label = r7
            java.lang.Object r0 = r5.c(r0, r2)
            if (r0 != r4) goto L_0x0096
            return r4
        L_0x0096:
            r38 = r1
            r1 = r0
            r0 = r38
        L_0x009b:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x00b2
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r0 = r0.C1()
            r2.L$0 = r9
            r2.label = r6
            java.lang.Object r1 = r0.c(r1, r2)
            if (r1 != r4) goto L_0x00ae
            return r4
        L_0x00ae:
            r5 = r1
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r5 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r5
            goto L_0x00b3
        L_0x00b2:
            r5 = r9
        L_0x00b3:
            if (r5 == 0) goto L_0x011b
            com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean r9 = new com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean
            r10 = r9
            java.lang.String r11 = r5.getCollectionId()
            java.lang.String r12 = r5.getUgcVideoId()
            long r13 = r5.getProgress()
            java.lang.String r15 = r5.getTitle()
            java.lang.String r16 = r5.getCoverUrl()
            java.lang.String r17 = r5.getThumbnail()
            int r18 = r5.getPosition()
            java.lang.String r19 = r5.getType()
            long r20 = r5.getTimeStamp()
            java.lang.String r22 = r5.getSubtitleSelectId()
            java.lang.Long r23 = r5.getTotalDuration()
            java.lang.Long r24 = r5.getSubjectDurationSeconds()
            java.lang.String r25 = r5.getAverageHueLight()
            java.lang.Integer r26 = r5.getSubjectType()
            boolean r27 = r5.getHasDelete()
            java.lang.String r28 = r5.getDownloadUrl()
            java.lang.String r29 = r5.getDownloadResid()
            java.lang.String r30 = r5.getDownloadFilePath()
            long r31 = r5.getDownloadSize()
            java.lang.Long r33 = r5.getLastAdStartTimeStamp()
            java.lang.Long r34 = r5.getLastAdEndTimeStamp()
            boolean r35 = r5.getRewardPlayed()
            boolean r36 = r5.getRewardUnlock()
            boolean r37 = r5.getRewardFree()
            r10.<init>(r11, r12, r13, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r34, r35, r36, r37)
        L_0x011b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvHistoryProvider.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

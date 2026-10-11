package com.transsion.player.longvideo.ui;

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
@DebugMetadata(c = "com.transsion.player.longvideo.ui.LongVodPlayerView$saveUGCVideoHistory$1", f = "LongVodPlayerView.kt", l = {3116, 3154, 3160}, m = "invokeSuspend")
/* compiled from: source */
final class LongVodPlayerView$saveUGCVideoHistory$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVodPlayerView$saveUGCVideoHistory$1(LongVodPlayerView longVodPlayerView, Continuation<? super LongVodPlayerView$saveUGCVideoHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = longVodPlayerView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVodPlayerView$saveUGCVideoHistory$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x01ca  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0221  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x022b  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x02cf A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x02d0  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x02d3  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0168  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0180  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r65) {
        /*
            r64 = this;
            r9 = r64
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r9.label
            r11 = 0
            r1 = 3
            r2 = 2
            r12 = 0
            r14 = 1
            r3 = 0
            if (r0 == 0) goto L_0x003e
            if (r0 == r14) goto L_0x002d
            if (r0 == r2) goto L_0x0020
            if (r0 != r1) goto L_0x0018
            goto L_0x0020
        L_0x0018:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0020:
            java.lang.Object r0 = r9.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r9.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r65)
            goto L_0x032c
        L_0x002d:
            java.lang.Object r0 = r9.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = r9.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r65)
            r5 = r65
            r8 = r0
            r7 = r4
            goto L_0x00c4
        L_0x003e:
            kotlin.ResultKt.b(r65)
            com.transsion.player.longvideo.ui.LongVodPlayerView r0 = r9.this$0
            go.a r0 = r0.K
            if (r0 == 0) goto L_0x0055
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = r0.u()
            if (r0 == 0) goto L_0x0055
            java.lang.String r0 = r0.getUgcVideoId()
            if (r0 != 0) goto L_0x006e
        L_0x0055:
            com.transsion.player.longvideo.ui.LongVodPlayerView r0 = r9.this$0
            go.a r0 = r0.K
            if (r0 == 0) goto L_0x0068
            com.transsion.baselib.db.download.DownloadBean r0 = r0.d()
            if (r0 == 0) goto L_0x0068
            java.lang.String r0 = r0.getUgcVideoId()
            goto L_0x0069
        L_0x0068:
            r0 = r3
        L_0x0069:
            if (r0 != 0) goto L_0x006e
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x006e:
            com.transsion.player.longvideo.ui.LongVodPlayerView r4 = r9.this$0
            go.a r4 = r4.K
            if (r4 == 0) goto L_0x0088
            com.transsion.ugcvideodetail.api.bean.UGCVideo r4 = r4.u()
            if (r4 == 0) goto L_0x0088
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r4 = r4.getBelongToCollection()
            if (r4 == 0) goto L_0x0088
            java.lang.String r4 = r4.getCollectionId()
            if (r4 != 0) goto L_0x009c
        L_0x0088:
            com.transsion.player.longvideo.ui.LongVodPlayerView r4 = r9.this$0
            go.a r4 = r4.K
            if (r4 == 0) goto L_0x009b
            com.transsion.baselib.db.download.DownloadBean r4 = r4.d()
            if (r4 == 0) goto L_0x009b
            java.lang.String r4 = r4.getUgcVideoCollectionId()
            goto L_0x009c
        L_0x009b:
            r4 = r3
        L_0x009c:
            if (r4 != 0) goto L_0x00af
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "SINGLE_"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
        L_0x00af:
            com.transsion.player.longvideo.ui.LongVodPlayerView r5 = r9.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r5 = r5.getUgcVideoDetailPlayDao()
            r9.L$0 = r0
            r9.L$1 = r4
            r9.label = r14
            java.lang.Object r5 = r5.c(r4, r9)
            if (r5 != r10) goto L_0x00c2
            return r10
        L_0x00c2:
            r7 = r0
            r8 = r4
        L_0x00c4:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r5 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r5
            com.transsion.player.longvideo.ui.LongVodPlayerView r0 = r9.this$0
            go.a r0 = r0.K
            if (r0 == 0) goto L_0x00db
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = r0.u()
            if (r0 == 0) goto L_0x00db
            int r0 = r0.videoUGCPosition()
        L_0x00d8:
            r23 = r0
            goto L_0x00f8
        L_0x00db:
            com.transsion.player.longvideo.ui.LongVodPlayerView r0 = r9.this$0
            go.a r0 = r0.K
            if (r0 == 0) goto L_0x00ee
            com.transsion.baselib.db.download.DownloadBean r0 = r0.d()
            if (r0 == 0) goto L_0x00ee
            java.lang.Integer r0 = r0.getUgcVideoPosition()
            goto L_0x00ef
        L_0x00ee:
            r0 = r3
        L_0x00ef:
            if (r0 == 0) goto L_0x00f6
            int r0 = r0.intValue()
            goto L_0x00d8
        L_0x00f6:
            r23 = r14
        L_0x00f8:
            java.lang.String r0 = ", ugcVideoId:"
            if (r5 != 0) goto L_0x02d3
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            long r18 = r1.f57159s
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            long r4 = r1.f57157r
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x011c
            int r1 = r1.n()
            long r14 = (long) r1
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.e(r14)
            r33 = r1
            goto L_0x011e
        L_0x011c:
            r33 = r3
        L_0x011e:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x0136
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.u()
            if (r1 == 0) goto L_0x0136
            java.lang.String r1 = r1.getTitle()
            if (r1 != 0) goto L_0x0133
            goto L_0x0136
        L_0x0133:
            r20 = r1
            goto L_0x014b
        L_0x0136:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x0149
            com.transsion.baselib.db.download.DownloadBean r1 = r1.d()
            if (r1 == 0) goto L_0x0149
            java.lang.String r1 = r1.getName()
            goto L_0x0133
        L_0x0149:
            r20 = r3
        L_0x014b:
            long r29 = java.lang.System.currentTimeMillis()
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x015e
            java.lang.String r1 = r1.c()
            r21 = r1
            goto L_0x0160
        L_0x015e:
            r21 = r3
        L_0x0160:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x016f
            java.lang.String r1 = r1.s()
            r22 = r1
            goto L_0x0171
        L_0x016f:
            r22 = r3
        L_0x0171:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x0180
            java.lang.String r1 = r1.b()
            r34 = r1
            goto L_0x0182
        L_0x0180:
            r34 = r3
        L_0x0182:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x019a
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.u()
            if (r1 == 0) goto L_0x019a
            java.lang.String r1 = r1.getCategory()
            if (r1 != 0) goto L_0x0197
            goto L_0x019a
        L_0x0197:
            r24 = r1
            goto L_0x01af
        L_0x019a:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x01ad
            com.transsion.baselib.db.download.DownloadBean r1 = r1.d()
            if (r1 == 0) goto L_0x01ad
            java.lang.String r1 = r1.getUgcVideoType()
            goto L_0x0197
        L_0x01ad:
            r24 = r3
        L_0x01af:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x01ca
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.u()
            if (r1 == 0) goto L_0x01ca
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r1 = r1.getCateLev1()
            if (r1 == 0) goto L_0x01ca
            java.lang.Integer r1 = r1.getId()
            r25 = r1
            goto L_0x01cc
        L_0x01ca:
            r25 = r3
        L_0x01cc:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x01e7
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.u()
            if (r1 == 0) goto L_0x01e7
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r1 = r1.getCateLev2()
            if (r1 == 0) goto L_0x01e7
            java.lang.Integer r1 = r1.getId()
            r26 = r1
            goto L_0x01e9
        L_0x01e7:
            r26 = r3
        L_0x01e9:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x0204
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.u()
            if (r1 == 0) goto L_0x0204
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r1 = r1.getCateLev3()
            if (r1 == 0) goto L_0x0204
            java.lang.Integer r1 = r1.getId()
            r27 = r1
            goto L_0x0206
        L_0x0204:
            r27 = r3
        L_0x0206:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x0221
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.u()
            if (r1 == 0) goto L_0x0221
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r1 = r1.getCateLev4()
            if (r1 == 0) goto L_0x0221
            java.lang.Integer r1 = r1.getId()
            r28 = r1
            goto L_0x0223
        L_0x0221:
            r28 = r3
        L_0x0223:
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x0232
            boolean r1 = r1.g()
            r36 = r1
            goto L_0x0234
        L_0x0232:
            r36 = r11
        L_0x0234:
            com.transsion.baselib.utils.PlayMode r1 = com.transsion.baselib.utils.PlayMode.STREAM
            java.lang.String r37 = r1.getValue()
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            boolean r46 = r1.A0
            com.transsion.player.longvideo.ui.LongVodPlayerView r1 = r9.this$0
            go.a r1 = r1.K
            if (r1 == 0) goto L_0x024c
            java.lang.String r3 = r1.q()
        L_0x024c:
            r48 = r3
            ak.o r1 = ak.o.f50104a
            java.lang.String r54 = r1.d()
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r1 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean
            java.lang.Long r32 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            java.lang.Long r43 = kotlin.coroutines.jvm.internal.Boxing.e(r12)
            java.lang.Long r44 = kotlin.coroutines.jvm.internal.Boxing.e(r12)
            r56 = 7
            r57 = 0
            r31 = 0
            r35 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r45 = 0
            r47 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r55 = -1063116800(0xffffffffc0a22000, float:-5.0664062)
            r15 = r1
            r16 = r8
            r17 = r7
            r15.<init>(r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57)
            lg.a$a r58 = lg.a.f27369a
            com.transsion.player.longvideo.ui.LongVodPlayerView r3 = r9.this$0
            long r3 = r3.f57159s
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "saveUGCVideoHistory new,collectionId:"
            r5.append(r6)
            r5.append(r8)
            r5.append(r0)
            r5.append(r7)
            java.lang.String r0 = " , progress "
            r5.append(r0)
            r5.append(r3)
            java.lang.String r60 = r5.toString()
            r62 = 4
            r63 = 0
            java.lang.String r59 = "LongVodPlayerView"
            r61 = 0
            lg.a.C0299a.f(r58, r59, r60, r61, r62, r63)
            com.transsion.player.longvideo.ui.LongVodPlayerView r0 = r9.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r0 = r0.getUgcVideoDetailPlayDao()
            r9.L$0 = r7
            r9.L$1 = r8
            r9.label = r2
            java.lang.Object r0 = r0.n(r1, r9)
            if (r0 != r10) goto L_0x02d0
            return r10
        L_0x02d0:
            r1 = r7
            r0 = r8
            goto L_0x032c
        L_0x02d3:
            lg.a$a r14 = lg.a.f27369a
            com.transsion.player.longvideo.ui.LongVodPlayerView r2 = r9.this$0
            long r2 = r2.f57159s
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "saveUGCVideoHistory old,collectionId:"
            r4.append(r5)
            r4.append(r8)
            r4.append(r0)
            r4.append(r7)
            java.lang.String r0 = ", progress "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r16 = r4.toString()
            r18 = 4
            r19 = 0
            java.lang.String r15 = "LongVodPlayerView"
            r17 = 0
            lg.a.C0299a.f(r14, r15, r16, r17, r18, r19)
            com.transsion.player.longvideo.ui.LongVodPlayerView r0 = r9.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r0 = r0.getUgcVideoDetailPlayDao()
            long r3 = java.lang.System.currentTimeMillis()
            com.transsion.player.longvideo.ui.LongVodPlayerView r2 = r9.this$0
            long r5 = r2.f57159s
            r9.L$0 = r7
            r9.L$1 = r8
            r9.label = r1
            r1 = r8
            r2 = r7
            r14 = r7
            r7 = r23
            r15 = r8
            r8 = r64
            java.lang.Object r0 = r0.e(r1, r2, r3, r5, r7, r8)
            if (r0 != r10) goto L_0x032a
            return r10
        L_0x032a:
            r1 = r14
            r0 = r15
        L_0x032c:
            my.e r2 = new my.e
            r3 = 1
            r2.<init>(r3, r11)
            com.transsnet.flow.event.AppScopeVMlProvider r3 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r4 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r5 = r3.getApplicationScopeViewModel(r4)
            com.transsnet.flow.event.FlowEventBus r5 = (com.transsnet.flow.event.FlowEventBus) r5
            java.lang.Class<my.e> r6 = my.e.class
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r6, r7)
            r5.postEvent(r6, r2, r12)
            my.g r2 = new my.g
            com.transsion.player.longvideo.ui.LongVodPlayerView r5 = r9.this$0
            long r5 = r5.f57159s
            r2.<init>(r1, r0, r5)
            androidx.lifecycle.t0 r0 = r3.getApplicationScopeViewModel(r4)
            com.transsnet.flow.event.FlowEventBus r0 = (com.transsnet.flow.event.FlowEventBus) r0
            java.lang.Class<my.g> r1 = my.g.class
            java.lang.String r1 = r1.getName()
            kotlin.jvm.internal.Intrinsics.g(r1, r7)
            r0.postEvent(r1, r2, r12)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.ui.LongVodPlayerView$saveUGCVideoHistory$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LongVodPlayerView$saveUGCVideoHistory$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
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
@DebugMetadata(c = "com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$updateHistory$1", f = "UGCImmVideoDetailViewModel.kt", l = {667, 700, 708, 710}, m = "invokeSuspend")
/* compiled from: source */
final class UGCImmVideoDetailViewModel$updateHistory$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ UGCImmVideo $data;
    final /* synthetic */ long $playProgress;
    final /* synthetic */ long $totalDuration;
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCImmVideoDetailViewModel$updateHistory$1(UGCImmVideo uGCImmVideo, long j11, long j12, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, Continuation<? super UGCImmVideoDetailViewModel$updateHistory$1> continuation) {
        super(2, continuation);
        this.$data = uGCImmVideo;
        this.$totalDuration = j11;
        this.$playProgress = j12;
        this.this$0 = uGCImmVideoDetailViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCImmVideoDetailViewModel$updateHistory$1(this.$data, this.$totalDuration, this.$playProgress, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:78:0x0209 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x020a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r68) {
        /*
            r67 = this;
            r9 = r67
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r9.label
            r1 = 1000(0x3e8, double:4.94E-321)
            r6 = 4
            r3 = 3
            r4 = 2
            java.lang.String r5 = ", progress "
            java.lang.String r7 = ", ugcVideoId:"
            r12 = 1
            if (r0 == 0) goto L_0x0060
            if (r0 == r12) goto L_0x0047
            if (r0 == r4) goto L_0x001c
            if (r0 == r3) goto L_0x0033
            if (r0 != r6) goto L_0x002b
        L_0x001c:
            long r0 = r9.J$0
            java.lang.Object r2 = r9.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r9.L$0
            java.lang.String r3 = (java.lang.String) r3
            kotlin.ResultKt.b(r68)
            goto L_0x0313
        L_0x002b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0033:
            long r0 = r9.J$1
            int r2 = r9.I$0
            long r3 = r9.J$0
            java.lang.Object r5 = r9.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r9.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.b(r68)
            r15 = r10
            goto L_0x01e0
        L_0x0047:
            long r13 = r9.J$1
            long r3 = r9.J$0
            java.lang.Object r0 = r9.L$2
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r15 = r9.L$1
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r11 = r9.L$0
            com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r11
            kotlin.ResultKt.b(r68)
            r1 = r68
            r6 = r0
            r8 = r15
            goto L_0x0120
        L_0x0060:
            kotlin.ResultKt.b(r68)
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r0 = r9.$data
            if (r0 == 0) goto L_0x034e
            com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = r0.getUgcVideo()
            if (r11 != 0) goto L_0x006f
            goto L_0x034e
        L_0x006f:
            java.lang.String r0 = r11.getUgcVideoId()
            if (r0 != 0) goto L_0x0078
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0078:
            long r3 = r9.$totalDuration
            int r13 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r13 >= 0) goto L_0x00ab
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r3 = r9.$data
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r3 = r3.getPlayInfo()
            if (r3 == 0) goto L_0x00a5
            java.util.List r3 = r3.getResources()
            if (r3 == 0) goto L_0x00a5
            java.lang.Object r3 = kotlin.collections.CollectionsKt.k0(r3)
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream r3 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream) r3
            if (r3 == 0) goto L_0x00a5
            java.lang.String r3 = r3.getDuration()
            if (r3 == 0) goto L_0x00a5
            java.lang.Long r3 = kotlin.text.StringsKt.x(r3)
            if (r3 == 0) goto L_0x00a5
            long r15 = r3.longValue()
            goto L_0x00a7
        L_0x00a5:
            r15 = 0
        L_0x00a7:
            r3 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r3
            long r3 = r3 * r15
        L_0x00ab:
            long r13 = r9.$playProgress
            int r15 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r15 <= 0) goto L_0x00b2
            r13 = r3
        L_0x00b2:
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r15 = r11.getBelongToCollection()
            if (r15 == 0) goto L_0x00bd
            java.lang.String r15 = r15.getCollectionId()
            goto L_0x00be
        L_0x00bd:
            r15 = 0
        L_0x00be:
            if (r15 != 0) goto L_0x00d1
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r6 = "SINGLE_"
            r15.append(r6)
            r15.append(r0)
            java.lang.String r15 = r15.toString()
        L_0x00d1:
            lg.a$a r17 = lg.a.f27369a
            long r1 = r9.$totalDuration
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "imm saveUGCVideoHistory -------- collectionId:"
            r6.append(r8)
            r6.append(r15)
            r6.append(r7)
            r6.append(r0)
            r6.append(r5)
            r6.append(r13)
            java.lang.String r8 = "， totalDuration："
            r6.append(r8)
            r6.append(r1)
            java.lang.String r19 = r6.toString()
            r21 = 4
            r22 = 0
            java.lang.String r18 = "UGCImmVideoDetailViewModel"
            r20 = 0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r1 = r9.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r1 = r1.K()
            r9.L$0 = r11
            r9.L$1 = r0
            r9.L$2 = r15
            r9.J$0 = r3
            r9.J$1 = r13
            r9.label = r12
            java.lang.Object r1 = r1.c(r15, r9)
            if (r1 != r10) goto L_0x011e
            return r10
        L_0x011e:
            r8 = r0
            r6 = r15
        L_0x0120:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r1 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r1
            lg.a$a r0 = lg.a.f27369a
            if (r1 != 0) goto L_0x0128
            r2 = r12
            goto L_0x0129
        L_0x0128:
            r2 = 0
        L_0x0129:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r12 = "imm saveUGCVideoHistory2 -------- "
            r15.append(r12)
            r15.append(r2)
            java.lang.String r19 = r15.toString()
            r21 = 4
            r22 = 0
            java.lang.String r18 = "UGCImmVideoDetailViewModel"
            r20 = 0
            r17 = r0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)
            int r12 = r11.videoUGCPosition()
            if (r1 == 0) goto L_0x0152
            java.lang.String r2 = r1.getUgcVideoId()
            goto L_0x0153
        L_0x0152:
            r2 = 0
        L_0x0153:
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r15 = r9.$data
            com.transsion.ugcvideodetail.api.bean.UGCVideo r15 = r15.getUgcVideo()
            if (r15 == 0) goto L_0x0160
            java.lang.String r15 = r15.getUgcVideoId()
            goto L_0x0161
        L_0x0160:
            r15 = 0
        L_0x0161:
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r15)
            if (r1 == 0) goto L_0x0169
            if (r2 != 0) goto L_0x016c
        L_0x0169:
            r15 = r10
            goto L_0x020f
        L_0x016c:
            r66 = r10
            long r10 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r15 = "saveUGCVideoHistory old,collectionId:"
            r2.append(r15)
            r2.append(r6)
            r2.append(r7)
            r2.append(r8)
            r2.append(r5)
            r2.append(r13)
            java.lang.String r5 = ", timeStamp:"
            r2.append(r5)
            r2.append(r10)
            java.lang.String r19 = r2.toString()
            r21 = 4
            r22 = 0
            java.lang.String r18 = "UGCImmVideoDetailViewModel"
            r20 = 0
            r17 = r0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)
            java.lang.Long r0 = r1.getTotalDuration()
            if (r0 == 0) goto L_0x01b1
            long r0 = r0.longValue()
        L_0x01ae:
            r17 = 1000(0x3e8, double:4.94E-321)
            goto L_0x01b4
        L_0x01b1:
            r0 = 0
            goto L_0x01ae
        L_0x01b4:
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 >= 0) goto L_0x01e6
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r0 = r9.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r0 = r0.K()
            r9.L$0 = r8
            r9.L$1 = r6
            r1 = 0
            r9.L$2 = r1
            r9.J$0 = r13
            r9.I$0 = r12
            r9.J$1 = r10
            r1 = 3
            r9.label = r1
            r1 = r6
            r2 = r8
            r5 = r67
            java.lang.Object r0 = r0.h(r1, r2, r3, r5)
            r15 = r66
            if (r0 != r15) goto L_0x01db
            return r15
        L_0x01db:
            r5 = r6
            r7 = r8
            r0 = r10
            r2 = r12
            r3 = r13
        L_0x01e0:
            r13 = r3
            r10 = r5
            r11 = r7
            r3 = r0
            r7 = r2
            goto L_0x01ec
        L_0x01e6:
            r15 = r66
            r3 = r10
            r7 = r12
            r10 = r6
            r11 = r8
        L_0x01ec:
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r0 = r9.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r0 = r0.K()
            r9.L$0 = r11
            r9.L$1 = r10
            r1 = 0
            r9.L$2 = r1
            r9.J$0 = r13
            r1 = 4
            r9.label = r1
            r1 = r10
            r2 = r11
            r5 = r13
            r8 = r67
            java.lang.Object r0 = r0.e(r1, r2, r3, r5, r7, r8)
            if (r0 != r15) goto L_0x020a
            return r15
        L_0x020a:
            r2 = r10
            r3 = r11
        L_0x020c:
            r0 = r13
            goto L_0x0313
        L_0x020f:
            java.lang.String r28 = r11.getTitle()
            long r37 = java.lang.System.currentTimeMillis()
            com.transsion.moviedetailapi.bean.Cover r1 = r11.getCover()
            if (r1 == 0) goto L_0x0224
            java.lang.String r1 = r1.getUrl()
            r29 = r1
            goto L_0x0226
        L_0x0224:
            r29 = 0
        L_0x0226:
            com.transsion.moviedetailapi.bean.Cover r1 = r11.getCover()
            if (r1 == 0) goto L_0x0233
            java.lang.String r1 = r1.getThumbnail()
            r30 = r1
            goto L_0x0235
        L_0x0233:
            r30 = 0
        L_0x0235:
            com.transsion.moviedetailapi.bean.Cover r1 = r11.getCover()
            if (r1 == 0) goto L_0x0242
            java.lang.String r1 = r1.getAverageHueLight()
            r42 = r1
            goto L_0x0244
        L_0x0242:
            r42 = 0
        L_0x0244:
            java.lang.String r32 = r11.getCategory()
            java.lang.String r56 = r11.getOps()
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r1 = r11.getCreator()
            if (r1 == 0) goto L_0x0259
            java.lang.String r1 = r1.getUid()
            r57 = r1
            goto L_0x025b
        L_0x0259:
            r57 = 0
        L_0x025b:
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r1 = r11.getCreator()
            if (r1 == 0) goto L_0x0268
            java.lang.String r1 = r1.getNickname()
            r58 = r1
            goto L_0x026a
        L_0x0268:
            r58 = 0
        L_0x026a:
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r1 = r11.getCreator()
            if (r1 == 0) goto L_0x0277
            java.lang.String r1 = r1.getAvatar()
            r59 = r1
            goto L_0x0279
        L_0x0277:
            r59 = 0
        L_0x0279:
            java.lang.String r60 = r11.getDescription()
            java.lang.String r61 = r11.getVideoStyle()
            ak.o r1 = ak.o.f50104a
            java.lang.String r62 = r1.d()
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r1 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean
            r23 = r1
            java.lang.Long r40 = kotlin.coroutines.jvm.internal.Boxing.e(r3)
            r2 = 0
            java.lang.Long r51 = kotlin.coroutines.jvm.internal.Boxing.e(r2)
            java.lang.Long r52 = kotlin.coroutines.jvm.internal.Boxing.e(r2)
            r2 = r15
            r64 = 0
            r65 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r39 = 0
            r41 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r53 = 0
            r54 = 1
            r55 = 0
            r63 = 11448064(0xaeaf00, float:1.6042155E-38)
            r24 = r6
            r25 = r8
            r26 = r13
            r31 = r12
            r23.<init>(r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "saveUGCVideoHistory new,collectionId:"
            r3.append(r4)
            r3.append(r6)
            r3.append(r7)
            r3.append(r8)
            r3.append(r5)
            r3.append(r13)
            java.lang.String r19 = r3.toString()
            r21 = 4
            r22 = 0
            java.lang.String r18 = "UGCImmVideoDetailViewModel"
            r20 = 0
            r17 = r0
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r0 = r9.this$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r0 = r0.K()
            r9.L$0 = r8
            r9.L$1 = r6
            r3 = 0
            r9.L$2 = r3
            r9.J$0 = r13
            r3 = 2
            r9.label = r3
            java.lang.Object r0 = r0.n(r1, r9)
            if (r0 != r2) goto L_0x030f
            return r2
        L_0x030f:
            r2 = r6
            r3 = r8
            goto L_0x020c
        L_0x0313:
            my.e r4 = new my.e
            r5 = 0
            r6 = 1
            r4.<init>(r6, r5)
            com.transsnet.flow.event.AppScopeVMlProvider r5 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r6 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r7 = r5.getApplicationScopeViewModel(r6)
            com.transsnet.flow.event.FlowEventBus r7 = (com.transsnet.flow.event.FlowEventBus) r7
            java.lang.Class<my.e> r8 = my.e.class
            java.lang.String r8 = r8.getName()
            java.lang.String r10 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r10)
            r11 = 0
            r7.postEvent(r8, r4, r11)
            my.g r4 = new my.g
            r4.<init>(r3, r2, r0)
            androidx.lifecycle.t0 r0 = r5.getApplicationScopeViewModel(r6)
            com.transsnet.flow.event.FlowEventBus r0 = (com.transsnet.flow.event.FlowEventBus) r0
            java.lang.Class<my.g> r1 = my.g.class
            java.lang.String r1 = r1.getName()
            kotlin.jvm.internal.Intrinsics.g(r1, r10)
            r0.postEvent(r1, r4, r11)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x034e:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$updateHistory$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCImmVideoDetailViewModel$updateHistory$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

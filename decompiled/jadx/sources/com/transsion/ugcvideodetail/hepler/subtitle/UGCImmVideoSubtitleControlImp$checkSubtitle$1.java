package com.transsion.ugcvideodetail.hepler.subtitle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$checkSubtitle$1", f = "UGCImmVideoSubtitleControlImp.kt", l = {170, 171, 172, 177, 182}, m = "invokeSuspend")
/* compiled from: source */
final class UGCImmVideoSubtitleControlImp$checkSubtitle$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCImmVideoSubtitleControlImp$checkSubtitle$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, Continuation<? super UGCImmVideoSubtitleControlImp$checkSubtitle$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCImmVideoSubtitleControlImp;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCImmVideoSubtitleControlImp$checkSubtitle$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00cc A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0130 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L_0x004a
            if (r1 == r6) goto L_0x003b
            if (r1 == r5) goto L_0x0033
            if (r1 == r4) goto L_0x002e
            if (r1 == r3) goto L_0x0025
            if (r1 != r2) goto L_0x001d
            kotlin.ResultKt.b(r12)
            goto L_0x0131
        L_0x001d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0025:
            java.lang.Object r1 = r11.L$0
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r1 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r1
            kotlin.ResultKt.b(r12)
            goto L_0x00cd
        L_0x002e:
            kotlin.ResultKt.b(r12)
            goto L_0x00ad
        L_0x0033:
            java.lang.Object r1 = r11.L$0
            com.transsion.baselib.db.AppDatabase r1 = (com.transsion.baselib.db.AppDatabase) r1
            kotlin.ResultKt.b(r12)
            goto L_0x009a
        L_0x003b:
            java.lang.Object r1 = r11.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r8 = r11.L$0
            com.transsion.baselib.db.AppDatabase r8 = (com.transsion.baselib.db.AppDatabase) r8
            kotlin.ResultKt.b(r12)
            r10 = r8
            r8 = r1
            r1 = r10
            goto L_0x0085
        L_0x004a:
            kotlin.ResultKt.b(r12)
            com.transsion.baselib.db.AppDatabase$g1 r12 = com.transsion.baselib.db.AppDatabase.f1616p
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r8 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r8)
            com.transsion.baselib.db.AppDatabase r12 = r12.b(r1)
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r1 = r11.this$0
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r1 = r1.f68511f
            if (r1 == 0) goto L_0x00b3
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r1.getUgcVideo()
            if (r1 == 0) goto L_0x00b3
            java.lang.String r1 = r1.getUgcVideoId()
            if (r1 == 0) goto L_0x00b3
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r8 = r12.C1()
            r11.L$0 = r12
            r11.L$1 = r1
            r11.label = r6
            java.lang.Object r8 = r8.r(r1, r11)
            if (r8 != r0) goto L_0x0081
            return r0
        L_0x0081:
            r10 = r1
            r1 = r12
            r12 = r8
            r8 = r10
        L_0x0085:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r12 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r12
            if (r12 != 0) goto L_0x00b1
            com.transsion.baselib.db.video.UGCCollectionVideoGroupDao r12 = r1.B1()
            r11.L$0 = r1
            r11.L$1 = r7
            r11.label = r5
            java.lang.Object r12 = r12.c(r8, r11)
            if (r12 != r0) goto L_0x009a
            return r0
        L_0x009a:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L_0x00b0
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r1 = r1.C1()
            r11.L$0 = r7
            r11.label = r4
            java.lang.Object r12 = r1.c(r12, r11)
            if (r12 != r0) goto L_0x00ad
            return r0
        L_0x00ad:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r12 = (com.transsion.baselib.db.video.UGCVideoDetailPlayBean) r12
            goto L_0x00b1
        L_0x00b0:
            r12 = r7
        L_0x00b1:
            r1 = r12
            goto L_0x00b4
        L_0x00b3:
            r1 = r7
        L_0x00b4:
            com.transsion.ugcvideodetail.hepler.subtitle.manager.b$a r12 = com.transsion.ugcvideodetail.hepler.subtitle.manager.b.f68537a
            com.transsion.ugcvideodetail.hepler.subtitle.manager.b r12 = r12.b()
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r4 = r11.this$0
            java.lang.String r4 = r4.u()
            r11.L$0 = r1
            r11.L$1 = r7
            r11.label = r3
            java.lang.Object r12 = r12.a(r4, r11)
            if (r12 != r0) goto L_0x00cd
            return r0
        L_0x00cd:
            java.util.List r12 = (java.util.List) r12
            r3 = r12
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L_0x00ea
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x00db
            goto L_0x00ea
        L_0x00db:
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r3 = r11.this$0
            kotlin.jvm.functions.Function1 r3 = r3.f68514i
            if (r3 == 0) goto L_0x00ea
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            r3.invoke(r4)
        L_0x00ea:
            lg.a$a r3 = lg.a.f27369a
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r4 = r11.this$0
            java.lang.String r4 = r4.u()
            if (r12 == 0) goto L_0x00fd
            int r6 = r12.size()
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
            goto L_0x00fe
        L_0x00fd:
            r6 = r7
        L_0x00fe:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "checkSubtitle subtitleResId:"
            r8.append(r9)
            r8.append(r4)
            java.lang.String r4 = ",, size:"
            r8.append(r4)
            r8.append(r6)
            java.lang.String r4 = r8.toString()
            r6 = 0
            lg.a.C0299a.g(r3, r4, r6, r5, r7)
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$checkSubtitle$1$1 r4 = new com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$checkSubtitle$1$1
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r5 = r11.this$0
            r4.<init>(r12, r5, r1, r7)
            r11.L$0 = r7
            r11.label = r2
            java.lang.Object r12 = kotlinx.coroutines.i.g(r3, r4, r11)
            if (r12 != r0) goto L_0x0131
            return r0
        L_0x0131:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$checkSubtitle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCImmVideoSubtitleControlImp$checkSubtitle$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

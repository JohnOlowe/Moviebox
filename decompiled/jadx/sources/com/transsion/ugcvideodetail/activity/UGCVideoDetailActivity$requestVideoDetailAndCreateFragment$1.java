package com.transsion.ugcvideodetail.activity;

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
@DebugMetadata(c = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1", f = "UGCVideoDetailActivity.kt", l = {192, 198}, m = "invokeSuspend")
/* compiled from: source */
final class UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1(UGCVideoDetailActivity uGCVideoDetailActivity, Continuation<? super UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCVideoDetailActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1 uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1 = new UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1(this.this$0, continuation);
        uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1.L$0 = obj;
        return uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v26, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: com.transsion.ugcvideodetail.api.bean.UGCVideo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bc A[Catch:{ all -> 0x0021, all -> 0x0195 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d2 A[Catch:{ all -> 0x0021, all -> 0x0195 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x010e A[Catch:{ all -> 0x0021, all -> 0x0195 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r8 = r15
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r8.label
            java.lang.String r9 = "0"
            r2 = 1
            java.lang.String r10 = "ugcPbLoading"
            r11 = 0
            r12 = 2
            java.lang.String r13 = "VideoDetailFragment"
            if (r1 == 0) goto L_0x0036
            if (r1 == r2) goto L_0x002c
            if (r1 != r12) goto L_0x0024
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.n0 r0 = (kotlinx.coroutines.n0) r0
            kotlin.ResultKt.b(r16)     // Catch:{ all -> 0x0021 }
            r1 = r16
            goto L_0x00b0
        L_0x0021:
            r0 = move-exception
            goto L_0x0157
        L_0x0024:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x002c:
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.n0 r0 = (kotlinx.coroutines.n0) r0
            kotlin.ResultKt.b(r16)     // Catch:{ all -> 0x0021 }
            r1 = r16
            goto L_0x0070
        L_0x0036:
            kotlin.ResultKt.b(r16)
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r3 = r8.this$0     // Catch:{ all -> 0x0021 }
            java.lang.String r3 = r3.f68116i     // Catch:{ all -> 0x0021 }
            if (r3 == 0) goto L_0x0084
            int r3 = r3.length()     // Catch:{ all -> 0x0021 }
            if (r3 != 0) goto L_0x004a
            goto L_0x0084
        L_0x004a:
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r3 = r8.this$0     // Catch:{ all -> 0x0021 }
            rv.a r3 = r3.L0()     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r4 = r8.this$0     // Catch:{ all -> 0x0021 }
            java.lang.String r4 = r4.f68116i     // Catch:{ all -> 0x0021 }
            kotlin.jvm.internal.Intrinsics.e(r4)     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r5 = r8.this$0     // Catch:{ all -> 0x0021 }
            java.lang.String r5 = r5.f68117j     // Catch:{ all -> 0x0021 }
            r8.L$0 = r1     // Catch:{ all -> 0x0021 }
            r8.label = r2     // Catch:{ all -> 0x0021 }
            r6 = 0
            r7 = 4
            r14 = 0
            r1 = r3
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r15
            r6 = r7
            r7 = r14
            java.lang.Object r1 = rv.a.C0841a.d(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0021 }
            if (r1 != r0) goto L_0x0070
            return r0
        L_0x0070:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x0021 }
            java.lang.String r0 = r1.getCode()     // Catch:{ all -> 0x0021 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r9)     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x00d0
            java.lang.Object r0 = r1.getData()     // Catch:{ all -> 0x0021 }
            r11 = r0
            com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r11     // Catch:{ all -> 0x0021 }
            goto L_0x00d0
        L_0x0084:
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r2 = r8.this$0     // Catch:{ all -> 0x0021 }
            java.lang.String r2 = r2.f68118k     // Catch:{ all -> 0x0021 }
            if (r2 == 0) goto L_0x00c4
            int r2 = r2.length()     // Catch:{ all -> 0x0021 }
            if (r2 != 0) goto L_0x0091
            goto L_0x00c4
        L_0x0091:
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r2 = r8.this$0     // Catch:{ all -> 0x0021 }
            rv.a r2 = r2.L0()     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r3 = r8.this$0     // Catch:{ all -> 0x0021 }
            java.lang.String r3 = r3.f68118k     // Catch:{ all -> 0x0021 }
            kotlin.jvm.internal.Intrinsics.e(r3)     // Catch:{ all -> 0x0021 }
            r8.L$0 = r1     // Catch:{ all -> 0x0021 }
            r8.label = r12     // Catch:{ all -> 0x0021 }
            r4 = 0
            r5 = 2
            r6 = 0
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r15
            java.lang.Object r1 = rv.a.C0841a.e(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0021 }
            if (r1 != r0) goto L_0x00b0
            return r0
        L_0x00b0:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x0021 }
            java.lang.String r0 = r1.getCode()     // Catch:{ all -> 0x0021 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r9)     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x00d0
            java.lang.Object r0 = r1.getData()     // Catch:{ all -> 0x0021 }
            r11 = r0
            com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r11     // Catch:{ all -> 0x0021 }
            goto L_0x00d0
        L_0x00c4:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = "UGCVideoDetailActivity"
            java.lang.String r2 = "requestVideoDetailAndCreateFragment: videoId and subjectId are both null"
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0021 }
        L_0x00d0:
            if (r11 != 0) goto L_0x010e
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = "UGCVideoDetailActivity"
            java.lang.String r2 = "requestVideoDetailAndCreateFragment: video is null, use default UGCVideoDetailFragment"
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.z(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$a r1 = com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment.D     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment r1 = r1.a()     // Catch:{ all -> 0x0021 }
            r0.J0(r1, r13)     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0     // Catch:{ all -> 0x0021 }
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0101 }
            g4.a r0 = r0.getMViewBinding()     // Catch:{ all -> 0x0101 }
            qv.a r0 = (qv.a) r0     // Catch:{ all -> 0x0101 }
            android.widget.ProgressBar r0 = r0.f76780c     // Catch:{ all -> 0x0101 }
            kotlin.jvm.internal.Intrinsics.g(r0, r10)     // Catch:{ all -> 0x0101 }
            jg.c.g(r0)     // Catch:{ all -> 0x0101 }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0101 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0101 }
            goto L_0x010b
        L_0x0101:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0021 }
            java.lang.Object r0 = kotlin.ResultKt.a(r0)     // Catch:{ all -> 0x0021 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0021 }
        L_0x010b:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0021 }
            return r0
        L_0x010e:
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0     // Catch:{ all -> 0x0021 }
            boolean r0 = r0.P0(r11)     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0129
            com.transsion.baselib.report.l r0 = com.transsion.baselib.report.l.f1671a     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r1 = r8.this$0     // Catch:{ all -> 0x0021 }
            r0.x(r12, r1)     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment$a r1 = com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment.I     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment r1 = r1.a()     // Catch:{ all -> 0x0021 }
            r0.J0(r1, r13)     // Catch:{ all -> 0x0021 }
            goto L_0x0134
        L_0x0129:
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$a r1 = com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment.D     // Catch:{ all -> 0x0021 }
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment r1 = r1.a()     // Catch:{ all -> 0x0021 }
            r0.J0(r1, r13)     // Catch:{ all -> 0x0021 }
        L_0x0134:
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0     // Catch:{ all -> 0x0021 }
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x014c }
            g4.a r0 = r0.getMViewBinding()     // Catch:{ all -> 0x014c }
            qv.a r0 = (qv.a) r0     // Catch:{ all -> 0x014c }
            android.widget.ProgressBar r0 = r0.f76780c     // Catch:{ all -> 0x014c }
            kotlin.jvm.internal.Intrinsics.g(r0, r10)     // Catch:{ all -> 0x014c }
            jg.c.g(r0)     // Catch:{ all -> 0x014c }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x014c }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x014c }
            goto L_0x019f
        L_0x014c:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0021 }
            java.lang.Object r0 = kotlin.ResultKt.a(r0)     // Catch:{ all -> 0x0021 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0021 }
            goto L_0x019f
        L_0x0157:
            lg.a$a r1 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "requestVideoDetailAndCreateFragment error: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "UGCVideoDetailActivity"
            r4 = 0
            lg.a.C0299a.l(r1, r2, r3, r4, r5, r6)
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$a r1 = com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment.D
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment r1 = r1.a()
            r0.J0(r1, r13)
            com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity r0 = r8.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0195 }
            g4.a r0 = r0.getMViewBinding()     // Catch:{ all -> 0x0195 }
            qv.a r0 = (qv.a) r0     // Catch:{ all -> 0x0195 }
            android.widget.ProgressBar r0 = r0.f76780c     // Catch:{ all -> 0x0195 }
            kotlin.jvm.internal.Intrinsics.g(r0, r10)     // Catch:{ all -> 0x0195 }
            jg.c.g(r0)     // Catch:{ all -> 0x0195 }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0195 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0195 }
            goto L_0x019f
        L_0x0195:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x019f:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

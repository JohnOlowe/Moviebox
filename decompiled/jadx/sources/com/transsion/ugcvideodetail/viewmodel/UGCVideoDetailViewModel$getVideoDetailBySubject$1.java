package com.transsion.ugcvideodetail.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetailBySubject$1", f = "UGCVideoDetailViewModel.kt", l = {213, 229}, m = "invokeSuspend")
/* compiled from: source */
final class UGCVideoDetailViewModel$getVideoDetailBySubject$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $subjectId;
    Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCVideoDetailViewModel$getVideoDetailBySubject$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String str, Continuation<? super UGCVideoDetailViewModel$getVideoDetailBySubject$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCVideoDetailViewModel;
        this.$subjectId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCVideoDetailViewModel$getVideoDetailBySubject$1(this.this$0, this.$subjectId, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0075 A[SYNTHETIC, Splitter:B:25:0x0075] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007f A[Catch:{ all -> 0x007a }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0082 A[Catch:{ all -> 0x007a }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0107  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0029
            if (r1 == r4) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            java.lang.Object r0 = r12.L$0
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r0
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x0018 }
            goto L_0x0098
        L_0x0018:
            r13 = move-exception
            goto L_0x009d
        L_0x001b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0023:
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x0027 }
            goto L_0x0041
        L_0x0027:
            r13 = move-exception
            goto L_0x0057
        L_0x0029:
            kotlin.ResultKt.b(r13)
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r13 = r12.this$0     // Catch:{ all -> 0x0027 }
            rv.a r5 = r13.F()     // Catch:{ all -> 0x0027 }
            java.lang.String r6 = r12.$subjectId     // Catch:{ all -> 0x0027 }
            r12.label = r4     // Catch:{ all -> 0x0027 }
            r7 = 0
            r9 = 2
            r10 = 0
            r8 = r12
            java.lang.Object r13 = rv.a.C0841a.e(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0027 }
            if (r13 != r0) goto L_0x0041
            return r0
        L_0x0041:
            com.tn.lib.net.bean.BaseDto r13 = (com.tn.lib.net.bean.BaseDto) r13     // Catch:{ all -> 0x0027 }
            java.lang.String r1 = r13.getCode()     // Catch:{ all -> 0x0027 }
            java.lang.String r5 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r5)     // Catch:{ all -> 0x0027 }
            if (r1 != 0) goto L_0x0050
            goto L_0x0072
        L_0x0050:
            java.lang.Object r13 = r13.getData()     // Catch:{ all -> 0x0027 }
            com.transsion.ugcvideodetail.api.bean.UGCVideo r13 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r13     // Catch:{ all -> 0x0027 }
            goto L_0x0073
        L_0x0057:
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r6 = "getVideoDetailBySubject error:"
            r1.append(r6)
            r1.append(r13)
            java.lang.String r7 = r1.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "UGCVideoDetailViewModel"
            r8 = 0
            lg.a.C0299a.l(r5, r6, r7, r8, r9, r10)
        L_0x0072:
            r13 = r3
        L_0x0073:
            if (r13 == 0) goto L_0x007f
            java.lang.String r1 = r13.getUgcVideoId()     // Catch:{ all -> 0x007a }
            goto L_0x0080
        L_0x007a:
            r0 = move-exception
            r11 = r0
            r0 = r13
            r13 = r11
            goto L_0x009d
        L_0x007f:
            r1 = r3
        L_0x0080:
            if (r1 == 0) goto L_0x00b9
            int r5 = r1.length()     // Catch:{ all -> 0x007a }
            if (r5 != 0) goto L_0x0089
            goto L_0x00b9
        L_0x0089:
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r5 = r12.this$0     // Catch:{ all -> 0x007a }
            r12.L$0 = r13     // Catch:{ all -> 0x007a }
            r12.label = r2     // Catch:{ all -> 0x007a }
            java.lang.Object r1 = r5.y(r1, r12)     // Catch:{ all -> 0x007a }
            if (r1 != r0) goto L_0x0096
            return r0
        L_0x0096:
            r0 = r13
            r13 = r1
        L_0x0098:
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r13 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r13     // Catch:{ all -> 0x0018 }
            r3 = r13
            r13 = r0
            goto L_0x00b9
        L_0x009d:
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "getVideoPlayInfoBySubject error:"
            r1.append(r2)
            r1.append(r13)
            java.lang.String r7 = r1.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "UGCVideoDetailViewModel"
            r8 = 0
            lg.a.C0299a.l(r5, r6, r7, r8, r9, r10)
            goto L_0x00ba
        L_0x00b9:
            r0 = r13
        L_0x00ba:
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r13 = r12.this$0
            androidx.lifecycle.b0 r13 = r13.f68588n
            r13.q(r0)
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r13 = r12.this$0
            androidx.lifecycle.b0 r13 = r13.f68590p
            r13.q(r3)
            if (r0 == 0) goto L_0x0132
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r13 = r0.getBelongToCollection()
            if (r13 == 0) goto L_0x0132
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r0 = r12.this$0
            androidx.lifecycle.b0 r1 = r0.B()
            java.lang.Object r1 = r1.f()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x00e9
            java.lang.String r1 = r13.getCollectionId()
            if (r1 != 0) goto L_0x00e9
            goto L_0x0132
        L_0x00e9:
            java.lang.Integer r13 = r13.getPosition()
            if (r13 == 0) goto L_0x00f4
            int r13 = r13.intValue()
            goto L_0x00f5
        L_0x00f4:
            r13 = r4
        L_0x00f5:
            int r2 = r13 + -5
            int r2 = java.lang.Math.max(r2, r4)
            int r13 = r13 + 5
            boolean r3 = r0.k0(r1, r2, r13)
            if (r3 == 0) goto L_0x0107
            r0.X(r1, r2, r13, r4)
            goto L_0x0132
        L_0x0107:
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Skip duplicate playList request: collectionId="
            r0.append(r3)
            r0.append(r1)
            java.lang.String r1 = ", start="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", end="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r7 = r0.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "UGCVideoDetailViewModel"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
        L_0x0132:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetailBySubject$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCVideoDetailViewModel$getVideoDetailBySubject$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

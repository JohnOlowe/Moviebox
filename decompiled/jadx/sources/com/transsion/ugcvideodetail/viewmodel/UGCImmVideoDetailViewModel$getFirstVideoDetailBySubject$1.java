package com.transsion.ugcvideodetail.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1", f = "UGCImmVideoDetailViewModel.kt", l = {141, 157, 163}, m = "invokeSuspend")
/* compiled from: source */
final class UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $subjectId;
    Object L$0;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String str, Continuation<? super UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$subjectId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1(this.this$0, this.$subjectId, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c6 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0031
            if (r1 == r4) goto L_0x002b
            if (r1 == r3) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            kotlin.ResultKt.b(r13)
            goto L_0x00c7
        L_0x0017:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x001f:
            java.lang.Object r1 = r12.L$0
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r1
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x0028 }
            goto L_0x009b
        L_0x0028:
            r13 = move-exception
            goto L_0x009e
        L_0x002b:
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x002f }
            goto L_0x0049
        L_0x002f:
            r13 = move-exception
            goto L_0x0061
        L_0x0031:
            kotlin.ResultKt.b(r13)
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r13 = r12.this$0     // Catch:{ all -> 0x002f }
            rv.a r6 = r13.F()     // Catch:{ all -> 0x002f }
            java.lang.String r7 = r12.$subjectId     // Catch:{ all -> 0x002f }
            r12.label = r4     // Catch:{ all -> 0x002f }
            r8 = 0
            r10 = 2
            r11 = 0
            r9 = r12
            java.lang.Object r13 = rv.a.C0841a.e(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x002f }
            if (r13 != r0) goto L_0x0049
            return r0
        L_0x0049:
            com.tn.lib.net.bean.BaseDto r13 = (com.tn.lib.net.bean.BaseDto) r13     // Catch:{ all -> 0x002f }
            java.lang.String r1 = r13.getCode()     // Catch:{ all -> 0x002f }
            java.lang.String r4 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r4)     // Catch:{ all -> 0x002f }
            if (r1 != 0) goto L_0x0059
            r13 = r5
            goto L_0x005f
        L_0x0059:
            java.lang.Object r13 = r13.getData()     // Catch:{ all -> 0x002f }
            com.transsion.ugcvideodetail.api.bean.UGCVideo r13 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r13     // Catch:{ all -> 0x002f }
        L_0x005f:
            r1 = r13
            goto L_0x007d
        L_0x0061:
            lg.a$a r6 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "getVideoDetailBySubject error:"
            r1.append(r4)
            r1.append(r13)
            java.lang.String r8 = r1.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "UGCImmVideoDetailViewModel"
            r9 = 0
            lg.a.C0299a.l(r6, r7, r8, r9, r10, r11)
            r1 = r5
        L_0x007d:
            if (r1 == 0) goto L_0x0084
            java.lang.String r13 = r1.getUgcVideoId()     // Catch:{ all -> 0x0028 }
            goto L_0x0085
        L_0x0084:
            r13 = r5
        L_0x0085:
            if (r13 == 0) goto L_0x00b9
            int r4 = r13.length()     // Catch:{ all -> 0x0028 }
            if (r4 != 0) goto L_0x008e
            goto L_0x00b9
        L_0x008e:
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r4 = r12.this$0     // Catch:{ all -> 0x0028 }
            r12.L$0 = r1     // Catch:{ all -> 0x0028 }
            r12.label = r3     // Catch:{ all -> 0x0028 }
            java.lang.Object r13 = r4.y(r13, r12)     // Catch:{ all -> 0x0028 }
            if (r13 != r0) goto L_0x009b
            return r0
        L_0x009b:
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r13 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r13     // Catch:{ all -> 0x0028 }
            goto L_0x00ba
        L_0x009e:
            lg.a$a r6 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getVideoPlayInfoBySubject error:"
            r3.append(r4)
            r3.append(r13)
            java.lang.String r8 = r3.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "UGCImmVideoDetailViewModel"
            r9 = 0
            lg.a.C0299a.l(r6, r7, r8, r9, r10, r11)
        L_0x00b9:
            r13 = r5
        L_0x00ba:
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel r3 = r12.this$0
            r12.L$0 = r5
            r12.label = r2
            java.lang.Object r13 = r3.a1(r1, r13, r12)
            if (r13 != r0) goto L_0x00c7
            return r0
        L_0x00c7:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.ugcvideodetail.hepler;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import px.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$saveHistoryInner$2", f = "UGCVideoFloatManager.kt", l = {86}, m = "invokeSuspend")
/* compiled from: source */
final class UGCVideoFloatManager$saveHistoryInner$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $floatBean;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCVideoFloatManager$saveHistoryInner$2(a aVar, Continuation<? super UGCVideoFloatManager$saveHistoryInner$2> continuation) {
        super(2, continuation);
        this.$floatBean = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UGCVideoFloatManager$saveHistoryInner$2 uGCVideoFloatManager$saveHistoryInner$2 = new UGCVideoFloatManager$saveHistoryInner$2(this.$floatBean, continuation);
        uGCVideoFloatManager$saveHistoryInner$2.L$0 = obj;
        return uGCVideoFloatManager$saveHistoryInner$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ad A[Catch:{ all -> 0x0010 }, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x0010 }
            goto L_0x00ae
        L_0x0010:
            r13 = move-exception
            goto L_0x00c0
        L_0x0013:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x001b:
            kotlin.ResultKt.b(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.n0 r13 = (kotlinx.coroutines.n0) r13
            px.a r13 = r12.$floatBean
            if (r13 == 0) goto L_0x00c9
            long r6 = java.lang.System.currentTimeMillis()
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r3 = r13.r()
            int r4 = r13.q()
            int r5 = r13.c()
            long r8 = r13.n()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "stream-----saveHistory, subjectId:"
            r10.append(r11)
            r10.append(r3)
            java.lang.String r3 = " time:"
            r10.append(r3)
            r10.append(r6)
            java.lang.String r3 = ",se:"
            r10.append(r3)
            r10.append(r4)
            java.lang.String r3 = " ep:"
            r10.append(r3)
            r10.append(r5)
            java.lang.String r3 = ", progress:"
            r10.append(r3)
            r10.append(r8)
            java.lang.String r3 = r10.toString()
            java.lang.String r4 = "VideoFloat"
            r1.c(r4, r3, r2)
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0010 }
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r13.v()     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x0089
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r1 = r1.getBelongToCollection()     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x0089
            java.lang.String r1 = r1.getCollectionId()     // Catch:{ all -> 0x0010 }
            if (r1 != 0) goto L_0x0087
            goto L_0x0089
        L_0x0087:
            r4 = r1
            goto L_0x008e
        L_0x0089:
            java.lang.String r1 = r13.r()     // Catch:{ all -> 0x0010 }
            goto L_0x0087
        L_0x008e:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r13.v()     // Catch:{ all -> 0x0010 }
            if (r1 == 0) goto L_0x00ae
            java.lang.String r5 = r1.getUgcVideoId()     // Catch:{ all -> 0x0010 }
            if (r5 == 0) goto L_0x00ae
            com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager r1 = com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager.f68425b     // Catch:{ all -> 0x0010 }
            com.transsion.baselib.db.video.UGCVideoDetailPlayDao r3 = r1.m()     // Catch:{ all -> 0x0010 }
            long r8 = r13.n()     // Catch:{ all -> 0x0010 }
            r12.label = r2     // Catch:{ all -> 0x0010 }
            r10 = r12
            java.lang.Object r13 = r3.k(r4, r5, r6, r8, r10)     // Catch:{ all -> 0x0010 }
            if (r13 != r0) goto L_0x00ae
            return r0
        L_0x00ae:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0010 }
            java.lang.String r1 = "VideoFloat"
            java.lang.String r2 = "saveHistory--end"
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0010 }
            kotlin.Unit r13 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0010 }
            kotlin.Result.m1constructorimpl(r13)     // Catch:{ all -> 0x0010 }
            goto L_0x00c9
        L_0x00c0:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r13 = kotlin.ResultKt.a(r13)
            kotlin.Result.m1constructorimpl(r13)
        L_0x00c9:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager$saveHistoryInner$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCVideoFloatManager$saveHistoryInner$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

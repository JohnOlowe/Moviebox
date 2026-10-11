package com.transsion.edcation.history;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.edcation.history.EducationHistoryFragment$onResume$1", f = "EducationHistoryFragment.kt", l = {93, 94, 96}, m = "invokeSuspend")
/* compiled from: source */
final class EducationHistoryFragment$onResume$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EducationHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EducationHistoryFragment$onResume$1(EducationHistoryFragment educationHistoryFragment, Continuation<? super EducationHistoryFragment$onResume$1> continuation) {
        super(2, continuation);
        this.this$0 = educationHistoryFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EducationHistoryFragment$onResume$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0054 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0025
            if (r1 == r4) goto L_0x0021
            if (r1 == r3) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            kotlin.ResultKt.b(r8)
            goto L_0x0055
        L_0x0015:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001d:
            kotlin.ResultKt.b(r8)
            goto L_0x003e
        L_0x0021:
            kotlin.ResultKt.b(r8)
            goto L_0x0033
        L_0x0025:
            kotlin.ResultKt.b(r8)
            r7.label = r4
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.u0.a(r5, r7)
            if (r8 != r0) goto L_0x0033
            return r0
        L_0x0033:
            com.transsion.edcation.history.EducationHistoryFragment r8 = r7.this$0
            r7.label = r3
            java.lang.Object r8 = r8.i0(r4, r7)
            if (r8 != r0) goto L_0x003e
            return r0
        L_0x003e:
            java.util.List r8 = (java.util.List) r8
            kotlinx.coroutines.a2 r1 = kotlinx.coroutines.y0.c()
            com.transsion.edcation.history.EducationHistoryFragment$onResume$1$1 r3 = new com.transsion.edcation.history.EducationHistoryFragment$onResume$1$1
            com.transsion.edcation.history.EducationHistoryFragment r4 = r7.this$0
            r5 = 0
            r3.<init>(r4, r8, r5)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.i.g(r1, r3, r7)
            if (r8 != r0) goto L_0x0055
            return r0
        L_0x0055:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.edcation.history.EducationHistoryFragment$onResume$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((EducationHistoryFragment$onResume$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

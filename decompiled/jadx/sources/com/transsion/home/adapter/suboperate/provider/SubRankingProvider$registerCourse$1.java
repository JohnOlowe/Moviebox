package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.CourseManager;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1", f = "SubRankingProvider.kt", l = {113}, m = "invokeSuspend")
/* compiled from: source */
final class SubRankingProvider$registerCourse$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SubRankingProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubRankingProvider$registerCourse$1(SubRankingProvider subRankingProvider, Continuation<? super SubRankingProvider$registerCourse$1> continuation) {
        super(2, continuation);
        this.this$0 = subRankingProvider;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubRankingProvider$registerCourse$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            x0 k11 = CourseManager.f53240a.k();
            final SubRankingProvider subRankingProvider = this.this$0;
            AnonymousClass1 r12 = new c() {
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
                    	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
                    */
                /* JADX WARNING: Removed duplicated region for block: B:19:0x0063  */
                /* JADX WARNING: Removed duplicated region for block: B:32:0x00ad A[EDGE_INSN: B:32:0x00ad->B:30:0x00ad ?: BREAK  , SYNTHETIC] */
                /* renamed from: a */
                public final java.lang.Object emit(com.transsion.edcation.bean.CourseBean r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1$emit$1
                        if (r0 == 0) goto L_0x0013
                        r0 = r12
                        com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1$emit$1 r0 = (com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1$emit$1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L_0x0013
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L_0x0018
                    L_0x0013:
                        com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1$emit$1 r0 = new com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1$emit$1
                        r0.<init>(r10, r12)
                    L_0x0018:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L_0x0040
                        if (r2 != r3) goto L_0x0038
                        int r11 = r0.I$0
                        java.lang.Object r2 = r0.L$2
                        java.util.Iterator r2 = (java.util.Iterator) r2
                        java.lang.Object r4 = r0.L$1
                        com.transsion.home.adapter.suboperate.provider.SubRankingProvider r4 = (com.transsion.home.adapter.suboperate.provider.SubRankingProvider) r4
                        java.lang.Object r5 = r0.L$0
                        com.transsion.edcation.bean.CourseBean r5 = (com.transsion.edcation.bean.CourseBean) r5
                        kotlin.ResultKt.b(r12)
                        goto L_0x00a7
                    L_0x0038:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L_0x0040:
                        kotlin.ResultKt.b(r12)
                        com.transsion.home.adapter.suboperate.provider.SubRankingProvider r12 = r3
                        com.transsion.home.bean.OperateItem r12 = r12.f53675g
                        if (r12 == 0) goto L_0x00ad
                        java.util.List r12 = r12.getRankings()
                        if (r12 == 0) goto L_0x00ad
                        java.lang.Iterable r12 = (java.lang.Iterable) r12
                        com.transsion.home.adapter.suboperate.provider.SubRankingProvider r2 = r3
                        java.util.Iterator r12 = r12.iterator()
                        r4 = 0
                        r9 = r2
                        r2 = r12
                        r12 = r9
                    L_0x005d:
                        boolean r5 = r2.hasNext()
                        if (r5 == 0) goto L_0x00ad
                        java.lang.Object r5 = r2.next()
                        int r6 = r4 + 1
                        if (r4 >= 0) goto L_0x006e
                        kotlin.collections.CollectionsKt.u()
                    L_0x006e:
                        com.transsion.moviedetailapi.bean.Subject r5 = (com.transsion.moviedetailapi.bean.Subject) r5
                        java.lang.String r7 = r11.getSubjectId()
                        java.lang.String r8 = r5.getSubjectId()
                        boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
                        if (r7 == 0) goto L_0x00ab
                        int r7 = r11.getSeenStatus()
                        java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.d(r7)
                        r5.setSeenStatus(r7)
                        kotlinx.coroutines.a2 r5 = kotlinx.coroutines.y0.c()
                        com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1$1$1 r7 = new com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1$1$1
                        r8 = 0
                        r7.<init>(r12, r4, r11, r8)
                        r0.L$0 = r11
                        r0.L$1 = r12
                        r0.L$2 = r2
                        r0.I$0 = r6
                        r0.label = r3
                        java.lang.Object r4 = kotlinx.coroutines.i.g(r5, r7, r0)
                        if (r4 != r1) goto L_0x00a4
                        return r1
                    L_0x00a4:
                        r5 = r11
                        r4 = r12
                        r11 = r6
                    L_0x00a7:
                        r12 = r4
                        r4 = r11
                        r11 = r5
                        goto L_0x005d
                    L_0x00ab:
                        r4 = r6
                        goto L_0x005d
                    L_0x00ad:
                        kotlin.Unit r11 = kotlin.Unit.f74408a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1.AnonymousClass1.emit(com.transsion.edcation.bean.CourseBean, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (k11.a(r12, this) == f11) {
                return f11;
            }
        } else if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubRankingProvider$registerCourse$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

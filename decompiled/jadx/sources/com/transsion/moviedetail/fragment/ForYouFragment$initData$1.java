package com.transsion.moviedetail.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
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
@DebugMetadata(c = "com.transsion.moviedetail.fragment.ForYouFragment$initData$1", f = "ForYouFragment.kt", l = {252}, m = "invokeSuspend")
/* compiled from: source */
final class ForYouFragment$initData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ForYouFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1", f = "ForYouFragment.kt", l = {253}, m = "invokeSuspend")
    /* renamed from: com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(forYouFragment, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                x0 k11 = CourseManager.f53240a.k();
                final ForYouFragment forYouFragment = forYouFragment;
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
                            boolean r0 = r12 instanceof com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1$emit$1
                            if (r0 == 0) goto L_0x0013
                            r0 = r12
                            com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1$emit$1 r0 = (com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1$emit$1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1$emit$1 r0 = new com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1$emit$1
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
                            com.transsion.moviedetail.fragment.ForYouFragment r4 = (com.transsion.moviedetail.fragment.ForYouFragment) r4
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
                            com.transsion.moviedetail.fragment.ForYouFragment r12 = r3
                            com.chad.library.adapter.base.BaseQuickAdapter r12 = r12.f55888h
                            if (r12 == 0) goto L_0x00ad
                            java.util.List r12 = r12.getData()
                            if (r12 == 0) goto L_0x00ad
                            java.lang.Iterable r12 = (java.lang.Iterable) r12
                            com.transsion.moviedetail.fragment.ForYouFragment r2 = r3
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
                            com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1$1$1 r7 = new com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1$1$1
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
                        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.fragment.ForYouFragment$initData$1.AnonymousClass1.AnonymousClass1.emit(com.transsion.edcation.bean.CourseBean, kotlin.coroutines.Continuation):java.lang.Object");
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
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ForYouFragment$initData$1(ForYouFragment forYouFragment, Continuation<? super ForYouFragment$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = forYouFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouFragment$initData$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            final ForYouFragment forYouFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 r32 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (RepeatOnLifecycleKt.b(forYouFragment, state, r32, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ForYouFragment$initData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.bean.CourseBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$registerCourse$1", f = "SubMyCourseProvider.kt", l = {83}, m = "invokeSuspend")
/* compiled from: source */
final class SubMyCourseProvider$registerCourse$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SubMyCourseProvider this$0;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/transsion/edcation/bean/CourseBean;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$registerCourse$1$1", f = "SubMyCourseProvider.kt", l = {85}, m = "invokeSuspend")
    /* renamed from: com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$registerCourse$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CourseBean, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 r02 = new AnonymousClass1(subMyCourseProvider, continuation);
            r02.L$0 = obj;
            return r02;
        }

        public final Object invoke(CourseBean courseBean, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(courseBean, continuation)).invokeSuspend(Unit.f74408a);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                subMyCourseProvider.f53661h = (CourseBean) this.L$0;
                a2 c11 = kotlinx.coroutines.y0.c();
                final SubMyCourseProvider subMyCourseProvider = subMyCourseProvider;
                AnonymousClass1 r12 = new Function2<n0, Continuation<? super Unit>, Object>((Continuation<? super AnonymousClass1>) null) {
                    int label;

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        SubMyCourseProvider$registerCourse$1(SubMyCourseProvider subMyCourseProvider, Continuation<? super SubMyCourseProvider$registerCourse$1> continuation) {
                            super(2, continuation);
                            this.this$0 = subMyCourseProvider;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new SubMyCourseProvider$registerCourse$1(this.this$0, continuation);
                        }

                        public final Object invokeSuspend(Object obj) {
                            Object f11 = IntrinsicsKt.f();
                            int i11 = this.label;
                            if (i11 == 0) {
                                ResultKt.b(obj);
                                y0 m11 = CourseManager.f53240a.m();
                                final SubMyCourseProvider subMyCourseProvider = this.this$0;
                                AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
                                this.label = 1;
                                if (d.i(m11, r12, this) == f11) {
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
                            return ((SubMyCourseProvider$registerCourse$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
                        }
                    }

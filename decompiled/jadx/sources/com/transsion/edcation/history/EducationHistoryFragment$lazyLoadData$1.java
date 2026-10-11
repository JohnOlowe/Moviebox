package com.transsion.edcation.history;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import r6.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.edcation.history.EducationHistoryFragment$lazyLoadData$1", f = "EducationHistoryFragment.kt", l = {72, 74}, m = "invokeSuspend")
/* compiled from: source */
final class EducationHistoryFragment$lazyLoadData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EducationHistoryFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.edcation.history.EducationHistoryFragment$lazyLoadData$1$1", f = "EducationHistoryFragment.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.edcation.history.EducationHistoryFragment$lazyLoadData$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(educationHistoryFragment2, list, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            EducationHistoryAdapter f02;
            f h02;
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                if (educationHistoryFragment2.f53275c > 0) {
                    EducationHistoryAdapter f03 = educationHistoryFragment2.f53273a;
                    if (f03 != null) {
                        f03.n1(list);
                    }
                } else {
                    EducationHistoryAdapter f04 = educationHistoryFragment2.f53273a;
                    if (f04 != null) {
                        f04.Y0(educationHistoryFragment2.j0());
                    }
                }
                if (!(list.size() >= educationHistoryFragment2.f53276d || (f02 = educationHistoryFragment2.f53273a) == null || (h02 = f02.h0()) == null)) {
                    f.u(h02, false, 1, (Object) null);
                }
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EducationHistoryFragment$lazyLoadData$1(EducationHistoryFragment educationHistoryFragment, Continuation<? super EducationHistoryFragment$lazyLoadData$1> continuation) {
        super(2, continuation);
        this.this$0 = educationHistoryFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EducationHistoryFragment$lazyLoadData$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            EducationHistoryFragment educationHistoryFragment = this.this$0;
            this.label = 1;
            obj = educationHistoryFragment.i0(true, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final List list = (List) obj;
        a2 c11 = y0.c();
        final EducationHistoryFragment educationHistoryFragment2 = this.this$0;
        AnonymousClass1 r32 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
        this.label = 2;
        if (i.g(c11, r32, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((EducationHistoryFragment$lazyLoadData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

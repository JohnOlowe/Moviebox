package com.transsion.home.adapter.suboperate.provider;

import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.edcation.bean.CourseBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$updateCurrentCourse$2", f = "SubMyCourseProvider.kt", l = {140, 148}, m = "invokeSuspend")
/* compiled from: source */
final class SubMyCourseProvider$updateCurrentCourse$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SubMyCourseProvider this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$updateCurrentCourse$2$1", f = "SubMyCourseProvider.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$updateCurrentCourse$2$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(subMyCourseProvider, f11, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                SubMyCourseProvider subMyCourseProvider = subMyCourseProvider;
                subMyCourseProvider.U(subMyCourseProvider.f53660g, RangesKt.h(f11, 100.0f));
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubMyCourseProvider$updateCurrentCourse$2(SubMyCourseProvider subMyCourseProvider, Continuation<? super SubMyCourseProvider$updateCurrentCourse$2> continuation) {
        super(2, continuation);
        this.this$0 = subMyCourseProvider;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubMyCourseProvider$updateCurrentCourse$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j11;
        int i11;
        final float f11;
        Integer durationSeconds;
        String str;
        Object f12 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            VideoDetailPlayDao G = this.this$0.O();
            CourseBean E = this.this$0.f53661h;
            if (E == null || (str = E.getSubjectId()) == null) {
                str = "";
            }
            this.label = 1;
            obj = G.g(str, this);
            if (obj == f12) {
                return f12;
            }
        } else if (i12 == 1) {
            ResultKt.b(obj);
        } else if (i12 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Long l11 = (Long) obj;
        if (l11 != null) {
            j11 = l11.longValue();
        } else {
            j11 = 0;
        }
        CourseBean E2 = this.this$0.f53661h;
        if (E2 == null || (durationSeconds = E2.getDurationSeconds()) == null) {
            i11 = 0;
        } else {
            i11 = durationSeconds.intValue();
        }
        if (i11 > 0) {
            f11 = ((((float) j11) * 1.0f) / ((float) i11)) / 10.0f;
        } else {
            f11 = 0.0f;
        }
        a2 c11 = y0.c();
        final SubMyCourseProvider subMyCourseProvider = this.this$0;
        AnonymousClass1 r32 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
        this.label = 2;
        if (i.g(c11, r32, this) == f12) {
            return f12;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubMyCourseProvider$updateCurrentCourse$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

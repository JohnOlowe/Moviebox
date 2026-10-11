package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder$registerCourse$1", f = "SubFeedsEducationProvider.kt", l = {168}, m = "invokeSuspend")
/* compiled from: source */
final class SubFeedsEducationProvider$MyViewHolder$registerCourse$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SubFeedsEducationProvider.MyViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubFeedsEducationProvider$MyViewHolder$registerCourse$1(SubFeedsEducationProvider.MyViewHolder myViewHolder, Continuation<? super SubFeedsEducationProvider$MyViewHolder$registerCourse$1> continuation) {
        super(2, continuation);
        this.this$0 = myViewHolder;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubFeedsEducationProvider$MyViewHolder$registerCourse$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            x0 k11 = CourseManager.f53240a.k();
            final SubFeedsEducationProvider.MyViewHolder myViewHolder = this.this$0;
            AnonymousClass1 r12 = new c() {

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1", f = "SubFeedsEducationProvider.kt", l = {}, m = "invokeSuspend")
                /* renamed from: com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1  reason: invalid class name */
                /* compiled from: source */
                static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                    int label;

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(myViewHolder, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.f();
                        if (this.label == 0) {
                            ResultKt.b(obj);
                            myViewHolder.k();
                            return Unit.f74408a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
                    }
                }

                /* renamed from: a */
                public final Object emit(CourseBean courseBean, Continuation continuation) {
                    String str;
                    Subject feedsSubject;
                    Subject feedsSubject2;
                    OperateItem f11 = myViewHolder.f53636c;
                    if (f11 == null || (feedsSubject2 = f11.getFeedsSubject()) == null) {
                        str = null;
                    } else {
                        str = feedsSubject2.getSubjectId();
                    }
                    if (!Intrinsics.c(str, courseBean.getSubjectId())) {
                        return Unit.f74408a;
                    }
                    OperateItem f12 = myViewHolder.f53636c;
                    if (!(f12 == null || (feedsSubject = f12.getFeedsSubject()) == null)) {
                        feedsSubject.setSeenStatus(Boxing.d(courseBean.getSeenStatus()));
                    }
                    a2 c11 = y0.c();
                    final SubFeedsEducationProvider.MyViewHolder myViewHolder = myViewHolder;
                    Object g11 = i.g(c11, new AnonymousClass1((Continuation<? super AnonymousClass1>) null), continuation);
                    if (g11 == IntrinsicsKt.f()) {
                        return g11;
                    }
                    return Unit.f74408a;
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
        return ((SubFeedsEducationProvider$MyViewHolder$registerCourse$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

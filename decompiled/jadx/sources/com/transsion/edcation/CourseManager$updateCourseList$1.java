package com.transsion.edcation;

import com.transsion.edcation.bean.CourseBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.edcation.CourseManager$updateCourseList$1", f = "CourseManager.kt", l = {220, 221}, m = "invokeSuspend")
/* compiled from: source */
final class CourseManager$updateCourseList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<CourseBean> $list;
    final /* synthetic */ String $page;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CourseManager$updateCourseList$1(String str, List<CourseBean> list, Continuation<? super CourseManager$updateCourseList$1> continuation) {
        super(2, continuation);
        this.$page = str;
        this.$list = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CourseManager$updateCourseList$1(this.$page, this.$list, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List<CourseBean> list;
        CourseBean courseBean;
        List<CourseBean> list2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (Intrinsics.c(this.$page, "1")) {
                list2 = this.$list;
            } else {
                list2 = (List) CourseManager.f53240a.i().getValue();
                if (list2 == null) {
                    list2 = new ArrayList<>();
                }
                List<CourseBean> list3 = this.$list;
                if (list3 != null) {
                    list2.addAll(list3);
                }
            }
            list = list2;
            y0 i12 = CourseManager.f53240a.i();
            this.L$0 = list;
            this.label = 1;
            if (i12.emit(list, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            list = (List) this.L$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        y0 m11 = CourseManager.f53240a.m();
        if (list != null) {
            courseBean = (CourseBean) CollectionsKt.k0(list);
        } else {
            courseBean = null;
        }
        this.L$0 = null;
        this.label = 2;
        if (m11.emit(courseBean, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((CourseManager$updateCourseList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

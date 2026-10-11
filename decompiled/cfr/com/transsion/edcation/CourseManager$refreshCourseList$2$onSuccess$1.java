/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.edcation.bean.CourseListResp;
import com.transsion.moviedetailapi.bean.Pager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class CourseManager$refreshCourseList$2$onSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ CourseListResp $data;
    final /* synthetic */ String $updateId;
    int label;

    CourseManager$refreshCourseList$2$onSuccess$1(CourseListResp courseListResp, String string2, Continuation continuation) {
        this.$data = courseListResp;
        this.$updateId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CourseListResp courseListResp = this.$data;
        String string2 = this.$updateId;
        object = new CourseManager$refreshCourseList$2$onSuccess$1(courseListResp, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CourseManager$refreshCourseList$2$onSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CourseManager$refreshCourseList$2$onSuccess$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        Object var4_4 = null;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            void var6_12;
            ResultKt.b(object);
            object = CourseManager.a.j();
            CourseListResp courseListResp = this.$data;
            if (courseListResp != null) {
                Pager pager = courseListResp.getPager();
            } else {
                n8 = 0;
                Object var6_11 = null;
            }
            this.label = n9;
            object = object.emit(var6_12, this);
            if (object == object2) {
                return object2;
            }
        }
        object = this.$data;
        if (object != null && (object = ((CourseListResp)object).getItems()) != null) {
            void var4_6;
            CourseBean courseBean;
            object = (Iterable)object;
            object2 = this.$updateId;
            object = object.iterator();
            while ((n8 = (int)(object.hasNext() ? '\u0001' : '\u0000')) != 0) {
                Object t8;
                Object object3 = t8 = object.next();
                object3 = ((CourseBean)t8).getSubjectId();
                n9 = Intrinsics.c(object3, object2) ? '\u0001' : '\u0000';
                if (n9 == 0) continue;
                Object t9 = t8;
                break;
            }
            if ((courseBean = (CourseBean)var4_6) != null) {
                object = CourseManager.a;
                CourseManager.e((CourseManager)object, courseBean);
            }
        }
        return Unit.a;
    }
}


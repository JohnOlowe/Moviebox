/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.bean.CourseBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class CourseManager$updateCourseList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $list;
    final /* synthetic */ String $page;
    Object L$0;
    int label;

    CourseManager$updateCourseList$1(String string2, List list2, Continuation continuation) {
        this.$page = string2;
        this.$list = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$page;
        List list2 = this.$list;
        object = new CourseManager$updateCourseList$1(string2, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CourseManager$updateCourseList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CourseManager$updateCourseList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 2;
        int n10 = 1;
        if (n8 != 0) {
            if (n8 != n10) {
                if (n8 == n9) {
                    ResultKt.b(object);
                    return Unit.a;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object2 = (List)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$page;
            object2 = "1";
            boolean bl = Intrinsics.c(object, object2);
            if (bl) {
                object = this.$list;
            } else {
                object = (List)CourseManager.a.i().getValue();
                if (object == null) {
                    object = new ArrayList();
                }
                if ((object2 = this.$list) != null) {
                    object2 = (Collection)object2;
                    object.addAll(object2);
                }
            }
            object2 = object;
            object = CourseManager.a.i();
            this.L$0 = object2;
            this.label = n10;
            object = object.emit(object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = CourseManager.a.m();
        n10 = 0;
        if (object2 != null) {
            object2 = (CourseBean)CollectionsKt.k0((List)object2);
        } else {
            n8 = 0;
            object2 = null;
        }
        this.L$0 = null;
        this.label = n9;
        object = object.emit(object2, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}


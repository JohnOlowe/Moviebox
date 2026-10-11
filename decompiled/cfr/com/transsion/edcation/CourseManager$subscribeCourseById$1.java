/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import android.util.Log;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.CourseManager$subscribeCourseById$1$a;
import com.transsion.edcation.CourseManager$subscribeCourseById$1$b;
import com.transsion.edcation.bean.CourseBody;
import com.transsion.edcation.c;
import com.transsion.edcation.c$a;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lz.h;
import qz.a;
import sg.d;

final class CourseManager$subscribeCourseById$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Integer $status;
    final /* synthetic */ String $subjectId;
    int label;

    CourseManager$subscribeCourseById$1(Integer n8, String string2, Continuation continuation) {
        this.$status = n8;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Integer n8 = this.$status;
        String string2 = this.$subjectId;
        object = new CourseManager$subscribeCourseById$1(n8, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CourseManager$subscribeCourseById$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CourseManager$subscribeCourseById$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            int n10;
            Object object2;
            Object object3;
            Object object4;
            block23: {
                block22: {
                    ResultKt.b(object);
                    object = this.$status;
                    object4 = this.$subjectId;
                    object3 = null;
                    object2 = Result.Companion;
                    n10 = 1;
                    if (object == null) break block22;
                    n9 = (Integer)object;
                    if (n9 != 0) break block22;
                    n9 = n10;
                    break block23;
                }
                n9 = 0;
                object = null;
            }
            Object object5 = CourseManager.a;
            object5 = CourseManager.c((CourseManager)object5);
            CourseBody courseBody = new CourseBody((String)object4, n9);
            object2 = c$a.d((c)object5, null, courseBody, n10, null);
            object5 = a.c();
            object2 = ((j)object2).v((Scheduler)object5);
            object5 = CourseManager$subscribeCourseById$1$a.a;
            object2 = ((j)object2).x((h)object5);
            object5 = d.a;
            object5 = ((d)object5).c();
            object2 = ((j)object2).f((n)object5);
            object5 = new CourseManager$subscribeCourseById$1$b(n9, (String)object4);
            ((j)object2).subscribe((o)object5);
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object4 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            n8 = Result.isFailure-impl(object) ? '\u0001' : '\u0000';
            if (n8 == 0) {
                object3 = object;
            }
            object3 = (Unit)object3;
            if (object3 != null) {
                object = new StringBuilder();
                ((StringBuilder)object).append("error: ");
                ((StringBuilder)object).append(object3);
                object = ((StringBuilder)object).toString();
                object4 = "subscribeCourse";
                Log.e((String)object4, (String)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


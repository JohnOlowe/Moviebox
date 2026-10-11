/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import android.util.Log;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.CourseManager$subscribeCourse$1$a;
import com.transsion.edcation.CourseManager$subscribeCourse$1$b;
import com.transsion.edcation.bean.CourseBody;
import com.transsion.edcation.c;
import com.transsion.edcation.c$a;
import com.transsion.moviedetailapi.bean.Subject;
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

final class CourseManager$subscribeCourse$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $course;
    final /* synthetic */ Boolean $subscribeStatus;
    int label;

    CourseManager$subscribeCourse$1(Subject subject, Boolean bl, Continuation continuation) {
        this.$course = subject;
        this.$subscribeStatus = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$course;
        Boolean bl = this.$subscribeStatus;
        object = new CourseManager$subscribeCourse$1(subject, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CourseManager$subscribeCourse$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CourseManager$subscribeCourse$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        int n8;
        block10: {
            Throwable throwable2;
            block9: {
                Object object4;
                IntrinsicsKt.f();
                n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.$course;
                object3 = this.$subscribeStatus;
                object2 = null;
                try {
                    object4 = Result.Companion;
                    object4 = ((Subject)object).getSubjectId();
                    if (object4 == null) {
                        return Unit.a;
                    }
                }
                catch (Throwable throwable2) {
                    break block9;
                }
                int n9 = 0;
                int n10 = 1;
                if (object3 != null) {
                    n9 = ((Boolean)object3).booleanValue();
                } else {
                    object3 = ((Subject)object).getSeenStatus();
                    if (object3 != null && (n8 = ((Integer)object3).intValue()) == 0) {
                        n9 = n10;
                    }
                }
                object3 = CourseManager.a;
                object3 = CourseManager.c((CourseManager)object3);
                CourseBody courseBody = new CourseBody((String)object4, n9);
                object3 = c$a.d((c)object3, null, courseBody, n10, null);
                object4 = a.c();
                object3 = ((j)object3).v((Scheduler)object4);
                object4 = CourseManager$subscribeCourse$1$a.a;
                object3 = ((j)object3).x((h)object4);
                object4 = d.a;
                object4 = ((d)object4).c();
                object3 = ((j)object3).f((n)object4);
                object4 = new CourseManager$subscribeCourse$1$b((Subject)object, n9);
                ((j)object3).subscribe((o)object4);
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block10;
            }
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        n8 = Result.isFailure-impl(object) ? '\u0001' : '\u0000';
        if (n8 == 0) {
            object2 = object;
        }
        object2 = (Unit)object2;
        if (object2 != null) {
            object = new StringBuilder();
            ((StringBuilder)object).append("error: ");
            ((StringBuilder)object).append(object2);
            object = ((StringBuilder)object).toString();
            object3 = "subscribeCourse";
            Log.e((String)object3, (String)object);
        }
        return Unit.a;
    }
}


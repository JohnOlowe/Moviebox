/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.bean.CourseBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class CourseManager$notifyCourse$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ CourseBean $course;
    int label;

    CourseManager$notifyCourse$1(CourseBean courseBean, Continuation continuation) {
        this.$course = courseBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CourseBean courseBean = this.$course;
        object = new CourseManager$notifyCourse$1(courseBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CourseManager$notifyCourse$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CourseManager$notifyCourse$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            CourseBean courseBean;
            int n8;
            Object object2;
            block6: {
                int n9;
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object = CourseManager.a;
                courseBean = this.$course;
                this.label = n9;
                object = CourseManager.f((CourseManager)object, courseBean, this);
                if (object == object2) {
                    return object2;
                }
            }
            object = CourseManager.a.k();
            courseBean = this.$course;
            this.label = n8;
            object = object.emit(courseBean, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}


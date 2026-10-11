/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$updateCurrentCourse$2$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class SubMyCourseProvider$updateCurrentCourse$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubMyCourseProvider this$0;

    SubMyCourseProvider$updateCurrentCourse$2(SubMyCourseProvider subMyCourseProvider, Continuation continuation) {
        this.this$0 = subMyCourseProvider;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubMyCourseProvider subMyCourseProvider = this.this$0;
        object = new SubMyCourseProvider$updateCurrentCourse$2(subMyCourseProvider, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubMyCourseProvider$updateCurrentCourse$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubMyCourseProvider$updateCurrentCourse$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            float f9;
            float f10;
            int n8;
            Object object2;
            float f11;
            int n9;
            int n10;
            int n11;
            Object object3;
            block11: {
                block7: {
                    block8: {
                        block9: {
                            object3 = IntrinsicsKt.f();
                            n11 = this.label;
                            n10 = 2;
                            n9 = 1;
                            f11 = Float.MIN_VALUE;
                            if (n11 == 0) break block7;
                            if (n11 == n9) break block8;
                            if (n11 != n10) break block9;
                            ResultKt.b(object);
                            break block10;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block11;
                }
                ResultKt.b(object);
                object = SubMyCourseProvider.G(this.this$0);
                object2 = SubMyCourseProvider.E(this.this$0);
                if (object2 == null || (object2 = ((CourseBean)object2).getSubjectId()) == null) {
                    object2 = "";
                }
                this.label = n9;
                if ((object = object.g((String)object2, this)) == object3) {
                    return object3;
                }
            }
            object = (Long)object;
            long l8 = object != null ? (Long)object : 0L;
            object = SubMyCourseProvider.E(this.this$0);
            if (object != null && (object = ((CourseBean)object).getDurationSeconds()) != null) {
                n8 = (Integer)object;
            } else {
                n8 = 0;
                f10 = 0.0f;
                object = null;
            }
            if (n8 > 0) {
                f9 = l8;
                n9 = 1065353216;
                f11 = 1.0f;
                f9 *= f11;
                f10 = n8;
                f9 /= f10;
                n8 = 1092616192;
                f10 = 10.0f;
                f9 /= f10;
            } else {
                n11 = 0;
                f9 = 0.0f;
                object2 = null;
            }
            object = y0.c();
            SubMyCourseProvider subMyCourseProvider = this.this$0;
            SubMyCourseProvider$updateCurrentCourse$2$1 subMyCourseProvider$updateCurrentCourse$2$1 = new SubMyCourseProvider$updateCurrentCourse$2$1(subMyCourseProvider, f9, null);
            this.label = n10;
            object = i.g((CoroutineContext)object, subMyCourseProvider$updateCurrentCourse$2$1, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}


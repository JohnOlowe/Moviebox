/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$registerCourse$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

final class SubMyCourseProvider$registerCourse$1$1
extends SuspendLambda
implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubMyCourseProvider this$0;

    SubMyCourseProvider$registerCourse$1$1(SubMyCourseProvider subMyCourseProvider, Continuation continuation) {
        this.this$0 = subMyCourseProvider;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubMyCourseProvider subMyCourseProvider = this.this$0;
        SubMyCourseProvider$registerCourse$1$1 subMyCourseProvider$registerCourse$1$1 = new SubMyCourseProvider$registerCourse$1$1(subMyCourseProvider, continuation);
        subMyCourseProvider$registerCourse$1$1.L$0 = object;
        return subMyCourseProvider$registerCourse$1$1;
    }

    public final Object invoke(CourseBean serializable, Continuation object) {
        serializable = (SubMyCourseProvider$registerCourse$1$1)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((SubMyCourseProvider$registerCourse$1$1)serializable).invokeSuspend(object);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (CourseBean)this.L$0;
            SubMyCourseProvider.H(this.this$0, (CourseBean)object);
            object = y0.c();
            SubMyCourseProvider subMyCourseProvider = this.this$0;
            SubMyCourseProvider$registerCourse$1$1$1 subMyCourseProvider$registerCourse$1$1$1 = new SubMyCourseProvider$registerCourse$1$1$1(subMyCourseProvider, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, subMyCourseProvider$registerCourse$1$1$1, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


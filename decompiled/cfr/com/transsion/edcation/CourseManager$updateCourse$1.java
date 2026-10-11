/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.transsion.edcation.CourseManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class CourseManager$updateCourse$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CourseManager this$0;

    CourseManager$updateCourse$1(CourseManager courseManager, Continuation continuation) {
        this.this$0 = courseManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return CourseManager.f(this.this$0, null, this);
    }
}


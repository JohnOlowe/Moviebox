package com.transsion.edcation;

import com.transsion.edcation.bean.CourseBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.edcation.CourseManager", f = "CourseManager.kt", l = {240, 241}, m = "updateCourse")
/* compiled from: source */
final class CourseManager$updateCourse$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CourseManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CourseManager$updateCourse$1(CourseManager courseManager, Continuation<? super CourseManager$updateCourse$1> continuation) {
        super(continuation);
        this.this$0 = courseManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.x((CourseBean) null, this);
    }
}

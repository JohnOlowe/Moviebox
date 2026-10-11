/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.list.MyCourseListFragment;
import com.transsion.edcation.list.MyCourseListFragment$initViewModel$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.n0;

final class MyCourseListFragment$initViewModel$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MyCourseListFragment this$0;

    MyCourseListFragment$initViewModel$1$1(MyCourseListFragment myCourseListFragment, Continuation continuation) {
        this.this$0 = myCourseListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MyCourseListFragment myCourseListFragment = this.this$0;
        MyCourseListFragment$initViewModel$1$1 myCourseListFragment$initViewModel$1$1 = new MyCourseListFragment$initViewModel$1$1(myCourseListFragment, continuation);
        myCourseListFragment$initViewModel$1$1.L$0 = object;
        return myCourseListFragment$initViewModel$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MyCourseListFragment$initViewModel$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MyCourseListFragment$initViewModel$1$1)object).invokeSuspend(object2);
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
            object = (n0)this.L$0;
            y0 y02 = CourseManager.a.i();
            MyCourseListFragment myCourseListFragment = this.this$0;
            MyCourseListFragment$initViewModel$1$1$1 myCourseListFragment$initViewModel$1$1$1 = new MyCourseListFragment$initViewModel$1$1$1((n0)object, myCourseListFragment, null);
            this.label = n9;
            object = d.i(y02, myCourseListFragment$initViewModel$1$1$1, this);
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


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.transsion.edcation.list.MyCourseListFragment;
import com.transsion.edcation.list.MyCourseListFragment$initViewModel$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class MyCourseListFragment$initViewModel$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MyCourseListFragment this$0;

    MyCourseListFragment$initViewModel$1(MyCourseListFragment myCourseListFragment, Continuation continuation) {
        this.this$0 = myCourseListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MyCourseListFragment myCourseListFragment = this.this$0;
        object = new MyCourseListFragment$initViewModel$1(myCourseListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MyCourseListFragment$initViewModel$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MyCourseListFragment$initViewModel$1)object).invokeSuspend(object2);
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
            object = this.this$0.getLifecycle();
            Intrinsics.g(object, "<get-lifecycle>(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            MyCourseListFragment myCourseListFragment = this.this$0;
            MyCourseListFragment$initViewModel$1$1 myCourseListFragment$initViewModel$1$1 = new MyCourseListFragment$initViewModel$1$1(myCourseListFragment, null);
            this.label = n9;
            object = RepeatOnLifecycleKt.a((Lifecycle)object, lifecycle$State, myCourseListFragment$initViewModel$1$1, this);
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


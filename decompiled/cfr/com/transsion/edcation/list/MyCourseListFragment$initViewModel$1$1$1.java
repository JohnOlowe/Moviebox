/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.edcation.list.MyCourseListFragment;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MyCourseListFragment$initViewModel$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ n0 $$this$repeatOnLifecycle;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MyCourseListFragment this$0;

    MyCourseListFragment$initViewModel$1$1$1(n0 n02, MyCourseListFragment myCourseListFragment, Continuation continuation) {
        this.$$this$repeatOnLifecycle = n02;
        this.this$0 = myCourseListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        n0 n02 = this.$$this$repeatOnLifecycle;
        MyCourseListFragment myCourseListFragment = this.this$0;
        MyCourseListFragment$initViewModel$1$1$1 myCourseListFragment$initViewModel$1$1$1 = new MyCourseListFragment$initViewModel$1$1$1(n02, myCourseListFragment, continuation);
        myCourseListFragment$initViewModel$1$1$1.L$0 = object;
        return myCourseListFragment$initViewModel$1$1$1;
    }

    public final Object invoke(List object, Continuation object2) {
        object = (MyCourseListFragment$initViewModel$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MyCourseListFragment$initViewModel$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (List)this.L$0;
            String.valueOf(this.$$this$repeatOnLifecycle);
            Object object2 = new StringBuilder();
            String string2 = "list: ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(object);
            object2 = this.this$0.p0();
            if (object2 != null) {
                object = (Collection)object;
                ((BaseQuickAdapter)object2).n1((Collection)object);
            }
            this.this$0.showContentView();
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


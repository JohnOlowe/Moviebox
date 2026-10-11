/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.edcation.list.MyCourseListFragment;
import com.transsion.moviedetailapi.bean.Pager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

final class MyCourseListFragment$initViewModel$2$1$1
extends SuspendLambda
implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MyCourseListFragment this$0;

    MyCourseListFragment$initViewModel$2$1$1(MyCourseListFragment myCourseListFragment, Continuation continuation) {
        this.this$0 = myCourseListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MyCourseListFragment myCourseListFragment = this.this$0;
        MyCourseListFragment$initViewModel$2$1$1 myCourseListFragment$initViewModel$2$1$1 = new MyCourseListFragment$initViewModel$2$1$1(myCourseListFragment, continuation);
        myCourseListFragment$initViewModel$2$1$1.L$0 = object;
        return myCourseListFragment$initViewModel$2$1$1;
    }

    public final Object invoke(Pager serializable, Continuation object) {
        serializable = (MyCourseListFragment$initViewModel$2$1$1)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((MyCourseListFragment$initViewModel$2$1$1)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            ResultKt.b(object);
            object = (Pager)this.L$0;
            n8 = 0;
            if (object != null) {
                int n9;
                Boolean bl2;
                MyCourseListFragment myCourseListFragment = this.this$0;
                Boolean bl3 = ((Pager)object).getHasMore();
                boolean bl4 = Intrinsics.c(bl3, bl2 = Boxing.a((n9 = 1) != 0));
                if (bl4) {
                    if ((object = ((Pager)object).getNextPage()) == null) {
                        object = "1";
                    }
                    MyCourseListFragment.P0(myCourseListFragment, (String)object);
                    myCourseListFragment.B0();
                } else {
                    bl = false;
                    object = null;
                    BaseListFragment.D0(myCourseListFragment, false, n9, null);
                }
            }
            if (bl = ((BaseListFragment)(object = this.this$0)).A0()) {
                object = this.this$0;
                ((BaseListFragment)object).I0(false);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


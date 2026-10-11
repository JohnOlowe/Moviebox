/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.moviedetail.fragment.ForYouFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ForYouFragment$initData$1$1$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $index;
    final /* synthetic */ CourseBean $it;
    int label;
    final /* synthetic */ ForYouFragment this$0;

    ForYouFragment$initData$1$1$1$1$1(ForYouFragment forYouFragment, int n8, CourseBean courseBean, Continuation continuation) {
        this.this$0 = forYouFragment;
        this.$index = n8;
        this.$it = courseBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ForYouFragment forYouFragment = this.this$0;
        int n8 = this.$index;
        CourseBean courseBean = this.$it;
        object = new ForYouFragment$initData$1$1$1$1$1(forYouFragment, n8, courseBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ForYouFragment$initData$1$1$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ForYouFragment$initData$1$1$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = ForYouFragment.q0(this.this$0);
            if (object != null) {
                n8 = this.$index;
                int n9 = this.$it.getSeenStatus();
                Integer n10 = Boxing.d(n9);
                ((RecyclerView$Adapter)object).notifyItemChanged(n8, n10);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


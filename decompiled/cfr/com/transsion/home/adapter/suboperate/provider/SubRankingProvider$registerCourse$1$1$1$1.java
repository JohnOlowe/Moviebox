/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubRankingProvider$registerCourse$1$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $index;
    final /* synthetic */ CourseBean $it;
    int label;
    final /* synthetic */ SubRankingProvider this$0;

    SubRankingProvider$registerCourse$1$1$1$1(SubRankingProvider subRankingProvider, int n8, CourseBean courseBean, Continuation continuation) {
        this.this$0 = subRankingProvider;
        this.$index = n8;
        this.$it = courseBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubRankingProvider subRankingProvider = this.this$0;
        int n8 = this.$index;
        CourseBean courseBean = this.$it;
        object = new SubRankingProvider$registerCourse$1$1$1$1(subRankingProvider, n8, courseBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubRankingProvider$registerCourse$1$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubRankingProvider$registerCourse$1$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = SubRankingProvider.A(this.this$0);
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


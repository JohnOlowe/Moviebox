/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubRankListProvider$registerCourse$1$1$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $index;
    final /* synthetic */ Subject $subject;
    int label;
    final /* synthetic */ SubRankListProvider this$0;

    SubRankListProvider$registerCourse$1$1$1$1$1(SubRankListProvider subRankListProvider, int n8, Subject subject, Continuation continuation) {
        this.this$0 = subRankListProvider;
        this.$index = n8;
        this.$subject = subject;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubRankListProvider subRankListProvider = this.this$0;
        int n8 = this.$index;
        Subject subject = this.$subject;
        object = new SubRankListProvider$registerCourse$1$1$1$1$1(subRankListProvider, n8, subject, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubRankListProvider$registerCourse$1$1$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubRankListProvider$registerCourse$1$1$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = SubRankListProvider.A(this.this$0);
            if (object != null) {
                n8 = this.$index;
                Subject subject = this.$subject;
                ((RecyclerView$Adapter)object).notifyItemChanged(n8, subject);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


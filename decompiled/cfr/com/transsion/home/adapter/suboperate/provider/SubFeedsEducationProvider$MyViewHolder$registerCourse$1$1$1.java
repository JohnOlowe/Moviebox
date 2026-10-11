/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubFeedsEducationProvider$MyViewHolder this$0;

    SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1(SubFeedsEducationProvider$MyViewHolder myViewHolder, Continuation continuation) {
        this.this$0 = myViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder = this.this$0;
        object = new SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1(subFeedsEducationProvider$MyViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            SubFeedsEducationProvider$MyViewHolder.g(this.this$0);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


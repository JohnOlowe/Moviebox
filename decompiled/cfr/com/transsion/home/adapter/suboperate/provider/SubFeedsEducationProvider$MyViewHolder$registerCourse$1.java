/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.CourseManager;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubFeedsEducationProvider$MyViewHolder$registerCourse$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubFeedsEducationProvider$MyViewHolder this$0;

    SubFeedsEducationProvider$MyViewHolder$registerCourse$1(SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder, Continuation continuation) {
        this.this$0 = subFeedsEducationProvider$MyViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder = this.this$0;
        object = new SubFeedsEducationProvider$MyViewHolder$registerCourse$1(subFeedsEducationProvider$MyViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubFeedsEducationProvider$MyViewHolder$registerCourse$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubFeedsEducationProvider$MyViewHolder$registerCourse$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = CourseManager.a.k();
            SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder = this.this$0;
            SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1 subFeedsEducationProvider$MyViewHolder$registerCourse$1$1 = new SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1(subFeedsEducationProvider$MyViewHolder);
            this.label = n9;
            object = object.a(subFeedsEducationProvider$MyViewHolder$registerCourse$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}


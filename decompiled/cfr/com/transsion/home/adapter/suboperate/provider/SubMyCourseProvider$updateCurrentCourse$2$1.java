/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;

final class SubMyCourseProvider$updateCurrentCourse$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ float $percent;
    int label;
    final /* synthetic */ SubMyCourseProvider this$0;

    SubMyCourseProvider$updateCurrentCourse$2$1(SubMyCourseProvider subMyCourseProvider, float f9, Continuation continuation) {
        this.this$0 = subMyCourseProvider;
        this.$percent = f9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubMyCourseProvider subMyCourseProvider = this.this$0;
        float f9 = this.$percent;
        object = new SubMyCourseProvider$updateCurrentCourse$2$1(subMyCourseProvider, f9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubMyCourseProvider$updateCurrentCourse$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubMyCourseProvider$updateCurrentCourse$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            BaseViewHolder baseViewHolder = SubMyCourseProvider.F((SubMyCourseProvider)object);
            float f9 = RangesKt.h(this.$percent, 100.0f);
            SubMyCourseProvider.I((SubMyCourseProvider)object, baseViewHolder, f9);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


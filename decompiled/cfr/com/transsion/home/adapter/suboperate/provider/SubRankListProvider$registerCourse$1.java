/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.CourseManager;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider$registerCourse$1$1;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubRankListProvider$registerCourse$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubRankListProvider this$0;

    SubRankListProvider$registerCourse$1(SubRankListProvider subRankListProvider, Continuation continuation) {
        this.this$0 = subRankListProvider;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubRankListProvider subRankListProvider = this.this$0;
        object = new SubRankListProvider$registerCourse$1(subRankListProvider, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubRankListProvider$registerCourse$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubRankListProvider$registerCourse$1)object).invokeSuspend(object2);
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
            SubRankListProvider subRankListProvider = this.this$0;
            SubRankListProvider$registerCourse$1$1 subRankListProvider$registerCourse$1$1 = new SubRankListProvider$registerCourse$1$1(subRankListProvider);
            this.label = n9;
            object = object.a(subRankListProvider$registerCourse$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}


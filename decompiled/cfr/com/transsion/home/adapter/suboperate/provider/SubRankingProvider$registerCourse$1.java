/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.CourseManager;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1$1;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubRankingProvider$registerCourse$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubRankingProvider this$0;

    SubRankingProvider$registerCourse$1(SubRankingProvider subRankingProvider, Continuation continuation) {
        this.this$0 = subRankingProvider;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubRankingProvider subRankingProvider = this.this$0;
        object = new SubRankingProvider$registerCourse$1(subRankingProvider, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubRankingProvider$registerCourse$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubRankingProvider$registerCourse$1)object).invokeSuspend(object2);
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
            SubRankingProvider subRankingProvider = this.this$0;
            SubRankingProvider$registerCourse$1$1 subRankingProvider$registerCourse$1$1 = new SubRankingProvider$registerCourse$1$1(subRankingProvider);
            this.label = n9;
            object = object.a(subRankingProvider$registerCourse$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}


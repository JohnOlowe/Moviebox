/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.edcation.CourseManager;
import com.transsion.moviedetail.fragment.ForYouFragment;
import com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ForYouFragment$initData$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ForYouFragment this$0;

    ForYouFragment$initData$1$1(ForYouFragment forYouFragment, Continuation continuation) {
        this.this$0 = forYouFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ForYouFragment forYouFragment = this.this$0;
        object = new ForYouFragment$initData$1$1(forYouFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ForYouFragment$initData$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ForYouFragment$initData$1$1)object).invokeSuspend(object2);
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
            ForYouFragment forYouFragment = this.this$0;
            ForYouFragment$initData$1$1$1 forYouFragment$initData$1$1$1 = new ForYouFragment$initData$1$1$1(forYouFragment);
            this.label = n9;
            object = object.a(forYouFragment$initData$1$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}


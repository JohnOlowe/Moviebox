/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.subroom.activity.SecondFloorHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SecondFloorHelper this$0;

    SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1(SecondFloorHelper secondFloorHelper, Continuation continuation) {
        this.this$0 = secondFloorHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SecondFloorHelper secondFloorHelper = this.this$0;
        object = new SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1(secondFloorHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.label = bl2;
            long l8 = 500L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        SecondFloorHelper.k(this.this$0, bl2);
        return Unit.a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.subroom.activity.SecondFloorHelper;
import com.transsion.subroom.activity.SecondFloorHelper$onAction$3$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.u0;

final class SecondFloorHelper$onAction$3
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SecondFloorHelper this$0;

    SecondFloorHelper$onAction$3(SecondFloorHelper secondFloorHelper, Continuation continuation) {
        this.this$0 = secondFloorHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SecondFloorHelper secondFloorHelper = this.this$0;
        object = new SecondFloorHelper$onAction$3(secondFloorHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SecondFloorHelper$onAction$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SecondFloorHelper$onAction$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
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
            long l8 = SecondFloorHelper.l(this.this$0);
            this.label = n9;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        SecondFloorHelper.i(this.this$0);
        object = this.this$0;
        object2 = SecondFloorHelper.p((SecondFloorHelper)object);
        SecondFloorHelper secondFloorHelper = this.this$0;
        SecondFloorHelper$onAction$3$1 secondFloorHelper$onAction$3$1 = new SecondFloorHelper$onAction$3$1(secondFloorHelper, null);
        object2 = i.d((n0)object2, null, null, secondFloorHelper$onAction$3$1, 3, null);
        SecondFloorHelper.y((SecondFloorHelper)object, (t1)object2);
        return Unit.a;
    }
}


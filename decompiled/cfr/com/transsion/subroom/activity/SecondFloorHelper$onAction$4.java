/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.view.View;
import com.transsion.subroom.activity.SecondFloorHelper;
import jg.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class SecondFloorHelper$onAction$4
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SecondFloorHelper this$0;

    SecondFloorHelper$onAction$4(SecondFloorHelper secondFloorHelper, Continuation continuation) {
        this.this$0 = secondFloorHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SecondFloorHelper secondFloorHelper = this.this$0;
        object = new SecondFloorHelper$onAction$4(secondFloorHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SecondFloorHelper$onAction$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SecondFloorHelper$onAction$4)object).invokeSuspend(object2);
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
            this.label = n9;
            long l8 = 500L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = SecondFloorHelper.q((SecondFloorHelper)this.this$0).b;
        Intrinsics.g(object, "arcCover");
        c.g((View)object);
        SecondFloorHelper.H(this.this$0, false, n9, null);
        return Unit.a;
    }
}


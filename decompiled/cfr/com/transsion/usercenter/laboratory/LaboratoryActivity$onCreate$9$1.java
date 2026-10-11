/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import com.transsion.usercenter.laboratory.LaboratoryActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LaboratoryActivity$onCreate$9$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LaboratoryActivity this$0;

    LaboratoryActivity$onCreate$9$1(LaboratoryActivity laboratoryActivity, Continuation continuation) {
        this.this$0 = laboratoryActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LaboratoryActivity laboratoryActivity = this.this$0;
        object = new LaboratoryActivity$onCreate$9$1(laboratoryActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LaboratoryActivity$onCreate$9$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LaboratoryActivity$onCreate$9$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            this.label = n9;
            object = ((LaboratoryActivity)object).P0((Context)object, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


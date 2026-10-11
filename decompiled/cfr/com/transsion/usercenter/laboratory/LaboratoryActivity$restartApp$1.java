/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import com.transsion.usercenter.laboratory.LaboratoryActivity;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class LaboratoryActivity$restartApp$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LaboratoryActivity this$0;

    LaboratoryActivity$restartApp$1(LaboratoryActivity laboratoryActivity, Continuation continuation) {
        this.this$0 = laboratoryActivity;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.P0(null, this);
    }
}


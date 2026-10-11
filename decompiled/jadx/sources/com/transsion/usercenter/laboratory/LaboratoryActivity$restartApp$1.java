package com.transsion.usercenter.laboratory;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.usercenter.laboratory.LaboratoryActivity", f = "LaboratoryActivity.kt", l = {113}, m = "restartApp")
/* compiled from: source */
final class LaboratoryActivity$restartApp$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LaboratoryActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LaboratoryActivity$restartApp$1(LaboratoryActivity laboratoryActivity, Continuation<? super LaboratoryActivity$restartApp$1> continuation) {
        super(continuation);
        this.this$0 = laboratoryActivity;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.P0((Context) null, this);
    }
}

/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import com.transsion.edcation.history.EducationHistoryFragment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class EducationHistoryFragment$fetchHistory$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EducationHistoryFragment this$0;

    EducationHistoryFragment$fetchHistory$1(EducationHistoryFragment educationHistoryFragment, Continuation continuation) {
        this.this$0 = educationHistoryFragment;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return EducationHistoryFragment.d0(this.this$0, false, this);
    }
}


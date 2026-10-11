/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import com.transsion.home.viewmodel.SubTabViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SubTabViewModel$getSubOperation$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubTabViewModel this$0;

    SubTabViewModel$getSubOperation$1(SubTabViewModel subTabViewModel, Continuation continuation) {
        this.this$0 = subTabViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return SubTabViewModel.f(this.this$0, 0, null, this);
    }
}


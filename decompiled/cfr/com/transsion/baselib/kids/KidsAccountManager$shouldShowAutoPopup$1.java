/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import com.transsion.baselib.kids.KidsAccountManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class KidsAccountManager$shouldShowAutoPopup$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KidsAccountManager this$0;

    KidsAccountManager$shouldShowAutoPopup$1(KidsAccountManager kidsAccountManager, Continuation continuation) {
        this.this$0 = kidsAccountManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.o(this);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.hi;

import com.transsion.ad.hi.HiSavanaAdManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class HiSavanaAdManager$onInitSuccess$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HiSavanaAdManager this$0;

    HiSavanaAdManager$onInitSuccess$1(HiSavanaAdManager hiSavanaAdManager, Continuation continuation) {
        this.this$0 = hiSavanaAdManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return HiSavanaAdManager.d(this.this$0, this);
    }
}


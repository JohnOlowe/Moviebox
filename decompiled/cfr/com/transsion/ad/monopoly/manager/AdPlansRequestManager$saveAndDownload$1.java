/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import com.transsion.ad.monopoly.manager.AdPlansRequestManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AdPlansRequestManager$saveAndDownload$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdPlansRequestManager this$0;

    AdPlansRequestManager$saveAndDownload$1(AdPlansRequestManager adPlansRequestManager, Continuation continuation) {
        this.this$0 = adPlansRequestManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return AdPlansRequestManager.f(this.this$0, null, this);
    }
}


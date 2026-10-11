/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report.launch;

import com.transsion.baselib.report.launch.RoomInstallReferrer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class RoomInstallReferrer$waitForPsReferrerResult$1
extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RoomInstallReferrer this$0;

    RoomInstallReferrer$waitForPsReferrerResult$1(RoomInstallReferrer roomInstallReferrer, Continuation continuation) {
        this.this$0 = roomInstallReferrer;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return RoomInstallReferrer.d(this.this$0, this);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.repository;

import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class DeviceManagementRepository$getUpgradeRightsWithCache$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeviceManagementRepository this$0;

    DeviceManagementRepository$getUpgradeRightsWithCache$1(DeviceManagementRepository deviceManagementRepository, Continuation continuation) {
        this.this$0 = deviceManagementRepository;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.e(null, false, this);
    }
}


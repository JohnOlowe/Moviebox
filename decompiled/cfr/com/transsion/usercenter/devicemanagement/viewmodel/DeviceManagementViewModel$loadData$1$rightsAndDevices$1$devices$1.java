/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.viewmodel;

import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DeviceManagementViewModel$loadData$1$rightsAndDevices$1$devices$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DeviceManagementViewModel this$0;

    DeviceManagementViewModel$loadData$1$rightsAndDevices$1$devices$1(DeviceManagementViewModel deviceManagementViewModel, Continuation continuation) {
        this.this$0 = deviceManagementViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DeviceManagementViewModel deviceManagementViewModel = this.this$0;
        object = new DeviceManagementViewModel$loadData$1$rightsAndDevices$1$devices$1(deviceManagementViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DeviceManagementViewModel$loadData$1$rightsAndDevices$1$devices$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DeviceManagementViewModel$loadData$1$rightsAndDevices$1$devices$1)object).invokeSuspend(object2);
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
            object = DeviceManagementViewModel.c(this.this$0);
            this.label = n9;
            object = ((DeviceManagementRepository)object).d(this);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


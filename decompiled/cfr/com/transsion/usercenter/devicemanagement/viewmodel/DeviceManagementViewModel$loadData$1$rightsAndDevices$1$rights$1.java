/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.viewmodel;

import com.transsion.memberapi.IPremiumApi;
import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ IPremiumApi $premiumApi;
    final /* synthetic */ UserInfo $userInfo;
    int label;
    final /* synthetic */ DeviceManagementViewModel this$0;

    DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1(DeviceManagementViewModel deviceManagementViewModel, UserInfo userInfo, IPremiumApi iPremiumApi, Continuation continuation) {
        this.this$0 = deviceManagementViewModel;
        this.$userInfo = userInfo;
        this.$premiumApi = iPremiumApi;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DeviceManagementViewModel deviceManagementViewModel = this.this$0;
        UserInfo userInfo = this.$userInfo;
        IPremiumApi iPremiumApi = this.$premiumApi;
        object = new DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1(deviceManagementViewModel, userInfo, iPremiumApi, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        Object object2 = IntrinsicsKt.f();
        boolean bl2 = this.label;
        boolean bl3 = true;
        if (bl2) {
            if (bl2 == bl3) {
                ResultKt.b(object);
                return object;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = DeviceManagementViewModel.c(this.this$0);
        Object object3 = this.$userInfo;
        if (object3 != null) {
            object3 = ((UserInfo)object3).getUserId();
        } else {
            boolean bl4 = false;
            object3 = null;
        }
        IPremiumApi iPremiumApi = this.$premiumApi;
        boolean bl5 = false;
        if (iPremiumApi != null && (bl = iPremiumApi.u()) == bl3) {
            bl5 = bl3;
        }
        this.label = bl3;
        if ((object = ((DeviceManagementRepository)object).e((String)object3, bl5, this)) != object2) return object;
        return object2;
    }
}


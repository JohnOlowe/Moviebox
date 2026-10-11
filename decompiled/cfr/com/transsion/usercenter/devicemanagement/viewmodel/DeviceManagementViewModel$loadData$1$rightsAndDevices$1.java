/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.viewmodel;

import com.transsion.memberapi.IPremiumApi;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1$rightsAndDevices$1$devices$1;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;

final class DeviceManagementViewModel$loadData$1$rightsAndDevices$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ IPremiumApi $premiumApi;
    final /* synthetic */ UserInfo $userInfo;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceManagementViewModel this$0;

    DeviceManagementViewModel$loadData$1$rightsAndDevices$1(DeviceManagementViewModel deviceManagementViewModel, UserInfo userInfo, IPremiumApi iPremiumApi, Continuation continuation) {
        this.this$0 = deviceManagementViewModel;
        this.$userInfo = userInfo;
        this.$premiumApi = iPremiumApi;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DeviceManagementViewModel deviceManagementViewModel = this.this$0;
        UserInfo userInfo = this.$userInfo;
        IPremiumApi iPremiumApi = this.$premiumApi;
        DeviceManagementViewModel$loadData$1$rightsAndDevices$1 deviceManagementViewModel$loadData$1$rightsAndDevices$1 = new DeviceManagementViewModel$loadData$1$rightsAndDevices$1(deviceManagementViewModel, userInfo, iPremiumApi, continuation);
        deviceManagementViewModel$loadData$1$rightsAndDevices$1.L$0 = object;
        return deviceManagementViewModel$loadData$1$rightsAndDevices$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DeviceManagementViewModel$loadData$1$rightsAndDevices$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DeviceManagementViewModel$loadData$1$rightsAndDevices$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        block5: {
            Object object3;
            int n8;
            block6: {
                int n9;
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            object2 = this.L$0;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object3 = (r0)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object3 = this.this$0;
                Object object4 = this.$userInfo;
                IPremiumApi iPremiumApi = this.$premiumApi;
                SuspendLambda suspendLambda = new DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1((DeviceManagementViewModel)object3, (UserInfo)object4, iPremiumApi, null);
                int n11 = 3;
                iPremiumApi = null;
                object4 = object;
                object3 = i.b((n0)object, null, null, suspendLambda, n11, null);
                object4 = this.this$0;
                suspendLambda = new DeviceManagementViewModel$loadData$1$rightsAndDevices$1$devices$1((DeviceManagementViewModel)object4, null);
                object4 = object;
                this.L$0 = object = i.b((n0)object, null, null, suspendLambda, n11, null);
                this.label = n9;
                object3 = object3.i(this);
                if (object3 == object2) {
                    return object2;
                }
                Object object5 = object3;
                object3 = object;
                object = object5;
            }
            this.L$0 = object;
            this.label = n8;
            object3 = object3.i(this);
            if (object3 == object2) {
                return object2;
            }
            object2 = object;
            object = object3;
        }
        return TuplesKt.a(object2, object);
    }
}


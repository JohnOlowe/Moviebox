package com.transsion.usercenter.devicemanagement.viewmodel;

import com.transsion.memberapi.IPremiumApi;
import com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto;
import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/transsion/usercenter/devicemanagement/model/UpgradeRightsDto;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/transsion/usercenter/devicemanagement/model/UpgradeRightsDto;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1", f = "DeviceManagementViewModel.kt", l = {65}, m = "invokeSuspend")
/* compiled from: source */
final class DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1 extends SuspendLambda implements Function2<n0, Continuation<? super UpgradeRightsDto>, Object> {
    final /* synthetic */ IPremiumApi $premiumApi;
    final /* synthetic */ UserInfo $userInfo;
    int label;
    final /* synthetic */ DeviceManagementViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1(DeviceManagementViewModel deviceManagementViewModel, UserInfo userInfo, IPremiumApi iPremiumApi, Continuation<? super DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1> continuation) {
        super(2, continuation);
        this.this$0 = deviceManagementViewModel;
        this.$userInfo = userInfo;
        this.$premiumApi = iPremiumApi;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1(this.this$0, this.$userInfo, this.$premiumApi, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            DeviceManagementRepository c11 = this.this$0.f68819a;
            UserInfo userInfo = this.$userInfo;
            if (userInfo != null) {
                str = userInfo.getUserId();
            } else {
                str = null;
            }
            IPremiumApi iPremiumApi = this.$premiumApi;
            boolean z10 = false;
            if (iPremiumApi != null && iPremiumApi.u()) {
                z10 = true;
            }
            this.label = 1;
            obj = c11.e(str, z10, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(n0 n0Var, Continuation<? super UpgradeRightsDto> continuation) {
        return ((DeviceManagementViewModel$loadData$1$rightsAndDevices$1$rights$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

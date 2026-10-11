/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.viewmodel;

import androidx.lifecycle.b0;
import com.therouter.TheRouter;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.devicemanagement.model.LinkedDeviceDto;
import com.transsion.usercenter.devicemanagement.model.UpgradeRightDto;
import com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1$rightsAndDevices$1;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import jw.b;
import jw.c$a;
import jw.c$b;
import jw.c$c;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;

final class DeviceManagementViewModel$loadData$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceManagementViewModel this$0;

    DeviceManagementViewModel$loadData$1(DeviceManagementViewModel deviceManagementViewModel, Continuation continuation) {
        this.this$0 = deviceManagementViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DeviceManagementViewModel deviceManagementViewModel = this.this$0;
        object = new DeviceManagementViewModel$loadData$1(deviceManagementViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DeviceManagementViewModel$loadData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DeviceManagementViewModel$loadData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object objectArray) {
        boolean bl;
        Iterator iterator;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        ArrayList<Object> arrayList;
        int n8;
        boolean bl2;
        ArrayList<ArrayList<Object>> arrayList2;
        Object object6;
        DeviceManagementViewModel$loadData$1 deviceManagementViewModel$loadData$1;
        block23: {
            boolean bl3;
            block22: {
                deviceManagementViewModel$loadData$1 = this;
                object6 = IntrinsicsKt.f();
                boolean bl4 = this.label;
                arrayList2 = null;
                bl2 = true;
                n8 = 0;
                arrayList = null;
                if (bl4) {
                    if (bl4 != bl2) {
                        object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object6;
                    }
                    object6 = (UserInfo)this.L$1;
                    object5 = (IPremiumApi)this.L$0;
                    ResultKt.b(objectArray);
                    object4 = objectArray;
                } else {
                    ResultKt.b(objectArray);
                    object5 = DeviceManagementViewModel.d(this.this$0);
                    object3 = c$b.a;
                    ((b0)object5).q(object3);
                    object3 = new Object[]{};
                    object5 = (ILoginApi)TheRouter.d(ILoginApi.class, (Object[])object3);
                    object4 = new Object[]{};
                    object3 = (IPremiumApi)TheRouter.d(IPremiumApi.class, (Object[])object4);
                    if (object5 != null) {
                        object5 = object5.i();
                    } else {
                        boolean bl5 = false;
                        object5 = null;
                    }
                    object2 = deviceManagementViewModel$loadData$1.this$0;
                    object4 = new DeviceManagementViewModel$loadData$1$rightsAndDevices$1((DeviceManagementViewModel)object2, (UserInfo)object5, (IPremiumApi)object3, null);
                    deviceManagementViewModel$loadData$1.L$0 = object3;
                    deviceManagementViewModel$loadData$1.L$1 = object5;
                    deviceManagementViewModel$loadData$1.label = bl2;
                    object4 = o0.e((Function2)object4, deviceManagementViewModel$loadData$1);
                    if (object4 == object6) {
                        return object6;
                    }
                    object6 = object5;
                    object5 = object3;
                }
                object4 = (Pair)object4;
                object3 = (UpgradeRightsDto)((Pair)object4).getFirst();
                if (object3 == null) {
                    object6 = DeviceManagementViewModel.d(deviceManagementViewModel$loadData$1.this$0);
                    object5 = c$a.a;
                    ((b0)object6).q(object5);
                    return Unit.a;
                }
                object2 = DeviceManagementViewModel.d(deviceManagementViewModel$loadData$1.this$0);
                if (object6 == null || (object = ((UserInfo)object6).getNickname()) == null) break block22;
                bl3 = StringsKt.q0((CharSequence)object);
                if (bl3) {
                    object = null;
                }
                if (object != null) break block23;
            }
            if (object6 == null || (object = ((UserInfo)object6).getUsername()) == null || (bl3 = StringsKt.q0((CharSequence)object))) {
                object = null;
            }
            if (object == null) {
                if (object6 == null || (object = ((UserInfo)object6).getShortId()) == null || (bl3 = StringsKt.q0((CharSequence)object))) {
                    object = null;
                }
                if (object == null) {
                    object = "";
                }
            }
        }
        String string2 = object;
        if (object6 != null) {
            object6 = ((UserInfo)object6).getAvatar();
            iterator = object6;
        } else {
            iterator = null;
        }
        object6 = deviceManagementViewModel$loadData$1.this$0;
        if (object5 != null && (object = object5.b()) != null && (object = ((MemberDetail)object).getMemberInfo()) != null) {
            arrayList = ((MemberInfo)object).getExpiryDate();
        }
        String string3 = DeviceManagementViewModel.b((DeviceManagementViewModel)object6, arrayList);
        boolean bl6 = object5 != null && (bl = object5.u()) == bl2 ? bl2 : false;
        object6 = deviceManagementViewModel$loadData$1.this$0;
        object5 = ((UpgradeRightsDto)object3).getBasicLinkedDevice();
        int n9 = DeviceManagementViewModel.e((DeviceManagementViewModel)object6, (Integer)object5);
        object6 = deviceManagementViewModel$loadData$1.this$0;
        object5 = ((UpgradeRightsDto)object3).getProLinkedDevice();
        int n10 = DeviceManagementViewModel.e((DeviceManagementViewModel)object6, (Integer)object5);
        object6 = ((UpgradeRightsDto)object3).getRights();
        if (object6 == null) {
            object6 = CollectionsKt.l();
        }
        object6 = (Iterable)object6;
        object5 = deviceManagementViewModel$loadData$1.this$0;
        int n11 = 10;
        n8 = CollectionsKt.v((Iterable)object6, n11);
        arrayList2 = new ArrayList<ArrayList<Object>>(n8);
        object6 = object6.iterator();
        while ((n8 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
            arrayList = (UpgradeRightDto)object6.next();
            arrayList = DeviceManagementViewModel.g((DeviceManagementViewModel)object5, (UpgradeRightDto)((Object)arrayList));
            arrayList2.add(arrayList);
        }
        String string4 = ((UpgradeRightsDto)object3).getDescription();
        object6 = (Iterable)((Pair)object4).getSecond();
        object5 = deviceManagementViewModel$loadData$1.this$0;
        int n12 = CollectionsKt.v((Iterable)object6, n11);
        arrayList = new ArrayList<Object>(n12);
        object6 = object6.iterator();
        while (true) {
            boolean bl7;
            if (!(bl7 = object6.hasNext())) {
                object6 = new b(string2, (String)((Object)iterator), string3, bl6, n9, n10, arrayList2, string4, arrayList);
                object5 = new c$c((b)object6);
                ((b0)object2).q(object5);
                return Unit.a;
            }
            Object object7 = (LinkedDeviceDto)object6.next();
            object7 = DeviceManagementViewModel.f((DeviceManagementViewModel)object5, (LinkedDeviceDto)object7);
            arrayList.add(object7);
        }
    }
}


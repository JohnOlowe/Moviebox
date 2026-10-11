package com.transsion.usercenter.devicemanagement.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1", f = "DeviceManagementViewModel.kt", l = {63}, m = "invokeSuspend")
/* compiled from: source */
final class DeviceManagementViewModel$loadData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceManagementViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DeviceManagementViewModel$loadData$1(DeviceManagementViewModel deviceManagementViewModel, Continuation<? super DeviceManagementViewModel$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = deviceManagementViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeviceManagementViewModel$loadData$1(this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0093, code lost:
        if (r9 != null) goto L_0x0095;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0025
            if (r2 != r4) goto L_0x001d
            java.lang.Object r1 = r0.L$1
            com.transsnet.loginapi.bean.UserInfo r1 = (com.transsnet.loginapi.bean.UserInfo) r1
            java.lang.Object r2 = r0.L$0
            com.transsion.memberapi.IPremiumApi r2 = (com.transsion.memberapi.IPremiumApi) r2
            kotlin.ResultKt.b(r21)
            r7 = r21
            goto L_0x0065
        L_0x001d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0025:
            kotlin.ResultKt.b(r21)
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r2 = r0.this$0
            androidx.lifecycle.b0 r2 = r2.f68820b
            jw.c$b r6 = jw.c.b.f74236a
            r2.q(r6)
            java.lang.Class<com.transsnet.loginapi.ILoginApi> r2 = com.transsnet.loginapi.ILoginApi.class
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.Object r2 = com.therouter.TheRouter.d(r2, r6)
            com.transsnet.loginapi.ILoginApi r2 = (com.transsnet.loginapi.ILoginApi) r2
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r6 = com.transsion.memberapi.IPremiumApi.class
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.Object r6 = com.therouter.TheRouter.d(r6, r7)
            com.transsion.memberapi.IPremiumApi r6 = (com.transsion.memberapi.IPremiumApi) r6
            if (r2 == 0) goto L_0x004e
            com.transsnet.loginapi.bean.UserInfo r2 = r2.i()
            goto L_0x004f
        L_0x004e:
            r2 = r5
        L_0x004f:
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1$rightsAndDevices$1 r7 = new com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1$rightsAndDevices$1
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r8 = r0.this$0
            r7.<init>(r8, r2, r6, r5)
            r0.L$0 = r6
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.o0.e(r7, r0)
            if (r7 != r1) goto L_0x0063
            return r1
        L_0x0063:
            r1 = r2
            r2 = r6
        L_0x0065:
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r6 = r7.getFirst()
            com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto r6 = (com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto) r6
            if (r6 != 0) goto L_0x007d
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r1 = r0.this$0
            androidx.lifecycle.b0 r1 = r1.f68820b
            jw.c$a r2 = jw.c.a.f74235a
            r1.q(r2)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x007d:
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r8 = r0.this$0
            androidx.lifecycle.b0 r8 = r8.f68820b
            if (r1 == 0) goto L_0x0097
            java.lang.String r9 = r1.getNickname()
            if (r9 == 0) goto L_0x0097
            boolean r10 = kotlin.text.StringsKt.q0(r9)
            if (r10 != 0) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r9 = r5
        L_0x0093:
            if (r9 == 0) goto L_0x0097
        L_0x0095:
            r11 = r9
            goto L_0x00be
        L_0x0097:
            if (r1 == 0) goto L_0x00a6
            java.lang.String r9 = r1.getUsername()
            if (r9 == 0) goto L_0x00a6
            boolean r10 = kotlin.text.StringsKt.q0(r9)
            if (r10 != 0) goto L_0x00a6
            goto L_0x00a7
        L_0x00a6:
            r9 = r5
        L_0x00a7:
            if (r9 != 0) goto L_0x0095
            if (r1 == 0) goto L_0x00b8
            java.lang.String r9 = r1.getShortId()
            if (r9 == 0) goto L_0x00b8
            boolean r10 = kotlin.text.StringsKt.q0(r9)
            if (r10 != 0) goto L_0x00b8
            goto L_0x00b9
        L_0x00b8:
            r9 = r5
        L_0x00b9:
            if (r9 != 0) goto L_0x0095
            java.lang.String r9 = ""
            goto L_0x0095
        L_0x00be:
            if (r1 == 0) goto L_0x00c6
            java.lang.String r1 = r1.getAvatar()
            r12 = r1
            goto L_0x00c7
        L_0x00c6:
            r12 = r5
        L_0x00c7:
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r1 = r0.this$0
            if (r2 == 0) goto L_0x00db
            com.transsion.memberapi.MemberDetail r9 = r2.b()
            if (r9 == 0) goto L_0x00db
            com.transsion.memberapi.MemberInfo r9 = r9.getMemberInfo()
            if (r9 == 0) goto L_0x00db
            java.lang.String r5 = r9.getExpiryDate()
        L_0x00db:
            java.lang.String r13 = r1.i(r5)
            if (r2 == 0) goto L_0x00e9
            boolean r1 = r2.u()
            if (r1 != r4) goto L_0x00e9
            r14 = r4
            goto L_0x00ea
        L_0x00e9:
            r14 = r3
        L_0x00ea:
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r1 = r0.this$0
            java.lang.Integer r2 = r6.getBasicLinkedDevice()
            int r15 = r1.m(r2)
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r1 = r0.this$0
            java.lang.Integer r2 = r6.getProLinkedDevice()
            int r16 = r1.m(r2)
            java.util.List r1 = r6.getRights()
            if (r1 != 0) goto L_0x0108
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
        L_0x0108:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r2 = r0.this$0
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r5 = kotlin.collections.CollectionsKt.v(r1, r4)
            r3.<init>(r5)
            java.util.Iterator r1 = r1.iterator()
        L_0x011b:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x012f
            java.lang.Object r5 = r1.next()
            com.transsion.usercenter.devicemanagement.model.UpgradeRightDto r5 = (com.transsion.usercenter.devicemanagement.model.UpgradeRightDto) r5
            jw.e r5 = r2.o(r5)
            r3.add(r5)
            goto L_0x011b
        L_0x012f:
            java.lang.String r18 = r6.getDescription()
            java.lang.Object r1 = r7.getSecond()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel r2 = r0.this$0
            java.util.ArrayList r5 = new java.util.ArrayList
            int r4 = kotlin.collections.CollectionsKt.v(r1, r4)
            r5.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L_0x0148:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x015c
            java.lang.Object r4 = r1.next()
            com.transsion.usercenter.devicemanagement.model.LinkedDeviceDto r4 = (com.transsion.usercenter.devicemanagement.model.LinkedDeviceDto) r4
            jw.d r4 = r2.n(r4)
            r5.add(r4)
            goto L_0x0148
        L_0x015c:
            jw.b r1 = new jw.b
            r10 = r1
            r17 = r3
            r19 = r5
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            jw.c$c r2 = new jw.c$c
            r2.<init>(r1)
            r8.q(r2)
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DeviceManagementViewModel$loadData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}

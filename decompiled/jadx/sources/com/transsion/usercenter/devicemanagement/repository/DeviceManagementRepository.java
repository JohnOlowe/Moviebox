package com.transsion.usercenter.devicemanagement.repository;

import android.os.Build;
import com.transsion.usercenter.devicemanagement.model.LinkedDeviceDto;
import ih.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import zg.c;

/* compiled from: source */
public final class DeviceManagementRepository {

    /* renamed from: b  reason: collision with root package name */
    private static final a f68816b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68817a = LazyKt.b(new a());

    /* compiled from: source */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final hw.a b() {
        return (hw.a) c.f2522e.a().h(hw.a.class);
    }

    private final hw.a c() {
        return (hw.a) this.f68817a.getValue();
    }

    private final List f() {
        String obj;
        String str = Build.MODEL;
        Intrinsics.g(str, "MODEL");
        String str2 = Build.BRAND;
        Intrinsics.g(str2, "BRAND");
        if (StringsKt.a0(str, str2, true)) {
            Intrinsics.g(str, "MODEL");
            obj = StringsKt.n1(str).toString();
        } else {
            obj = StringsKt.n1(str2 + " " + str).toString();
        }
        return CollectionsKt.e(new LinkedDeviceDto(obj, (Long) null, (String) null, b.f2362a.h(), 6, (DefaultConstructorMarker) null));
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006e A[Catch:{ Exception -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getLinkedDevicesOrLocal$1
            if (r0 == 0) goto L_0x0014
            r0 = r8
            com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getLinkedDevicesOrLocal$1 r0 = (com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getLinkedDevicesOrLocal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getLinkedDevicesOrLocal$1 r0 = new com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getLinkedDevicesOrLocal$1
            r0.<init>(r7, r8)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r8 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x0035
            if (r1 != r2) goto L_0x002d
            kotlin.ResultKt.b(r8)     // Catch:{ Exception -> 0x002b }
            goto L_0x0064
        L_0x002b:
            r8 = move-exception
            goto L_0x0080
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0035:
            kotlin.ResultKt.b(r8)
            nh.m r8 = nh.m.f34545a
            boolean r8 = r8.e()
            if (r8 != 0) goto L_0x0045
            java.util.List r8 = kotlin.collections.CollectionsKt.l()
            return r8
        L_0x0045:
            bh.b$a r8 = bh.b.f21719a     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "{}"
            okhttp3.RequestBody r3 = r8.a(r1)     // Catch:{ Exception -> 0x002b }
            if (r3 != 0) goto L_0x0054
            java.util.List r8 = r7.f()     // Catch:{ Exception -> 0x002b }
            return r8
        L_0x0054:
            hw.a r1 = r7.c()     // Catch:{ Exception -> 0x002b }
            r4.label = r2     // Catch:{ Exception -> 0x002b }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r8 = hw.a.C0813a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x002b }
            if (r8 != r0) goto L_0x0064
            return r0
        L_0x0064:
            com.tn.lib.net.bean.BaseDto r8 = (com.tn.lib.net.bean.BaseDto) r8     // Catch:{ Exception -> 0x002b }
            java.lang.Object r8 = r8.getData()     // Catch:{ Exception -> 0x002b }
            java.util.List r8 = (java.util.List) r8     // Catch:{ Exception -> 0x002b }
            if (r8 == 0) goto L_0x007b
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ Exception -> 0x002b }
            boolean r0 = r0.isEmpty()     // Catch:{ Exception -> 0x002b }
            if (r0 != 0) goto L_0x0078
            goto L_0x0079
        L_0x0078:
            r8 = 0
        L_0x0079:
            if (r8 != 0) goto L_0x00a3
        L_0x007b:
            java.util.List r8 = r7.f()     // Catch:{ Exception -> 0x002b }
            goto L_0x00a3
        L_0x0080:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r8 = r8.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "getLinkedDevices failed: "
            r1.append(r2)
            r1.append(r8)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "DeviceManagementRepository"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
            java.util.List r8 = r7.f()
        L_0x00a3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005f A[Catch:{ Exception -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006f A[Catch:{ Exception -> 0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(java.lang.String r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getUpgradeRightsWithCache$1
            if (r0 == 0) goto L_0x0014
            r0 = r10
            com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getUpgradeRightsWithCache$1 r0 = (com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getUpgradeRightsWithCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getUpgradeRightsWithCache$1 r0 = new com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getUpgradeRightsWithCache$1
            r0.<init>(r7, r10)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r10 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x0039
            if (r1 != r2) goto L_0x0031
            java.lang.Object r8 = r4.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r10)     // Catch:{ Exception -> 0x002f }
            goto L_0x0057
        L_0x002f:
            r9 = move-exception
            goto L_0x0082
        L_0x0031:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0039:
            kotlin.ResultKt.b(r10)
            hw.a r1 = r7.c()     // Catch:{ Exception -> 0x002f }
            if (r9 == 0) goto L_0x0046
            java.lang.String r9 = "pro"
        L_0x0044:
            r3 = r9
            goto L_0x0049
        L_0x0046:
            java.lang.String r9 = "basic"
            goto L_0x0044
        L_0x0049:
            r4.L$0 = r8     // Catch:{ Exception -> 0x002f }
            r4.label = r2     // Catch:{ Exception -> 0x002f }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r10 = hw.a.C0813a.b(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x002f }
            if (r10 != r0) goto L_0x0057
            return r0
        L_0x0057:
            com.tn.lib.net.bean.BaseDto r10 = (com.tn.lib.net.bean.BaseDto) r10     // Catch:{ Exception -> 0x002f }
            java.lang.Object r9 = r10.getData()     // Catch:{ Exception -> 0x002f }
            if (r9 == 0) goto L_0x006f
            java.lang.Object r9 = r10.getData()     // Catch:{ Exception -> 0x002f }
            com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto r9 = (com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto) r9     // Catch:{ Exception -> 0x002f }
            if (r9 == 0) goto L_0x006d
            iw.b r10 = iw.b.f74139a     // Catch:{ Exception -> 0x002f }
            r10.f(r8, r9)     // Catch:{ Exception -> 0x002f }
            goto L_0x00a7
        L_0x006d:
            r9 = 0
            goto L_0x00a7
        L_0x006f:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x002f }
            java.lang.String r1 = "DeviceManagementRepository"
            java.lang.String r2 = "getUpgradeRights business failed"
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)     // Catch:{ Exception -> 0x002f }
            iw.b r9 = iw.b.f74139a     // Catch:{ Exception -> 0x002f }
            com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto r9 = r9.c(r8)     // Catch:{ Exception -> 0x002f }
            goto L_0x00a7
        L_0x0082:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r9 = r9.getMessage()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r1 = "getUpgradeRights failed: "
            r10.append(r1)
            r10.append(r9)
            java.lang.String r2 = r10.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "DeviceManagementRepository"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
            iw.b r9 = iw.b.f74139a
            com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto r9 = r9.c(r8)
        L_0x00a7:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository.e(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.repository;

import android.os.Build;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.devicemanagement.model.LinkedDeviceDto;
import com.transsion.usercenter.devicemanagement.model.UpgradeRightsDto;
import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$a;
import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getLinkedDevicesOrLocal$1;
import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository$getUpgradeRightsWithCache$1;
import com.transsion.usercenter.devicemanagement.repository.a;
import hw.a$a;
import ih.b;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh.m;
import zg.c;

public final class DeviceManagementRepository {
    private static final DeviceManagementRepository$a b;
    private final Lazy a;

    static {
        DeviceManagementRepository$a deviceManagementRepository$a;
        b = deviceManagementRepository$a = new DeviceManagementRepository$a(null);
    }

    public DeviceManagementRepository() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ hw.a a() {
        return DeviceManagementRepository.b();
    }

    private static final hw.a b() {
        return (hw.a)c.e.a().h(hw.a.class);
    }

    private final hw.a c() {
        return (hw.a)this.a.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final List f() {
        Object object = Build.MODEL;
        Object object2 = "MODEL";
        Intrinsics.g(object, (String)object2);
        String string2 = Build.BRAND;
        String string3 = "BRAND";
        Intrinsics.g(string2, string3);
        boolean bl = StringsKt.a0((CharSequence)object, string2, true);
        if (bl) {
            Intrinsics.g(object, (String)object2);
            object = ((Object)StringsKt.n1((CharSequence)object)).toString();
        } else {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string2);
            string2 = " ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)object);
            object = ((Object)StringsKt.n1(((StringBuilder)object2).toString())).toString();
        }
        string2 = object;
        String string4 = ih.b.a.h();
        object2 = object;
        object = new LinkedDeviceDto(string2, null, null, string4, 6, null);
        return CollectionsKt.e(object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object d(Continuation var1_1) {
        block9: {
            block10: {
                var2_3 = var1_1 instanceof DeviceManagementRepository$getLinkedDevicesOrLocal$1;
                if (!var2_3) ** GOTO lbl-1000
                var3_4 = var1_1;
                var3_4 = (DeviceManagementRepository$getLinkedDevicesOrLocal$1)var1_1;
                var4_5 = var3_4.label;
                var5_6 = -1 << -1;
                var6_7 = var4_5 & var5_6;
                if (var6_7 != 0) {
                    var3_4.label = var4_5 -= var5_6;
                } else lbl-1000:
                // 2 sources

                {
                    var3_4 = new DeviceManagementRepository$getLinkedDevicesOrLocal$1(this, (Continuation)var1_1);
                }
                var7_8 = var3_4;
                var1_1 = var3_4.result;
                var3_4 = IntrinsicsKt.f();
                var4_5 = var7_8.label;
                var5_6 = 1;
                if (var4_5 == 0) break block10;
                if (var4_5 != var5_6) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
                catch (Exception var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var1_1);
            var1_1 = m.a;
            var8_13 = var1_1.e();
            if (var8_13) ** GOTO lbl-1000
            return CollectionsKt.l();
lbl-1000:
            // 1 sources

            {
                var1_1 = bh.b.a;
                var9_9 = "{}";
                var10_10 = var1_1.a(var9_9);
                if (var10_10 == null) {
                    return this.f();
                }
                var9_9 = this.c();
                var7_8.label = var5_6;
                var5_6 = 0;
                var11_11 = null;
                var12_12 = 1;
                var1_1 = a$a.a((hw.a)var9_9, null, var10_10, var7_8, var12_12, null);
                if (var1_1 != var3_4) ** GOTO lbl-1000
                return var3_4;
            }
lbl-1000:
            // 2 sources

            {
                var1_1 = (BaseDto)var1_1;
                var1_1 = var1_1.getData();
                var1_1 = (List)var1_1;
                if (var1_1 == null) return this.f();
                var3_4 = var1_1;
                var3_4 = (Collection)var1_1;
                var2_3 = var3_4.isEmpty();
                if (var2_3) {
                    var8_13 = false;
                    var1_1 = null;
                }
                if (var1_1 != null) return var1_1;
                return this.f();
            }
        }
        var3_4 = lg.a.a;
        var1_1 = var1_2.getMessage();
        var9_9 = new StringBuilder();
        var9_9.append("getLinkedDevices failed: ");
        var9_9.append((String)var1_1);
        var11_11 = var9_9.toString();
        var13_14 = 4;
        var12_12 = 0;
        var9_9 = "DeviceManagementRepository";
        var6_7 = 0;
        var10_10 = null;
        lg.a$a.l((lg.a$a)var3_4, (String)var9_9, var11_11, false, var13_14, null);
        return this.f();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object e(String var1_1, boolean var2_2, Continuation var3_3) {
        block8: {
            block9: {
                var4_4 = var3_3 instanceof DeviceManagementRepository$getUpgradeRightsWithCache$1;
                if (!var4_4) ** GOTO lbl-1000
                var5_5 = var3_3;
                var5_5 = (DeviceManagementRepository$getUpgradeRightsWithCache$1)var3_3;
                var6_6 = var5_5.label;
                var7_7 = -1 << -1;
                var8_8 = var6_6 & var7_7;
                if (var8_8 != 0) {
                    var5_5.label = var6_6 -= var7_7;
                } else lbl-1000:
                // 2 sources

                {
                    var5_5 = new DeviceManagementRepository$getUpgradeRightsWithCache$1(this, (Continuation)var3_3);
                }
                var9_9 = var5_5;
                var3_3 = var5_5.result;
                var5_5 = IntrinsicsKt.f();
                var6_6 = var9_9.label;
                var7_7 = 1;
                if (var6_6 == 0) break block9;
                if (var6_6 != var7_7) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var1_1 = (String)var9_9.L$0;
                try {
                    ResultKt.b(var3_3);
                    ** GOTO lbl-1000
                }
                catch (Exception var10_10) {
                    break block8;
                }
            }
            ResultKt.b(var3_3);
            {
                var11_12 = this.c();
                var10_11 = var2_2 != false ? "pro" : "basic";
                var9_9.L$0 = var1_1;
                var9_9.label = var7_7;
                var7_7 = 0;
                var12_13 = null;
                var13_14 = 1;
                var3_3 = a$a.b((hw.a)var11_12, null, (String)var10_11, var9_9, var13_14, null);
                if (var3_3 != var5_5) ** GOTO lbl-1000
                return var5_5;
            }
lbl-1000:
            // 2 sources

            {
                var3_3 = (BaseDto)var3_3;
                var10_11 = var3_3.getData();
                if (var10_11 == null) {
                    var5_5 = lg.a.a;
                    var11_12 = "DeviceManagementRepository";
                    var12_13 = "getUpgradeRights business failed";
                    var14_15 = 4;
                    var13_14 = 0;
                    var8_8 = 0;
                    lg.a$a.l((lg.a$a)var5_5, (String)var11_12, var12_13, false, var14_15, null);
                    var10_11 = iw.b.a;
                    return var10_11.c((String)var1_1);
                }
                var10_11 = var3_3.getData();
                if ((var10_11 = (UpgradeRightsDto)var10_11) == null) return null;
                var3_3 = iw.b.a;
                var3_3.f((String)var1_1, (UpgradeRightsDto)var10_11);
                return var10_11;
            }
        }
        var5_5 = lg.a.a;
        var10_11 = var10_10.getMessage();
        var3_3 = new StringBuilder();
        var3_3.append("getUpgradeRights failed: ");
        var3_3.append((String)var10_11);
        var12_13 = var3_3.toString();
        var14_16 = 4;
        var13_14 = 0;
        var11_12 = "DeviceManagementRepository";
        var8_8 = 0;
        lg.a$a.l((lg.a$a)var5_5, (String)var11_12, var12_13, false, var14_16, null);
        return iw.b.a.c((String)var1_1);
    }
}


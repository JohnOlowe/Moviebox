/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.baselib.locale.d$b;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.devicemanagement.model.LinkedDeviceDto;
import com.transsion.usercenter.devicemanagement.model.UpgradeRightDto;
import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$a;
import com.transsion.usercenter.devicemanagement.viewmodel.DeviceManagementViewModel$loadData$1;
import ih.b;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jw.d;
import jw.e;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class DeviceManagementViewModel
extends t0 {
    public static final DeviceManagementViewModel$a d;
    private final DeviceManagementRepository a;
    private final b0 b;
    private final LiveData c;

    static {
        DeviceManagementViewModel$a deviceManagementViewModel$a;
        d = deviceManagementViewModel$a = new DeviceManagementViewModel$a(null);
    }

    public DeviceManagementViewModel() {
        Object object = new DeviceManagementRepository();
        this.a = object;
        this.b = object = new b0();
        this.c = object;
    }

    public static final /* synthetic */ String b(DeviceManagementViewModel deviceManagementViewModel, String string2) {
        return deviceManagementViewModel.i(string2);
    }

    public static final /* synthetic */ DeviceManagementRepository c(DeviceManagementViewModel deviceManagementViewModel) {
        return deviceManagementViewModel.a;
    }

    public static final /* synthetic */ b0 d(DeviceManagementViewModel deviceManagementViewModel) {
        return deviceManagementViewModel.b;
    }

    public static final /* synthetic */ int e(DeviceManagementViewModel deviceManagementViewModel, Integer n8) {
        return deviceManagementViewModel.m(n8);
    }

    public static final /* synthetic */ d f(DeviceManagementViewModel deviceManagementViewModel, LinkedDeviceDto linkedDeviceDto) {
        return deviceManagementViewModel.n(linkedDeviceDto);
    }

    public static final /* synthetic */ e g(DeviceManagementViewModel deviceManagementViewModel, UpgradeRightDto upgradeRightDto) {
        return deviceManagementViewModel.o(upgradeRightDto);
    }

    private final String h(Long serializable) {
        if (serializable != null) {
            long l8;
            long l9 = ((Number)serializable).longValue();
            long l10 = l9 - (l8 = 0L);
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 <= 0) {
                serializable = null;
            }
            if (serializable != null) {
                long l12 = (Long)serializable;
                Locale locale = Locale.US;
                serializable = new SimpleDateFormat("dd/MM/yy", locale);
                l12 = TimeUnit.SECONDS.toMillis(l12);
                Date date = new Date(l12);
                return ((DateFormat)serializable).format(date);
            }
        }
        return null;
    }

    private final String i(String object) {
        Cloneable cloneable = null;
        if (object != null) {
            int n8 = StringsKt.q0((CharSequence)object);
            if (n8 != 0) {
                object = null;
            }
            if (object != null) {
                int n9;
                Object object2 = Locale.US;
                cloneable = new SimpleDateFormat("MM/dd/yyyy", (Locale)object2);
                n8 = 0;
                String string2 = null;
                cloneable.setLenient(false);
                object2 = new ParsePosition(0);
                cloneable = cloneable.parse((String)object, (ParsePosition)object2);
                if (cloneable != null && (n8 = ((ParsePosition)object2).getIndex()) == (n9 = ((String)object).length())) {
                    string2 = "MMM dd, yyyy";
                    object2 = this.j();
                    object = new SimpleDateFormat(string2, (Locale)object2);
                    object = ((DateFormat)object).format((Date)cloneable);
                }
                return object;
            }
        }
        return null;
    }

    private final Locale j() {
        boolean bl;
        String string2;
        Locale locale;
        block8: {
            Object object;
            boolean bl2;
            Iterator iterator;
            block7: {
                iterator = com.transsion.baselib.locale.d.f;
                locale = ((d$b)((Object)iterator)).e().j();
                string2 = "ENGLISH";
                if (locale == null) {
                    iterator = Locale.ENGLISH;
                    Intrinsics.g(iterator, string2);
                    return iterator;
                }
                iterator = ArraysKt.S(((d$b)((Object)iterator)).f());
                bl2 = iterator instanceof Collection;
                bl = false;
                if (!bl2) break block7;
                object = iterator;
                object = (Collection)((Object)iterator);
                bl2 = object.isEmpty();
                if (bl2) break block8;
            }
            iterator = iterator.iterator();
            while (bl2 = iterator.hasNext()) {
                object = (String)iterator.next();
                Object object2 = new Locale((String)object);
                object = ((Locale)object2).getLanguage();
                bl2 = Intrinsics.c(object, object2 = locale.getLanguage());
                if (!bl2) continue;
                bl = true;
                break;
            }
        }
        if (!bl) {
            locale = null;
        }
        if (locale == null) {
            locale = Locale.ENGLISH;
            Intrinsics.g(locale, string2);
        }
        return locale;
    }

    private final int m(Integer n8) {
        int n9;
        if (n8 != null) {
            n9 = n8;
        } else {
            n9 = 0;
            n8 = null;
        }
        return RangesKt.f(n9, 0);
    }

    /*
     * Unable to fully structure code
     */
    private final d n(LinkedDeviceDto var1_1) {
        block9: {
            block8: {
                var2_2 = ih.b.a.h();
                var3_3 = var1_1.getDeviceId();
                var4_4 = true;
                if (var3_3 != null && (var5_5 = StringsKt.q0((CharSequence)var3_3) ^ var4_4) == var4_4 && (var6_6 = Intrinsics.c(var3_3 = var1_1.getDeviceId(), var2_2))) {
                    var7_7 = var4_4;
                } else {
                    var6_6 = false;
                    var2_2 = null;
                    var7_7 = false;
                }
                var3_3 = var1_1.getDeviceName();
                var8_8 = "";
                var9_9 = var3_3 == null ? var8_8 : var3_3;
                var3_3 = var1_1.getLoginTimestamp();
                var10_10 = this.h((Long)var3_3);
                var11_11 = var1_1.getIcon();
                var3_3 = var1_1.getDeviceName();
                if (var3_3 == null) {
                    var3_3 = var8_8;
                }
                if (var5_5 = StringsKt.a0((CharSequence)var3_3, var12_12 = "tv", var4_4)) break block8;
                var3_3 = var1_1.getDeviceName();
                if (var3_3 == null) {
                    var3_3 = var8_8;
                }
                if (var5_5 = StringsKt.a0((CharSequence)var3_3, var12_12 = "television", var4_4)) break block8;
                var3_3 = var1_1.getDeviceName();
                if (var3_3 == null) {
                    var3_3 = var8_8;
                }
                if (var5_5 = StringsKt.a0((CharSequence)var3_3, var12_12 = "web", var4_4)) ** GOTO lbl-1000
                if ((var1_1 = var1_1.getDeviceName()) != null) {
                    var8_8 = var1_1;
                }
                var1_1 = "browser";
                var13_13 = (int)StringsKt.a0((CharSequence)var8_8, (CharSequence)var1_1, var4_4);
                if (var13_13 == 0) {
                    var13_13 = R$drawable.ic_device_linked_phone;
                } else lbl-1000:
                // 2 sources

                {
                    var13_13 = R$drawable.ic_device_linked_phone;
                }
                break block9;
            }
            var13_13 = R$drawable.ic_device_linked_tv;
        }
        var8_8 = var2_2;
        var2_2 = new d((String)var9_9, var10_10, var7_7, var11_11, var13_13);
        return var2_2;
    }

    private final e o(UpgradeRightDto object) {
        e e9;
        String string2 = ((UpgradeRightDto)object).getFeatureIcon();
        Object object2 = ((UpgradeRightDto)object).getFeatureName();
        if (object2 == null) {
            object2 = "";
        }
        String string3 = object2;
        String string4 = ((UpgradeRightDto)object).getFeatureLink();
        object2 = ((UpgradeRightDto)object).getBasicCount();
        int n8 = this.m((Integer)object2);
        object = ((UpgradeRightDto)object).getProCount();
        int n9 = this.m((Integer)object);
        object2 = e9;
        e9 = new e(string2, string3, string4, n8, n9);
        return e9;
    }

    public final LiveData k() {
        return this.c;
    }

    public final void l() {
        n0 n02 = u0.a(this);
        DeviceManagementViewModel$loadData$1 deviceManagementViewModel$loadData$1 = new DeviceManagementViewModel$loadData$1(this, null);
        i.d(n02, null, null, deviceManagementViewModel$loadData$1, 3, null);
    }
}


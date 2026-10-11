/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.bean;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.s;
import bw.g;
import bw.h;
import bw.i;
import bw.n;
import com.google.gson.JsonObject;
import com.tencent.mmkv.MMKV;
import com.transsion.upgradesdk.R$string;
import com.transsion.upgradesdk.bean.OldPkgVersion;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import vv.a;
import vv.d;
import yv.f;

public final class UpgradeData
implements Serializable {
    private final List androidVerList;
    private final List brandList;
    private int cdnRequestIntervalHours;
    private final List countryCodeList;
    private final int directDwl;
    private final int hoverBtn;
    private final List modelList;
    private final List oldPkgVersion;
    private final String pkg;
    private final long pkgSize;
    private final long pkgVersion;
    private final String pkgVersionName;
    private final int popUpCnt;
    private final int popUpInterval;
    private int reqInterval;
    private final int sdkRefreshTime;
    private final String taskStatus;
    private String updateTime;
    private final JsonObject upgradeContent;
    private final String upgradeType;
    private final long validEndDate;
    private final long validStartDate;

    public UpgradeData(List list2, List list3, List list4, int n8, int n9, List list5, List list6, String string2, String string3, long l8, long l9, int n10, int n11, int n12, String string4, JsonObject jsonObject, String string5, long l10, long l11, int n13, int n14, String string6) {
        Intrinsics.h(list2, "androidVerList");
        Intrinsics.h(list3, "brandList");
        Intrinsics.h(list4, "countryCodeList");
        Intrinsics.h(list5, "modelList");
        Intrinsics.h(string2, "pkg");
        Intrinsics.h(string3, "pkgVersionName");
        Intrinsics.h(string4, "taskStatus");
        Intrinsics.h(string5, "upgradeType");
        this.androidVerList = list2;
        this.brandList = list3;
        this.countryCodeList = list4;
        this.directDwl = n8;
        this.hoverBtn = n9;
        this.modelList = list5;
        this.oldPkgVersion = list6;
        this.pkg = string2;
        this.pkgVersionName = string3;
        this.pkgVersion = l8;
        this.pkgSize = l9;
        this.popUpCnt = n10;
        this.popUpInterval = n11;
        this.sdkRefreshTime = n12;
        this.taskStatus = string4;
        this.upgradeContent = jsonObject;
        this.upgradeType = string5;
        this.validEndDate = l10;
        this.validStartDate = l11;
        this.reqInterval = n13;
        this.cdnRequestIntervalHours = n14;
        this.updateTime = string6;
    }

    public /* synthetic */ UpgradeData(List list2, List list3, List list4, int n8, int n9, List list5, List list6, String string2, String string3, long l8, long l9, int n10, int n11, int n12, String string4, JsonObject jsonObject, String string5, long l10, long l11, int n13, int n14, String string6, int n15, DefaultConstructorMarker defaultConstructorMarker) {
        int n16 = n15;
        int n17 = n15 & 8;
        int n18 = n17 != 0 ? (n17 = 1) : n8;
        n17 = n16 & 0x10;
        int n19 = n17 != 0 ? 0 : n9;
        n17 = n16 & 0x40;
        List list7 = n17 != 0 ? null : list6;
        n17 = n16 & 0x2000;
        int n20 = n17 != 0 ? (n17 = 3) : n12;
        n17 = 0x8000 & n16;
        JsonObject jsonObject2 = n17 != 0 ? null : jsonObject;
        n17 = 0x80000 & n16;
        int n21 = n17 != 0 ? 0 : n13;
        n17 = 0x100000 & n16;
        int n22 = n17 != 0 ? 0 : n14;
        n17 = 0x200000;
        String string7 = (n16 &= n17) != 0 ? null : string6;
        this(list2, list3, list4, n18, n19, list5, list7, string2, string3, l8, l9, n10, n11, n20, string4, jsonObject2, string5, l10, l11, n21, n22, string7);
    }

    public static /* synthetic */ UpgradeData copy$default(UpgradeData upgradeData, List list2, List list3, List list4, int n8, int n9, List list5, List list6, String string2, String string3, long l8, long l9, int n10, int n11, int n12, String string4, JsonObject object, String object2, long l10, long l11, int n13, int n14, String string5, int n15, Object object3) {
        UpgradeData upgradeData2 = upgradeData;
        int n16 = n15;
        int n17 = n15 & 1;
        List list7 = n17 != 0 ? upgradeData.androidVerList : list2;
        int n18 = n16 & 2;
        List list8 = n18 != 0 ? upgradeData2.brandList : list3;
        int n19 = n16 & 4;
        List list9 = n19 != 0 ? upgradeData2.countryCodeList : list4;
        int n20 = n16 & 8;
        n20 = n20 != 0 ? upgradeData2.directDwl : n8;
        int n21 = n16 & 0x10;
        n21 = n21 != 0 ? upgradeData2.hoverBtn : n9;
        int n22 = n16 & 0x20;
        List list10 = n22 != 0 ? upgradeData2.modelList : list5;
        int n23 = n16 & 0x40;
        List list11 = n23 != 0 ? upgradeData2.oldPkgVersion : list6;
        int n24 = n16 & 0x80;
        String string6 = n24 != 0 ? upgradeData2.pkg : string2;
        int n25 = n16 & 0x100;
        String string7 = n25 != 0 ? upgradeData2.pkgVersionName : string3;
        int n26 = n16 & 0x200;
        long l12 = n26 != 0 ? upgradeData2.pkgVersion : l8;
        int n27 = n16 & 0x400;
        long l13 = n27 != 0 ? upgradeData2.pkgSize : l9;
        int n28 = n16 & 0x800;
        n28 = n28 != 0 ? upgradeData2.popUpCnt : n10;
        n10 = n28;
        n28 = n16 & 0x1000;
        n28 = n28 != 0 ? upgradeData2.popUpInterval : n11;
        n11 = n28;
        n28 = n16 & 0x2000;
        n28 = n28 != 0 ? upgradeData2.sdkRefreshTime : n12;
        n12 = n28;
        n28 = n16 & 0x4000;
        Object object4 = n28 != 0 ? upgradeData2.taskStatus : string4;
        int n29 = n16 & 0x8000;
        string4 = object4;
        object4 = n29 != 0 ? upgradeData2.upgradeContent : object;
        n29 = n16 & 0x10000;
        object = object4;
        object4 = n29 != 0 ? upgradeData2.upgradeType : object2;
        n29 = n16 & 0x20000;
        l9 = l13;
        l13 = n29 != 0 ? upgradeData2.validEndDate : l10;
        n29 = n16 & 0x40000;
        l10 = l13;
        l13 = n29 != 0 ? upgradeData2.validStartDate : l11;
        n29 = n16 & 0x80000;
        l11 = l13;
        n27 = n29 != 0 ? upgradeData2.reqInterval : n13;
        int n30 = 0x100000 & n16;
        n30 = n30 != 0 ? upgradeData2.cdnRequestIntervalHours : n14;
        n29 = 0x200000;
        String string8 = (n16 &= n29) != 0 ? upgradeData2.updateTime : string5;
        list2 = list7;
        list3 = list8;
        list4 = list9;
        n8 = n20;
        n9 = n21;
        list5 = list10;
        list6 = list11;
        string2 = string6;
        string3 = string7;
        l8 = l12;
        object2 = object4;
        n13 = n27;
        n14 = n30;
        string5 = string8;
        return upgradeData.copy(list7, list8, list9, n20, n21, list10, list11, string6, string7, l12, l9, n10, n11, n12, string4, (JsonObject)object, (String)object4, l10, l11, n27, n30, string8);
    }

    public final boolean checkAndroidVersion() {
        boolean bl;
        Object object = this.androidVerList;
        boolean bl2 = true;
        if (object != null && !(bl = object.isEmpty())) {
            object = this.androidVerList;
            String string2 = "ALL";
            bl = object.contains(string2);
            if (bl) {
                return bl2;
            }
            object = n.h();
            return this.androidVerList.contains(object);
        }
        return bl2;
    }

    public final boolean checkBrand() {
        Object object = this.brandList;
        boolean bl = object.isEmpty();
        boolean bl2 = true;
        if (bl) {
            return bl2;
        }
        object = this.brandList;
        boolean bl3 = object instanceof Collection;
        if (!bl3 || !(bl3 = ((Collection)object).isEmpty())) {
            object = ((Iterable)object).iterator();
            while (bl3 = object.hasNext()) {
                String string2 = (String)object.next();
                String string3 = "all";
                boolean bl4 = StringsKt.H(string2, string3, bl2);
                String string4 = Build.BRAND;
                bl3 = StringsKt.H(string2, string4, bl2) | bl4;
                if (!bl3) continue;
                break;
            }
        } else {
            bl2 = false;
        }
        return bl2;
    }

    public final boolean checkCountry() {
        boolean bl;
        Object object = this.countryCodeList;
        boolean bl2 = true;
        if (object != null && !(bl = object.isEmpty())) {
            object = xv.a.a;
            if (object == null) {
                Intrinsics.z("application");
                bl = false;
                object = null;
            }
            Object object2 = "phone";
            object = ((Context)object).getSystemService((String)object2);
            object2 = "null cannot be cast to non-null type android.telephony.TelephonyManager";
            Intrinsics.f(object, (String)object2);
            object = (TelephonyManager)object;
            object = ((TelephonyManager)object).getSimCountryIso();
            object2 = "getSimCountryIso(...)";
            try {
                Intrinsics.g(object, object2);
            }
            catch (Exception exception) {
                object = "";
            }
            boolean bl3 = TextUtils.isEmpty((CharSequence)object);
            if (bl3) {
                return bl2;
            }
            object2 = this.countryCodeList;
            boolean bl4 = object2 instanceof Collection;
            if (!bl4 || !(bl4 = ((Collection)object2).isEmpty())) {
                object2 = ((Iterable)object2).iterator();
                while (bl4 = object2.hasNext()) {
                    String string2 = (String)object2.next();
                    String string3 = "all";
                    boolean bl5 = StringsKt.H(string2, string3, bl2);
                    bl4 = StringsKt.H(string2, (String)object, bl2) | bl5;
                    if (!bl4) continue;
                    break;
                }
            } else {
                bl2 = false;
            }
        }
        return bl2;
    }

    public final boolean checkDateRange(long l8, long l9) {
        int n8;
        long l10 = 0L;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        boolean bl = true;
        if (l11 == false) {
            return bl;
        }
        long l12 = Calendar.getInstance(TimeZone.getTimeZone("GMT")).getTimeInMillis();
        CharSequence charSequence = new StringBuilder("\u5f53\u524d\u7684\u65f6\u95f4\u6233\uff1a ");
        charSequence.append(l12);
        charSequence.append("    \u670d\u52a1\u7aef\uff1a start: ");
        charSequence.append(l8);
        charSequence.append("  --   end: ");
        charSequence.append(l9);
        charSequence = charSequence.toString();
        Object object = "tag";
        String string2 = "msg";
        String string3 = "UpgradeSdkManager";
        long l13 = d.a(string3, (String)object, (String)charSequence, string2);
        l11 = (long)g.a;
        if (l11 == false) {
            long l14 = g.b;
            long l15 = 5000L;
            long l16 = (l14 = l13 - l14) - l15;
            long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
            if (l17 >= 0) {
                g.b = l13;
                charSequence = "upgradeSdkLog";
                n8 = 3;
                l11 = (long)Log.isLoggable((String)charSequence, n8);
                if (l11 != false) {
                    g.a = bl;
                }
                l11 = (long)g.a;
            }
        }
        object = f.o.a();
        n8 = ((f)object).d;
        long l18 = l8 == l12 ? 0 : (l8 < l12 ? -1 : 1);
        if (l18 > 0 || (l18 = l12 == l9 ? 0 : (l12 < l9 ? -1 : 1)) > 0) {
            bl = false;
        }
        return bl;
    }

    public final boolean checkDialogPopInterval() {
        int n8 = this.isForceUpdate();
        boolean bl = true;
        if (n8 != 0) {
            return bl;
        }
        Object object = i.b;
        Object object2 = xv.a.a;
        if (object2 == null) {
            Intrinsics.z("application");
            object2 = null;
        }
        object = ((h)object).a((Context)object2);
        object2 = "key";
        String string2 = "KV_UPGRADE_POPUP_LAST_TIME";
        Intrinsics.h(string2, (String)object2);
        object = ((i)object).a;
        long l8 = 0L;
        if (object != null) {
            l8 = ((MMKV)object).h(string2, l8);
        }
        long l9 = System.currentTimeMillis() - l8;
        n8 = this.popUpInterval;
        int n9 = 86400;
        l8 = n8 * n9;
        long l10 = 1000L;
        long l11 = l9 - (l8 *= l10);
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 <= 0) {
            bl = false;
        }
        return bl;
    }

    public final boolean checkDialogPopTimes() {
        int n8 = this.isForceUpdate();
        boolean bl = true;
        if (n8 != 0) {
            return bl;
        }
        Object object = i.b;
        Application application = xv.a.a;
        if (application == null) {
            Intrinsics.z("application");
            application = null;
        }
        object = ((h)object).a(application);
        String string2 = "KV_UPGRADE_POPUP_TIMES";
        Intrinsics.h(string2, "key");
        object = ((i)object).a;
        application = null;
        if (object != null) {
            n8 = ((MMKV)object).g(string2, 0);
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = this.popUpCnt;
        if (n8 >= n9) {
            bl = false;
        }
        return bl;
    }

    public final boolean checkModel() {
        boolean bl;
        Object object = this.modelList;
        boolean bl2 = true;
        if (object != null && !(bl = object.isEmpty())) {
            object = f.o.a().e().j;
            Object object2 = this.modelList;
            boolean bl3 = object2 instanceof Collection;
            if (!bl3 || !(bl3 = ((Collection)object2).isEmpty())) {
                object2 = ((Iterable)object2).iterator();
                while (bl3 = object2.hasNext()) {
                    String string2 = (String)object2.next();
                    String string3 = "all";
                    boolean bl4 = StringsKt.H(string2, string3, bl2);
                    bl3 = StringsKt.H(string2, (String)object, bl2) | bl4;
                    if (!bl3) continue;
                    break;
                }
            } else {
                bl2 = false;
            }
        }
        return bl2;
    }

    public final boolean checkNeedUpgrade(long l8) {
        long l9 = this.pkgVersion;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        l11 = l11 < 0 ? (long)1 : (long)0;
        return (boolean)l11;
    }

    public final boolean checkVersionRange(long l8) {
        boolean bl;
        Object object = this.oldPkgVersion;
        boolean bl2 = true;
        if (object != null && !(bl = object.isEmpty())) {
            boolean bl3;
            object = this.oldPkgVersion.iterator();
            while (bl3 = object.hasNext()) {
                Long l9;
                boolean bl4;
                long l10;
                OldPkgVersion oldPkgVersion = (OldPkgVersion)object.next();
                long l11 = oldPkgVersion.getOldPkgVersionStart();
                long l12 = l8 - l11;
                long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                if (l13 < 0 || (l13 = (l10 = l8 - (l11 = oldPkgVersion.getOldPkgVersionEnd())) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) continue;
                object = oldPkgVersion.getOldPkgVersionExclude();
                if (object != null && !(bl = object.isEmpty()) && (bl4 = (object = oldPkgVersion.getOldPkgVersionExclude()).contains(l9 = Long.valueOf(l8)))) {
                    bl2 = false;
                }
                return bl2;
            }
            return false;
        }
        return bl2;
    }

    public final List component1() {
        return this.androidVerList;
    }

    public final long component10() {
        return this.pkgVersion;
    }

    public final long component11() {
        return this.pkgSize;
    }

    public final int component12() {
        return this.popUpCnt;
    }

    public final int component13() {
        return this.popUpInterval;
    }

    public final int component14() {
        return this.sdkRefreshTime;
    }

    public final String component15() {
        return this.taskStatus;
    }

    public final JsonObject component16() {
        return this.upgradeContent;
    }

    public final String component17() {
        return this.upgradeType;
    }

    public final long component18() {
        return this.validEndDate;
    }

    public final long component19() {
        return this.validStartDate;
    }

    public final List component2() {
        return this.brandList;
    }

    public final int component20() {
        return this.reqInterval;
    }

    public final int component21() {
        return this.cdnRequestIntervalHours;
    }

    public final String component22() {
        return this.updateTime;
    }

    public final List component3() {
        return this.countryCodeList;
    }

    public final int component4() {
        return this.directDwl;
    }

    public final int component5() {
        return this.hoverBtn;
    }

    public final List component6() {
        return this.modelList;
    }

    public final List component7() {
        return this.oldPkgVersion;
    }

    public final String component8() {
        return this.pkg;
    }

    public final String component9() {
        return this.pkgVersionName;
    }

    public final UpgradeData copy(List list2, List list3, List list4, int n8, int n9, List list5, List list6, String string2, String string3, long l8, long l9, int n10, int n11, int n12, String string4, JsonObject jsonObject, String string5, long l10, long l11, int n13, int n14, String string6) {
        Intrinsics.h(list2, "androidVerList");
        Intrinsics.h(list3, "brandList");
        Intrinsics.h(list4, "countryCodeList");
        Intrinsics.h(list5, "modelList");
        Intrinsics.h(string2, "pkg");
        Intrinsics.h(string3, "pkgVersionName");
        Intrinsics.h(string4, "taskStatus");
        Intrinsics.h(string5, "upgradeType");
        UpgradeData upgradeData = new UpgradeData(list2, list3, list4, n8, n9, list5, list6, string2, string3, l8, l9, n10, n11, n12, string4, jsonObject, string5, l10, l11, n13, n14, string6);
        return upgradeData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UpgradeData;
        if (n8 == 0) {
            return false;
        }
        object = (UpgradeData)object;
        Object object2 = this.androidVerList;
        Object object3 = ((UpgradeData)object).androidVerList;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.brandList;
        object3 = ((UpgradeData)object).brandList;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.countryCodeList;
        object3 = ((UpgradeData)object).countryCodeList;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.directDwl;
        int n9 = ((UpgradeData)object).directDwl;
        if (n8 != n9) {
            return false;
        }
        n8 = this.hoverBtn;
        n9 = ((UpgradeData)object).hoverBtn;
        if (n8 != n9) {
            return false;
        }
        object2 = this.modelList;
        object3 = ((UpgradeData)object).modelList;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.oldPkgVersion;
        object3 = ((UpgradeData)object).oldPkgVersion;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.pkg;
        object3 = ((UpgradeData)object).pkg;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.pkgVersionName;
        object3 = ((UpgradeData)object).pkgVersionName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        long l8 = this.pkgVersion;
        long l9 = ((UpgradeData)object).pkgVersion;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        l8 = this.pkgSize;
        l9 = ((UpgradeData)object).pkgSize;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.popUpCnt;
        n9 = ((UpgradeData)object).popUpCnt;
        if (n8 != n9) {
            return false;
        }
        n8 = this.popUpInterval;
        n9 = ((UpgradeData)object).popUpInterval;
        if (n8 != n9) {
            return false;
        }
        n8 = this.sdkRefreshTime;
        n9 = ((UpgradeData)object).sdkRefreshTime;
        if (n8 != n9) {
            return false;
        }
        object2 = this.taskStatus;
        object3 = ((UpgradeData)object).taskStatus;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.upgradeContent;
        object3 = ((UpgradeData)object).upgradeContent;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.upgradeType;
        object3 = ((UpgradeData)object).upgradeType;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.validEndDate;
        l9 = ((UpgradeData)object).validEndDate;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        l8 = this.validStartDate;
        l9 = ((UpgradeData)object).validStartDate;
        long l13 = l8 - l9;
        n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.reqInterval;
        n9 = ((UpgradeData)object).reqInterval;
        if (n8 != n9) {
            return false;
        }
        n8 = this.cdnRequestIntervalHours;
        n9 = ((UpgradeData)object).cdnRequestIntervalHours;
        if (n8 != n9) {
            return false;
        }
        object2 = this.updateTime;
        object = ((UpgradeData)object).updateTime;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final List getAndroidVerList() {
        return this.androidVerList;
    }

    public final List getBrandList() {
        return this.brandList;
    }

    public final String getCancelButtonText(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        int n8 = this.isForceUpdate();
        if (n8 != 0) {
            object = ((Context)object).getResources();
            n8 = R$string.upgrade_sdk_text_later_force;
            object = ((Resources)object).getString(n8);
            Intrinsics.e(object);
        } else {
            object = ((Context)object).getResources();
            n8 = R$string.upgrade_sdk_text_later;
            object = ((Resources)object).getString(n8);
            Intrinsics.e(object);
        }
        return object;
    }

    public final int getCdnRequestIntervalHours() {
        return this.cdnRequestIntervalHours;
    }

    public final List getCountryCodeList() {
        return this.countryCodeList;
    }

    public final int getDirectDwl() {
        return this.directDwl;
    }

    public final int getHoverBtn() {
        return this.hoverBtn;
    }

    public final List getModelList() {
        return this.modelList;
    }

    public final List getOldPkgVersion() {
        return this.oldPkgVersion;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final long getPkgSize() {
        return this.pkgSize;
    }

    public final long getPkgVersion() {
        return this.pkgVersion;
    }

    public final String getPkgVersionName() {
        return this.pkgVersionName;
    }

    public final int getPopUpCnt() {
        return this.popUpCnt;
    }

    public final int getPopUpInterval() {
        return this.popUpInterval;
    }

    public final int getReqInterval() {
        return this.reqInterval;
    }

    public final int getSdkRefreshTime() {
        return this.sdkRefreshTime;
    }

    public final String getTaskStatus() {
        return this.taskStatus;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final JsonObject getUpgradeContent() {
        return this.upgradeContent;
    }

    public final String getUpgradeMessage() {
        int n8;
        Object object = this.upgradeContent;
        String string2 = "";
        if (object != null && (n8 = ((JsonObject)object).size()) != 0) {
            object = xv.a.a;
            if (object == null) {
                Intrinsics.z("application");
                n8 = 0;
                object = null;
            }
            object = n.a((Context)object);
            Object object2 = this.upgradeContent;
            boolean bl = ((JsonObject)object2).has((String)object);
            String string3 = "getAsString(...)";
            if (bl) {
                object = this.upgradeContent.get((String)object).getAsString();
                Intrinsics.g(object, string3);
                return object;
            }
            object = this.upgradeContent;
            object2 = "EN";
            n8 = ((JsonObject)object).has((String)object2) ? 1 : 0;
            if (n8 != 0) {
                object = this.upgradeContent.get((String)object2).getAsString();
                Intrinsics.g(object, string3);
                return object;
            }
        }
        return string2;
    }

    public final String getUpgradeType() {
        return this.upgradeType;
    }

    public final long getValidEndDate() {
        return this.validEndDate;
    }

    public final long getValidStartDate() {
        return this.validStartDate;
    }

    public int hashCode() {
        int n8 = ((Object)this.androidVerList).hashCode();
        int n9 = 31;
        int n10 = (((Object)this.brandList).hashCode() + (n8 *= n9)) * n9;
        n8 = (((Object)this.countryCodeList).hashCode() + n10) * n9;
        n10 = (this.directDwl + n8) * n9;
        n8 = (this.hoverBtn + n10) * n9;
        Object object = this.modelList;
        n10 = (object.hashCode() + n8) * n9;
        Object object2 = this.oldPkgVersion;
        int n11 = 0;
        if (object2 == null) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = object2.hashCode();
        }
        n10 = (n10 + n8) * n9;
        n8 = a.a(this.pkg, n10, n9);
        n8 = a.a(this.pkgVersionName, n8, n9);
        n10 = (s.a(this.pkgVersion) + n8) * n9;
        long l8 = this.pkgSize;
        n8 = (s.a(l8) + n10) * n9;
        n10 = (this.popUpCnt + n8) * n9;
        n8 = (this.popUpInterval + n10) * n9;
        n10 = (this.sdkRefreshTime + n8) * n9;
        object2 = this.taskStatus;
        n8 = a.a((String)object2, n10, n9);
        object = this.upgradeContent;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((JsonObject)object).hashCode();
        }
        n8 = (n8 + n10) * n9;
        object = this.upgradeType;
        n8 = a.a((String)object, n8, n9);
        n10 = (s.a(this.validEndDate) + n8) * n9;
        l8 = this.validStartDate;
        n8 = (s.a(l8) + n10) * n9;
        n10 = (this.reqInterval + n8) * n9;
        n8 = (this.cdnRequestIntervalHours + n10) * n9;
        String string2 = this.updateTime;
        if (string2 != null) {
            n11 = string2.hashCode();
        }
        return n8 + n11;
    }

    public final boolean isForceUpdate() {
        return TextUtils.equals(this.upgradeType, "force");
    }

    public final void setCdnRequestIntervalHours(int n8) {
        this.cdnRequestIntervalHours = n8;
    }

    public final void setReqInterval(int n8) {
        this.reqInterval = n8;
    }

    public final void setUpdateTime(String string2) {
        this.updateTime = string2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("UpgradeData(androidVerList=");
        Object object = this.androidVerList;
        stringBuilder.append(object);
        stringBuilder.append(", brandList=");
        object = this.brandList;
        stringBuilder.append(object);
        stringBuilder.append(", countryCodeList=");
        object = this.countryCodeList;
        stringBuilder.append(object);
        stringBuilder.append(", directDwl=");
        int n8 = this.directDwl;
        stringBuilder.append(n8);
        stringBuilder.append(", hoverBtn=");
        n8 = this.hoverBtn;
        stringBuilder.append(n8);
        stringBuilder.append(", modelList=");
        object = this.modelList;
        stringBuilder.append(object);
        stringBuilder.append(", oldPkgVersion=");
        object = this.oldPkgVersion;
        stringBuilder.append(object);
        stringBuilder.append(", pkg='");
        object = this.pkg;
        stringBuilder.append((String)object);
        stringBuilder.append("', pkgVersion='");
        long l8 = this.pkgVersion;
        stringBuilder.append(l8);
        stringBuilder.append("', pkgSize=");
        l8 = this.pkgSize;
        stringBuilder.append(l8);
        stringBuilder.append(", popUpCnt=");
        n8 = this.popUpCnt;
        stringBuilder.append(n8);
        stringBuilder.append(", popUpInterval=");
        n8 = this.popUpInterval;
        stringBuilder.append(n8);
        stringBuilder.append(", sdkRefreshTime=");
        n8 = this.sdkRefreshTime;
        stringBuilder.append(n8);
        stringBuilder.append(", taskStatus='");
        object = this.taskStatus;
        stringBuilder.append((String)object);
        stringBuilder.append("', upgradeContent=");
        object = this.upgradeContent;
        stringBuilder.append(object);
        stringBuilder.append(", upgradeType='");
        object = this.upgradeType;
        stringBuilder.append((String)object);
        stringBuilder.append("', validEndDate='");
        l8 = this.validEndDate;
        stringBuilder.append(l8);
        stringBuilder.append("', validStartDate='");
        l8 = this.validStartDate;
        stringBuilder.append(l8);
        stringBuilder.append("')");
        return stringBuilder.toString();
    }
}


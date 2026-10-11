package com.transsion.upgradesdk.bean;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.s;
import androidx.core.app.NotificationCompat;
import bw.g;
import bw.h;
import bw.i;
import bw.n;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.transsion.push.PushConstants;
import com.transsion.upgradesdk.R$string;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import vv.d;
import xv.a;
import yv.f;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\b\u0018\u00002\u00020\u0001Bé\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u001eJ\u0006\u0010?\u001a\u00020@J\u0006\u0010A\u001a\u00020@J\u0006\u0010B\u001a\u00020@J\u0016\u0010C\u001a\u00020@2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010D\u001a\u00020@J\u0006\u0010E\u001a\u00020@J\u0006\u0010F\u001a\u00020@J\u000e\u0010G\u001a\u00020@2\u0006\u0010H\u001a\u00020\u0010J\u000e\u0010I\u001a\u00020@2\u0006\u0010H\u001a\u00020\u0010J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0010HÆ\u0003J\t\u0010L\u001a\u00020\u0010HÆ\u0003J\t\u0010M\u001a\u00020\bHÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\u0004HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010R\u001a\u00020\u0004HÆ\u0003J\t\u0010S\u001a\u00020\u0010HÆ\u0003J\t\u0010T\u001a\u00020\u0010HÆ\u0003J\u000f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010V\u001a\u00020\bHÆ\u0003J\t\u0010W\u001a\u00020\bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\bHÆ\u0003J\t\u0010[\u001a\u00020\bHÆ\u0003J\u000f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010]\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0004HÆ\u0003J\t\u0010_\u001a\u00020\u0004HÆ\u0003J\u0002\u0010`\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010a\u001a\u00020@2\b\u0010b\u001a\u0004\u0018\u00010cHÖ\u0003J\u000e\u0010d\u001a\u00020\u00042\u0006\u0010e\u001a\u00020fJ\u0006\u0010g\u001a\u00020\u0004J\t\u0010h\u001a\u00020\bHÖ\u0001J\u0006\u0010i\u001a\u00020@J\b\u0010j\u001a\u00020\u0004H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u001a\u0010\u001c\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010,R\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u001a\u0010\u001b\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010,\"\u0004\b8\u00109R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0018\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010,R\u0011\u0010\u0019\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b=\u0010.R\u0011\u0010\u001a\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b>\u0010.¨\u0006k"}, d2 = {"Lcom/transsion/upgradesdk/bean/UpgradeData;", "Ljava/io/Serializable;", "androidVerList", "", "", "brandList", "countryCodeList", "directDwl", "", "hoverBtn", "modelList", "oldPkgVersion", "Lcom/transsion/upgradesdk/bean/OldPkgVersion;", "pkg", "pkgVersionName", "pkgVersion", "", "pkgSize", "popUpCnt", "popUpInterval", "sdkRefreshTime", "taskStatus", "upgradeContent", "Lcom/google/gson/JsonObject;", "upgradeType", "validEndDate", "validStartDate", "reqInterval", "cdnRequestIntervalHours", "updateTime", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/String;JJIILjava/lang/String;)V", "getAndroidVerList", "()Ljava/util/List;", "getBrandList", "getCdnRequestIntervalHours", "()I", "setCdnRequestIntervalHours", "(I)V", "getCountryCodeList", "getDirectDwl", "getHoverBtn", "getModelList", "getOldPkgVersion", "getPkg", "()Ljava/lang/String;", "getPkgSize", "()J", "getPkgVersion", "getPkgVersionName", "getPopUpCnt", "getPopUpInterval", "getReqInterval", "setReqInterval", "getSdkRefreshTime", "getTaskStatus", "getUpdateTime", "setUpdateTime", "(Ljava/lang/String;)V", "getUpgradeContent", "()Lcom/google/gson/JsonObject;", "getUpgradeType", "getValidEndDate", "getValidStartDate", "checkAndroidVersion", "", "checkBrand", "checkCountry", "checkDateRange", "checkDialogPopInterval", "checkDialogPopTimes", "checkModel", "checkNeedUpgrade", "currentVersion", "checkVersionRange", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getCancelButtonText", "context", "Landroid/content/Context;", "getUpgradeMessage", "hashCode", "isForceUpdate", "toString", "upgradesdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UpgradeData implements Serializable {
    private final List<String> androidVerList;
    private final List<String> brandList;
    private int cdnRequestIntervalHours;
    private final List<String> countryCodeList;
    private final int directDwl;
    private final int hoverBtn;
    private final List<String> modelList;
    private final List<OldPkgVersion> oldPkgVersion;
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

    public UpgradeData(List<String> list, List<String> list2, List<String> list3, int i11, int i12, List<String> list4, List<OldPkgVersion> list5, String str, String str2, long j11, long j12, int i13, int i14, int i15, String str3, JsonObject jsonObject, String str4, long j13, long j14, int i16, int i17, String str5) {
        List<String> list6 = list4;
        String str6 = str;
        String str7 = str2;
        String str8 = str3;
        String str9 = str4;
        Intrinsics.h(list, "androidVerList");
        Intrinsics.h(list2, "brandList");
        Intrinsics.h(list3, "countryCodeList");
        Intrinsics.h(list6, "modelList");
        Intrinsics.h(str6, PushConstants.PROVIDER_FIELD_PKG);
        Intrinsics.h(str7, "pkgVersionName");
        Intrinsics.h(str8, "taskStatus");
        Intrinsics.h(str9, "upgradeType");
        this.androidVerList = list;
        this.brandList = list2;
        this.countryCodeList = list3;
        this.directDwl = i11;
        this.hoverBtn = i12;
        this.modelList = list6;
        this.oldPkgVersion = list5;
        this.pkg = str6;
        this.pkgVersionName = str7;
        this.pkgVersion = j11;
        this.pkgSize = j12;
        this.popUpCnt = i13;
        this.popUpInterval = i14;
        this.sdkRefreshTime = i15;
        this.taskStatus = str8;
        this.upgradeContent = jsonObject;
        this.upgradeType = str9;
        this.validEndDate = j13;
        this.validStartDate = j14;
        this.reqInterval = i16;
        this.cdnRequestIntervalHours = i17;
        this.updateTime = str5;
    }

    public static /* synthetic */ UpgradeData copy$default(UpgradeData upgradeData, List list, List list2, List list3, int i11, int i12, List list4, List list5, String str, String str2, long j11, long j12, int i13, int i14, int i15, String str3, JsonObject jsonObject, String str4, long j13, long j14, int i16, int i17, String str5, int i18, Object obj) {
        UpgradeData upgradeData2 = upgradeData;
        int i19 = i18;
        return upgradeData.copy((i19 & 1) != 0 ? upgradeData2.androidVerList : list, (i19 & 2) != 0 ? upgradeData2.brandList : list2, (i19 & 4) != 0 ? upgradeData2.countryCodeList : list3, (i19 & 8) != 0 ? upgradeData2.directDwl : i11, (i19 & 16) != 0 ? upgradeData2.hoverBtn : i12, (i19 & 32) != 0 ? upgradeData2.modelList : list4, (i19 & 64) != 0 ? upgradeData2.oldPkgVersion : list5, (i19 & 128) != 0 ? upgradeData2.pkg : str, (i19 & 256) != 0 ? upgradeData2.pkgVersionName : str2, (i19 & 512) != 0 ? upgradeData2.pkgVersion : j11, (i19 & 1024) != 0 ? upgradeData2.pkgSize : j12, (i19 & 2048) != 0 ? upgradeData2.popUpCnt : i13, (i19 & 4096) != 0 ? upgradeData2.popUpInterval : i14, (i19 & 8192) != 0 ? upgradeData2.sdkRefreshTime : i15, (i19 & 16384) != 0 ? upgradeData2.taskStatus : str3, (i19 & 32768) != 0 ? upgradeData2.upgradeContent : jsonObject, (i19 & 65536) != 0 ? upgradeData2.upgradeType : str4, (i19 & 131072) != 0 ? upgradeData2.validEndDate : j13, (i19 & 262144) != 0 ? upgradeData2.validStartDate : j14, (i19 & 524288) != 0 ? upgradeData2.reqInterval : i16, (1048576 & i19) != 0 ? upgradeData2.cdnRequestIntervalHours : i17, (i19 & 2097152) != 0 ? upgradeData2.updateTime : str5);
    }

    public final boolean checkAndroidVersion() {
        List<String> list = this.androidVerList;
        if (list == null || list.isEmpty() || this.androidVerList.contains("ALL")) {
            return true;
        }
        return this.androidVerList.contains(n.h());
    }

    public final boolean checkBrand() {
        if (this.brandList.isEmpty()) {
            return true;
        }
        List<String> list = this.brandList;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (String str : list) {
                if (StringsKt.H(str, Build.BRAND, true) || StringsKt.H(str, IntegrationConstants.NAVIGATION_BAR_ALL_ACTION, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean checkCountry() {
        String str;
        List<String> list = this.countryCodeList;
        if (list == null || list.isEmpty()) {
            return true;
        }
        Application application = a.f77521a;
        if (application == null) {
            Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        try {
            Object systemService = application.getSystemService("phone");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            str = ((TelephonyManager) systemService).getSimCountryIso();
            Intrinsics.g(str, "getSimCountryIso(...)");
        } catch (Exception unused) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        List<String> list2 = this.countryCodeList;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (String str2 : list2) {
                if (StringsKt.H(str2, str, true) || StringsKt.H(str2, IntegrationConstants.NAVIGATION_BAR_ALL_ACTION, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean checkDateRange(long j11, long j12) {
        if (j12 == 0) {
            return true;
        }
        long timeInMillis = Calendar.getInstance(TimeZone.getTimeZone("GMT")).getTimeInMillis();
        long a11 = d.a("UpgradeSdkManager", "tag", "当前的时间戳： " + timeInMillis + "    服务端： start: " + j11 + "  --   end: " + j12, NotificationCompat.CATEGORY_MESSAGE);
        if (!g.f64508a && a11 - g.f64509b >= 5000) {
            g.f64509b = a11;
            if (Log.isLoggable("upgradeSdkLog", 3)) {
                g.f64508a = true;
            }
            boolean z10 = g.f64508a;
        }
        boolean z11 = f.f77549o.a().f77554d;
        if (j11 > timeInMillis || timeInMillis > j12) {
            return false;
        }
        return true;
    }

    public final boolean checkDialogPopInterval() {
        if (isForceUpdate()) {
            return true;
        }
        h hVar = i.f64510b;
        Application application = a.f77521a;
        if (application == null) {
            Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        i a11 = hVar.a(application);
        Intrinsics.h("KV_UPGRADE_POPUP_LAST_TIME", "key");
        MMKV mmkv = a11.f64512a;
        long j11 = 0;
        if (mmkv != null) {
            j11 = mmkv.h("KV_UPGRADE_POPUP_LAST_TIME", 0);
        }
        if (System.currentTimeMillis() - j11 > ((long) (this.popUpInterval * 86400)) * 1000) {
            return true;
        }
        return false;
    }

    public final boolean checkDialogPopTimes() {
        int i11;
        if (isForceUpdate()) {
            return true;
        }
        h hVar = i.f64510b;
        Application application = a.f77521a;
        if (application == null) {
            Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
            application = null;
        }
        i a11 = hVar.a(application);
        Intrinsics.h("KV_UPGRADE_POPUP_TIMES", "key");
        MMKV mmkv = a11.f64512a;
        if (mmkv != null) {
            i11 = mmkv.g("KV_UPGRADE_POPUP_TIMES", 0);
        } else {
            i11 = 0;
        }
        if (i11 < this.popUpCnt) {
            return true;
        }
        return false;
    }

    public final boolean checkModel() {
        List<String> list = this.modelList;
        if (list == null || list.isEmpty()) {
            return true;
        }
        String str = f.f77549o.a().e().f77407j;
        List<String> list2 = this.modelList;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (String str2 : list2) {
                if (StringsKt.H(str2, str, true) || StringsKt.H(str2, IntegrationConstants.NAVIGATION_BAR_ALL_ACTION, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean checkNeedUpgrade(long j11) {
        if (j11 < this.pkgVersion) {
            return true;
        }
        return false;
    }

    public final boolean checkVersionRange(long j11) {
        List<OldPkgVersion> list = this.oldPkgVersion;
        if (list == null || list.isEmpty()) {
            return true;
        }
        for (OldPkgVersion next : this.oldPkgVersion) {
            if (j11 >= next.getOldPkgVersionStart() && j11 <= next.getOldPkgVersionEnd()) {
                List<Long> oldPkgVersionExclude = next.getOldPkgVersionExclude();
                if (oldPkgVersionExclude == null || oldPkgVersionExclude.isEmpty() || !next.getOldPkgVersionExclude().contains(Long.valueOf(j11))) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final List<String> component1() {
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

    public final List<String> component2() {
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

    public final List<String> component3() {
        return this.countryCodeList;
    }

    public final int component4() {
        return this.directDwl;
    }

    public final int component5() {
        return this.hoverBtn;
    }

    public final List<String> component6() {
        return this.modelList;
    }

    public final List<OldPkgVersion> component7() {
        return this.oldPkgVersion;
    }

    public final String component8() {
        return this.pkg;
    }

    public final String component9() {
        return this.pkgVersionName;
    }

    public final UpgradeData copy(List<String> list, List<String> list2, List<String> list3, int i11, int i12, List<String> list4, List<OldPkgVersion> list5, String str, String str2, long j11, long j12, int i13, int i14, int i15, String str3, JsonObject jsonObject, String str4, long j13, long j14, int i16, int i17, String str5) {
        List<String> list6 = list;
        Intrinsics.h(list6, "androidVerList");
        Intrinsics.h(list2, "brandList");
        Intrinsics.h(list3, "countryCodeList");
        Intrinsics.h(list4, "modelList");
        Intrinsics.h(str, PushConstants.PROVIDER_FIELD_PKG);
        Intrinsics.h(str2, "pkgVersionName");
        Intrinsics.h(str3, "taskStatus");
        Intrinsics.h(str4, "upgradeType");
        return new UpgradeData(list6, list2, list3, i11, i12, list4, list5, str, str2, j11, j12, i13, i14, i15, str3, jsonObject, str4, j13, j14, i16, i17, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpgradeData)) {
            return false;
        }
        UpgradeData upgradeData = (UpgradeData) obj;
        if (Intrinsics.c(this.androidVerList, upgradeData.androidVerList) && Intrinsics.c(this.brandList, upgradeData.brandList) && Intrinsics.c(this.countryCodeList, upgradeData.countryCodeList) && this.directDwl == upgradeData.directDwl && this.hoverBtn == upgradeData.hoverBtn && Intrinsics.c(this.modelList, upgradeData.modelList) && Intrinsics.c(this.oldPkgVersion, upgradeData.oldPkgVersion) && Intrinsics.c(this.pkg, upgradeData.pkg) && Intrinsics.c(this.pkgVersionName, upgradeData.pkgVersionName) && this.pkgVersion == upgradeData.pkgVersion && this.pkgSize == upgradeData.pkgSize && this.popUpCnt == upgradeData.popUpCnt && this.popUpInterval == upgradeData.popUpInterval && this.sdkRefreshTime == upgradeData.sdkRefreshTime && Intrinsics.c(this.taskStatus, upgradeData.taskStatus) && Intrinsics.c(this.upgradeContent, upgradeData.upgradeContent) && Intrinsics.c(this.upgradeType, upgradeData.upgradeType) && this.validEndDate == upgradeData.validEndDate && this.validStartDate == upgradeData.validStartDate && this.reqInterval == upgradeData.reqInterval && this.cdnRequestIntervalHours == upgradeData.cdnRequestIntervalHours && Intrinsics.c(this.updateTime, upgradeData.updateTime)) {
            return true;
        }
        return false;
    }

    public final List<String> getAndroidVerList() {
        return this.androidVerList;
    }

    public final List<String> getBrandList() {
        return this.brandList;
    }

    public final String getCancelButtonText(Context context) {
        Intrinsics.h(context, "context");
        if (isForceUpdate()) {
            String string = context.getResources().getString(R$string.upgrade_sdk_text_later_force);
            Intrinsics.e(string);
            return string;
        }
        String string2 = context.getResources().getString(R$string.upgrade_sdk_text_later);
        Intrinsics.e(string2);
        return string2;
    }

    public final int getCdnRequestIntervalHours() {
        return this.cdnRequestIntervalHours;
    }

    public final List<String> getCountryCodeList() {
        return this.countryCodeList;
    }

    public final int getDirectDwl() {
        return this.directDwl;
    }

    public final int getHoverBtn() {
        return this.hoverBtn;
    }

    public final List<String> getModelList() {
        return this.modelList;
    }

    public final List<OldPkgVersion> getOldPkgVersion() {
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
        JsonObject jsonObject = this.upgradeContent;
        if (!(jsonObject == null || jsonObject.size() == 0)) {
            Application application = a.f77521a;
            if (application == null) {
                Intrinsics.z(MimeTypes.BASE_TYPE_APPLICATION);
                application = null;
            }
            String a11 = n.a(application);
            if (this.upgradeContent.has(a11)) {
                String asString = this.upgradeContent.get(a11).getAsString();
                Intrinsics.g(asString, "getAsString(...)");
                return asString;
            } else if (this.upgradeContent.has("EN")) {
                String asString2 = this.upgradeContent.get("EN").getAsString();
                Intrinsics.g(asString2, "getAsString(...)");
                return asString2;
            }
        }
        return "";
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
        int i11;
        int i12;
        int hashCode = this.brandList.hashCode();
        int hashCode2 = this.countryCodeList.hashCode();
        int i13 = this.directDwl;
        int hashCode3 = (this.modelList.hashCode() + ((this.hoverBtn + ((i13 + ((hashCode2 + ((hashCode + (this.androidVerList.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        List<OldPkgVersion> list = this.oldPkgVersion;
        int i14 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int a11 = vv.a.a(this.pkgVersionName, vv.a.a(this.pkg, (hashCode3 + i11) * 31, 31), 31);
        int a12 = s.a(this.pkgSize);
        int i15 = this.popUpCnt;
        int i16 = this.popUpInterval;
        int a13 = vv.a.a(this.taskStatus, (this.sdkRefreshTime + ((i16 + ((i15 + ((a12 + ((s.a(this.pkgVersion) + a11) * 31)) * 31)) * 31)) * 31)) * 31, 31);
        JsonObject jsonObject = this.upgradeContent;
        if (jsonObject == null) {
            i12 = 0;
        } else {
            i12 = jsonObject.hashCode();
        }
        int a14 = vv.a.a(this.upgradeType, (a13 + i12) * 31, 31);
        int a15 = s.a(this.validStartDate);
        int a16 = (this.cdnRequestIntervalHours + ((this.reqInterval + ((a15 + ((s.a(this.validEndDate) + a14) * 31)) * 31)) * 31)) * 31;
        String str = this.updateTime;
        if (str != null) {
            i14 = str.hashCode();
        }
        return a16 + i14;
    }

    public final boolean isForceUpdate() {
        return TextUtils.equals(this.upgradeType, "force");
    }

    public final void setCdnRequestIntervalHours(int i11) {
        this.cdnRequestIntervalHours = i11;
    }

    public final void setReqInterval(int i11) {
        this.reqInterval = i11;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public String toString() {
        return "UpgradeData(androidVerList=" + this.androidVerList + ", brandList=" + this.brandList + ", countryCodeList=" + this.countryCodeList + ", directDwl=" + this.directDwl + ", hoverBtn=" + this.hoverBtn + ", modelList=" + this.modelList + ", oldPkgVersion=" + this.oldPkgVersion + ", pkg='" + this.pkg + "', pkgVersion='" + this.pkgVersion + "', pkgSize=" + this.pkgSize + ", popUpCnt=" + this.popUpCnt + ", popUpInterval=" + this.popUpInterval + ", sdkRefreshTime=" + this.sdkRefreshTime + ", taskStatus='" + this.taskStatus + "', upgradeContent=" + this.upgradeContent + ", upgradeType='" + this.upgradeType + "', validEndDate='" + this.validEndDate + "', validStartDate='" + this.validStartDate + "')";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UpgradeData(java.util.List r30, java.util.List r31, java.util.List r32, int r33, int r34, java.util.List r35, java.util.List r36, java.lang.String r37, java.lang.String r38, long r39, long r41, int r43, int r44, int r45, java.lang.String r46, com.google.gson.JsonObject r47, java.lang.String r48, long r49, long r51, int r53, int r54, java.lang.String r55, int r56, kotlin.jvm.internal.DefaultConstructorMarker r57) {
        /*
            r29 = this;
            r0 = r56
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0009
            r1 = 1
            r6 = r1
            goto L_0x000b
        L_0x0009:
            r6 = r33
        L_0x000b:
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L_0x0012
            r7 = r2
            goto L_0x0014
        L_0x0012:
            r7 = r34
        L_0x0014:
            r1 = r0 & 64
            r3 = 0
            if (r1 == 0) goto L_0x001b
            r9 = r3
            goto L_0x001d
        L_0x001b:
            r9 = r36
        L_0x001d:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0025
            r1 = 3
            r18 = r1
            goto L_0x0027
        L_0x0025:
            r18 = r45
        L_0x0027:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0030
            r20 = r3
            goto L_0x0032
        L_0x0030:
            r20 = r47
        L_0x0032:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x003a
            r26 = r2
            goto L_0x003c
        L_0x003a:
            r26 = r53
        L_0x003c:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0044
            r27 = r2
            goto L_0x0046
        L_0x0044:
            r27 = r54
        L_0x0046:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x004e
            r28 = r3
            goto L_0x0050
        L_0x004e:
            r28 = r55
        L_0x0050:
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r8 = r35
            r10 = r37
            r11 = r38
            r12 = r39
            r14 = r41
            r16 = r43
            r17 = r44
            r19 = r46
            r21 = r48
            r22 = r49
            r24 = r51
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r17, r18, r19, r20, r21, r22, r24, r26, r27, r28)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.upgradesdk.bean.UpgradeData.<init>(java.util.List, java.util.List, java.util.List, int, int, java.util.List, java.util.List, java.lang.String, java.lang.String, long, long, int, int, int, java.lang.String, com.google.gson.JsonObject, java.lang.String, long, long, int, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

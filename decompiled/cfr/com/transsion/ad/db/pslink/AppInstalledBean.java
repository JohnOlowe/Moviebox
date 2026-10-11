/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.db.pslink.AppInstalledBean$a;
import com.transsion.ad.db.pslink.AppInstalledBean$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AppInstalledBean
implements Parcelable {
    public static final String APP_INSTALLED_BEAN_SOURCE_EW = "EW";
    public static final String APP_INSTALLED_BEAN_SOURCE_MB = "MB";
    public static final Parcelable.Creator CREATOR;
    public static final AppInstalledBean$a Companion;
    private String appName;
    private Double eCPM;
    private String horizontalImageUrl;
    private Long installTime;
    private Long lastOpenTime;
    private String packageName;
    private String source;
    private String versionCode;
    private String versionName;

    static {
        Object object = new AppInstalledBean$a(null);
        Companion = object;
        CREATOR = object = new AppInstalledBean$b();
    }

    public AppInstalledBean(String string2, String string3, String string4, String string5, String string6, String string7, Double d9, Long l8, Long l9) {
        Intrinsics.h(string2, "packageName");
        this.packageName = string2;
        this.source = string3;
        this.appName = string4;
        this.versionName = string5;
        this.versionCode = string6;
        this.horizontalImageUrl = string7;
        this.eCPM = d9;
        this.installTime = l8;
        this.lastOpenTime = l9;
    }

    public /* synthetic */ AppInstalledBean(String string2, String object, String string3, String string4, String string5, String string6, Double object2, Long object3, Long number, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Long l8;
        Double d9;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        int n9 = n8;
        int n10 = n8 & 2;
        Long l9 = null;
        if (n10 != 0) {
            n10 = 0;
            string11 = null;
        } else {
            string11 = object;
        }
        int n11 = n9 & 4;
        if (n11 != 0) {
            n11 = 0;
            string10 = null;
        } else {
            string10 = string3;
        }
        int n12 = n9 & 8;
        if (n12 != 0) {
            n12 = 0;
            string9 = null;
        } else {
            string9 = string4;
        }
        int n13 = n9 & 0x10;
        if (n13 != 0) {
            n13 = 0;
            string8 = null;
        } else {
            string8 = string5;
        }
        int n14 = n9 & 0x20;
        if (n14 != 0) {
            n14 = 0;
            string7 = null;
        } else {
            string7 = string6;
        }
        int n15 = n9 & 0x40;
        if (n15 != 0) {
            n15 = 0;
            d9 = null;
        } else {
            d9 = object2;
        }
        int n16 = n9 & 0x80;
        if (n16 != 0) {
            n16 = 0;
            l8 = null;
        } else {
            l8 = object3;
        }
        if ((n9 &= 0x100) == 0) {
            l9 = number;
        }
        object = this;
        string3 = string2;
        string4 = string11;
        string5 = string10;
        string6 = string9;
        object2 = string8;
        object3 = string7;
        number = d9;
        this(string2, string11, string10, string9, string8, string7, d9, l8, l9);
    }

    public static /* synthetic */ AppInstalledBean copy$default(AppInstalledBean appInstalledBean, String string2, String string3, String string4, String string5, String string6, String string7, Double d9, Long l8, Long l9, int n8, Object object) {
        AppInstalledBean appInstalledBean2 = appInstalledBean;
        int n9 = n8;
        int n10 = n8 & 1;
        String string8 = n10 != 0 ? appInstalledBean.packageName : string2;
        int n11 = n9 & 2;
        String string9 = n11 != 0 ? appInstalledBean2.source : string3;
        int n12 = n9 & 4;
        String string10 = n12 != 0 ? appInstalledBean2.appName : string4;
        int n13 = n9 & 8;
        String string11 = n13 != 0 ? appInstalledBean2.versionName : string5;
        int n14 = n9 & 0x10;
        String string12 = n14 != 0 ? appInstalledBean2.versionCode : string6;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? appInstalledBean2.horizontalImageUrl : string7;
        int n16 = n9 & 0x40;
        Double d10 = n16 != 0 ? appInstalledBean2.eCPM : d9;
        int n17 = n9 & 0x80;
        Long l10 = n17 != 0 ? appInstalledBean2.installTime : l8;
        Long l11 = (n9 &= 0x100) != 0 ? appInstalledBean2.lastOpenTime : l9;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        string5 = string11;
        string6 = string12;
        string7 = string13;
        d9 = d10;
        l8 = l10;
        l9 = l11;
        return appInstalledBean.copy(string8, string9, string10, string11, string12, string13, d10, l10, l11);
    }

    public final String component1() {
        return this.packageName;
    }

    public final String component2() {
        return this.source;
    }

    public final String component3() {
        return this.appName;
    }

    public final String component4() {
        return this.versionName;
    }

    public final String component5() {
        return this.versionCode;
    }

    public final String component6() {
        return this.horizontalImageUrl;
    }

    public final Double component7() {
        return this.eCPM;
    }

    public final Long component8() {
        return this.installTime;
    }

    public final Long component9() {
        return this.lastOpenTime;
    }

    public final AppInstalledBean copy(String string2, String string3, String string4, String string5, String string6, String string7, Double d9, Long l8, Long l9) {
        Intrinsics.h(string2, "packageName");
        AppInstalledBean appInstalledBean = new AppInstalledBean(string2, string3, string4, string5, string6, string7, d9, l8, l9);
        return appInstalledBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AppInstalledBean;
        if (!bl2) {
            return false;
        }
        object = (AppInstalledBean)object;
        Object object2 = this.packageName;
        Object object3 = ((AppInstalledBean)object).packageName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.source;
        object3 = ((AppInstalledBean)object).source;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.appName;
        object3 = ((AppInstalledBean)object).appName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.versionName;
        object3 = ((AppInstalledBean)object).versionName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.versionCode;
        object3 = ((AppInstalledBean)object).versionCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.horizontalImageUrl;
        object3 = ((AppInstalledBean)object).horizontalImageUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.eCPM;
        object3 = ((AppInstalledBean)object).eCPM;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.installTime;
        object3 = ((AppInstalledBean)object).installTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lastOpenTime;
        object = ((AppInstalledBean)object).lastOpenTime;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Double getECPM() {
        return this.eCPM;
    }

    public final String getHorizontalImageUrl() {
        return this.horizontalImageUrl;
    }

    public final Long getInstallTime() {
        return this.installTime;
    }

    public final Long getLastOpenTime() {
        return this.lastOpenTime;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        int n8;
        String string2 = this.packageName;
        int n9 = string2.hashCode() * 31;
        Object object = this.source;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.appName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.versionName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.versionCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.horizontalImageUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.eCPM;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.installTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.lastOpenTime;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setAppName(String string2) {
        this.appName = string2;
    }

    public final void setECPM(Double d9) {
        this.eCPM = d9;
    }

    public final void setHorizontalImageUrl(String string2) {
        this.horizontalImageUrl = string2;
    }

    public final void setInstallTime(Long l8) {
        this.installTime = l8;
    }

    public final void setLastOpenTime(Long l8) {
        this.lastOpenTime = l8;
    }

    public final void setPackageName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.packageName = string2;
    }

    public final void setSource(String string2) {
        this.source = string2;
    }

    public final void setVersionCode(String string2) {
        this.versionCode = string2;
    }

    public final void setVersionName(String string2) {
        this.versionName = string2;
    }

    public String toString() {
        String string2 = this.packageName;
        String string3 = this.source;
        String string4 = this.appName;
        String string5 = this.versionName;
        String string6 = this.versionCode;
        String string7 = this.horizontalImageUrl;
        Double d9 = this.eCPM;
        Long l8 = this.installTime;
        Long l9 = this.lastOpenTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppInstalledBean(packageName=");
        stringBuilder.append(string2);
        stringBuilder.append(", source=");
        stringBuilder.append(string3);
        stringBuilder.append(", appName=");
        stringBuilder.append(string4);
        stringBuilder.append(", versionName=");
        stringBuilder.append(string5);
        stringBuilder.append(", versionCode=");
        stringBuilder.append(string6);
        stringBuilder.append(", horizontalImageUrl=");
        stringBuilder.append(string7);
        stringBuilder.append(", eCPM=");
        stringBuilder.append(d9);
        stringBuilder.append(", installTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", lastOpenTime=");
        stringBuilder.append(l9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.packageName;
        parcel.writeString((String)object);
        object = this.source;
        parcel.writeString((String)object);
        object = this.appName;
        parcel.writeString((String)object);
        object = this.versionName;
        parcel.writeString((String)object);
        object = this.versionCode;
        parcel.writeString((String)object);
        object = this.horizontalImageUrl;
        parcel.writeString((String)object);
        object = this.eCPM;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            double d9 = (Double)object;
            parcel.writeDouble(d9);
        }
        object = this.installTime;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.lastOpenTime;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l9 = (Long)object;
            parcel.writeLong(l9);
        }
    }
}


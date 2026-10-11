package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\b\u0018\u0000 F2\u00020\u0001:\u0001GBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010#Jz\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u001aJ\u0010\u0010(\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b(\u0010\u0018J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u00101R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010.\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u00101R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010.\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u00101R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010.\u001a\u0004\b6\u0010\u001a\"\u0004\b7\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010.\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u00101R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010.\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u00101R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010<\u001a\u0004\b=\u0010!\"\u0004\b>\u0010?R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010@\u001a\u0004\bA\u0010#\"\u0004\bB\u0010CR$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010@\u001a\u0004\bD\u0010#\"\u0004\bE\u0010C¨\u0006H"}, d2 = {"Lcom/transsion/ad/db/pslink/AppInstalledBean;", "Landroid/os/Parcelable;", "", "packageName", "source", "appName", "versionName", "versionCode", "horizontalImageUrl", "", "eCPM", "", "installTime", "lastOpenTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Double;", "component8", "()Ljava/lang/Long;", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;)Lcom/transsion/ad/db/pslink/AppInstalledBean;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPackageName", "setPackageName", "(Ljava/lang/String;)V", "getSource", "setSource", "getAppName", "setAppName", "getVersionName", "setVersionName", "getVersionCode", "setVersionCode", "getHorizontalImageUrl", "setHorizontalImageUrl", "Ljava/lang/Double;", "getECPM", "setECPM", "(Ljava/lang/Double;)V", "Ljava/lang/Long;", "getInstallTime", "setInstallTime", "(Ljava/lang/Long;)V", "getLastOpenTime", "setLastOpenTime", "Companion", "a", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class AppInstalledBean implements Parcelable {
    public static final String APP_INSTALLED_BEAN_SOURCE_EW = "EW";
    public static final String APP_INSTALLED_BEAN_SOURCE_MB = "MB";
    public static final Parcelable.Creator<AppInstalledBean> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private String appName;
    private Double eCPM;
    private String horizontalImageUrl;
    private Long installTime;
    private Long lastOpenTime;
    private String packageName;
    private String source;
    private String versionCode;
    private String versionName;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final AppInstalledBean createFromParcel(Parcel parcel) {
            Double d11;
            Long l11;
            Long l12;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() == 0) {
                d11 = null;
            } else {
                d11 = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                l12 = null;
            } else {
                l12 = Long.valueOf(parcel.readLong());
            }
            return new AppInstalledBean(readString, readString2, readString3, readString4, readString5, readString6, d11, l11, l12);
        }

        /* renamed from: b */
        public final AppInstalledBean[] newArray(int i11) {
            return new AppInstalledBean[i11];
        }
    }

    public AppInstalledBean(String str, String str2, String str3, String str4, String str5, String str6, Double d11, Long l11, Long l12) {
        Intrinsics.h(str, "packageName");
        this.packageName = str;
        this.source = str2;
        this.appName = str3;
        this.versionName = str4;
        this.versionCode = str5;
        this.horizontalImageUrl = str6;
        this.eCPM = d11;
        this.installTime = l11;
        this.lastOpenTime = l12;
    }

    public static /* synthetic */ AppInstalledBean copy$default(AppInstalledBean appInstalledBean, String str, String str2, String str3, String str4, String str5, String str6, Double d11, Long l11, Long l12, int i11, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Double d12;
        Long l13;
        Long l14;
        AppInstalledBean appInstalledBean2 = appInstalledBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str7 = appInstalledBean2.packageName;
        } else {
            str7 = str;
        }
        if ((i12 & 2) != 0) {
            str8 = appInstalledBean2.source;
        } else {
            str8 = str2;
        }
        if ((i12 & 4) != 0) {
            str9 = appInstalledBean2.appName;
        } else {
            str9 = str3;
        }
        if ((i12 & 8) != 0) {
            str10 = appInstalledBean2.versionName;
        } else {
            str10 = str4;
        }
        if ((i12 & 16) != 0) {
            str11 = appInstalledBean2.versionCode;
        } else {
            str11 = str5;
        }
        if ((i12 & 32) != 0) {
            str12 = appInstalledBean2.horizontalImageUrl;
        } else {
            str12 = str6;
        }
        if ((i12 & 64) != 0) {
            d12 = appInstalledBean2.eCPM;
        } else {
            d12 = d11;
        }
        if ((i12 & 128) != 0) {
            l13 = appInstalledBean2.installTime;
        } else {
            l13 = l11;
        }
        if ((i12 & 256) != 0) {
            l14 = appInstalledBean2.lastOpenTime;
        } else {
            l14 = l12;
        }
        return appInstalledBean.copy(str7, str8, str9, str10, str11, str12, d12, l13, l14);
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

    public final AppInstalledBean copy(String str, String str2, String str3, String str4, String str5, String str6, Double d11, Long l11, Long l12) {
        Intrinsics.h(str, "packageName");
        return new AppInstalledBean(str, str2, str3, str4, str5, str6, d11, l11, l12);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppInstalledBean)) {
            return false;
        }
        AppInstalledBean appInstalledBean = (AppInstalledBean) obj;
        if (Intrinsics.c(this.packageName, appInstalledBean.packageName) && Intrinsics.c(this.source, appInstalledBean.source) && Intrinsics.c(this.appName, appInstalledBean.appName) && Intrinsics.c(this.versionName, appInstalledBean.versionName) && Intrinsics.c(this.versionCode, appInstalledBean.versionCode) && Intrinsics.c(this.horizontalImageUrl, appInstalledBean.horizontalImageUrl) && Intrinsics.c(this.eCPM, appInstalledBean.eCPM) && Intrinsics.c(this.installTime, appInstalledBean.installTime) && Intrinsics.c(this.lastOpenTime, appInstalledBean.lastOpenTime)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int hashCode = this.packageName.hashCode() * 31;
        String str = this.source;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = (hashCode + i11) * 31;
        String str2 = this.appName;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.versionName;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.versionCode;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str5 = this.horizontalImageUrl;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        Double d11 = this.eCPM;
        if (d11 == null) {
            i16 = 0;
        } else {
            i16 = d11.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        Long l11 = this.installTime;
        if (l11 == null) {
            i17 = 0;
        } else {
            i17 = l11.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        Long l12 = this.lastOpenTime;
        if (l12 != null) {
            i18 = l12.hashCode();
        }
        return i25 + i18;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setECPM(Double d11) {
        this.eCPM = d11;
    }

    public final void setHorizontalImageUrl(String str) {
        this.horizontalImageUrl = str;
    }

    public final void setInstallTime(Long l11) {
        this.installTime = l11;
    }

    public final void setLastOpenTime(Long l11) {
        this.lastOpenTime = l11;
    }

    public final void setPackageName(String str) {
        Intrinsics.h(str, "<set-?>");
        this.packageName = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setVersionCode(String str) {
        this.versionCode = str;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.source;
        String str3 = this.appName;
        String str4 = this.versionName;
        String str5 = this.versionCode;
        String str6 = this.horizontalImageUrl;
        Double d11 = this.eCPM;
        Long l11 = this.installTime;
        Long l12 = this.lastOpenTime;
        return "AppInstalledBean(packageName=" + str + ", source=" + str2 + ", appName=" + str3 + ", versionName=" + str4 + ", versionCode=" + str5 + ", horizontalImageUrl=" + str6 + ", eCPM=" + d11 + ", installTime=" + l11 + ", lastOpenTime=" + l12 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.packageName);
        parcel.writeString(this.source);
        parcel.writeString(this.appName);
        parcel.writeString(this.versionName);
        parcel.writeString(this.versionCode);
        parcel.writeString(this.horizontalImageUrl);
        Double d11 = this.eCPM;
        if (d11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d11.doubleValue());
        }
        Long l11 = this.installTime;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Long l12 = this.lastOpenTime;
        if (l12 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeLong(l12.longValue());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AppInstalledBean(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Double r16, java.lang.Long r17, java.lang.Long r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
        /*
            r9 = this;
            r0 = r19
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r2 = r18
        L_0x003d:
            r11 = r9
            r12 = r10
            r13 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.pslink.AppInstalledBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Double, java.lang.Long, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

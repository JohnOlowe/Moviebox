package com.transsion.ad.ps.activate;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015Jb\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006/"}, d2 = {"Lcom/transsion/ad/ps/activate/PsActivateBean;", "Landroid/os/Parcelable;", "showContent", "", "appName", "simpleDescription", "buttonText", "packageName", "iconUrl", "eCPM", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getShowContent", "()Ljava/lang/String;", "getAppName", "getSimpleDescription", "getButtonText", "getPackageName", "getIconUrl", "getECPM", "()Ljava/lang/Double;", "setECPM", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/transsion/ad/ps/activate/PsActivateBean;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PsActivateBean implements Parcelable {
    public static final Parcelable.Creator<PsActivateBean> CREATOR = new a();
    private final String appName;
    private final String buttonText;
    private Double eCPM;
    private final String iconUrl;
    private final String packageName;
    private final String showContent;
    private final String simpleDescription;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PsActivateBean createFromParcel(Parcel parcel) {
            Double valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                valueOf = Double.valueOf(parcel.readDouble());
            }
            return new PsActivateBean(readString, readString2, readString3, readString4, readString5, readString6, valueOf);
        }

        /* renamed from: b */
        public final PsActivateBean[] newArray(int i11) {
            return new PsActivateBean[i11];
        }
    }

    public PsActivateBean() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Double) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PsActivateBean copy$default(PsActivateBean psActivateBean, String str, String str2, String str3, String str4, String str5, String str6, Double d11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = psActivateBean.showContent;
        }
        if ((i11 & 2) != 0) {
            str2 = psActivateBean.appName;
        }
        String str7 = str2;
        if ((i11 & 4) != 0) {
            str3 = psActivateBean.simpleDescription;
        }
        String str8 = str3;
        if ((i11 & 8) != 0) {
            str4 = psActivateBean.buttonText;
        }
        String str9 = str4;
        if ((i11 & 16) != 0) {
            str5 = psActivateBean.packageName;
        }
        String str10 = str5;
        if ((i11 & 32) != 0) {
            str6 = psActivateBean.iconUrl;
        }
        String str11 = str6;
        if ((i11 & 64) != 0) {
            d11 = psActivateBean.eCPM;
        }
        return psActivateBean.copy(str, str7, str8, str9, str10, str11, d11);
    }

    public final String component1() {
        return this.showContent;
    }

    public final String component2() {
        return this.appName;
    }

    public final String component3() {
        return this.simpleDescription;
    }

    public final String component4() {
        return this.buttonText;
    }

    public final String component5() {
        return this.packageName;
    }

    public final String component6() {
        return this.iconUrl;
    }

    public final Double component7() {
        return this.eCPM;
    }

    public final PsActivateBean copy(String str, String str2, String str3, String str4, String str5, String str6, Double d11) {
        return new PsActivateBean(str, str2, str3, str4, str5, str6, d11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PsActivateBean)) {
            return false;
        }
        PsActivateBean psActivateBean = (PsActivateBean) obj;
        if (Intrinsics.c(this.showContent, psActivateBean.showContent) && Intrinsics.c(this.appName, psActivateBean.appName) && Intrinsics.c(this.simpleDescription, psActivateBean.simpleDescription) && Intrinsics.c(this.buttonText, psActivateBean.buttonText) && Intrinsics.c(this.packageName, psActivateBean.packageName) && Intrinsics.c(this.iconUrl, psActivateBean.iconUrl) && Intrinsics.c(this.eCPM, psActivateBean.eCPM)) {
            return true;
        }
        return false;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final Double getECPM() {
        return this.eCPM;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getShowContent() {
        return this.showContent;
    }

    public final String getSimpleDescription() {
        return this.simpleDescription;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str = this.showContent;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = i11 * 31;
        String str2 = this.appName;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str3 = this.simpleDescription;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str4 = this.buttonText;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        String str5 = this.packageName;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        String str6 = this.iconUrl;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        Double d11 = this.eCPM;
        if (d11 != null) {
            i17 = d11.hashCode();
        }
        return i23 + i17;
    }

    public final void setECPM(Double d11) {
        this.eCPM = d11;
    }

    public String toString() {
        String str = this.showContent;
        String str2 = this.appName;
        String str3 = this.simpleDescription;
        String str4 = this.buttonText;
        String str5 = this.packageName;
        String str6 = this.iconUrl;
        Double d11 = this.eCPM;
        return "PsActivateBean(showContent=" + str + ", appName=" + str2 + ", simpleDescription=" + str3 + ", buttonText=" + str4 + ", packageName=" + str5 + ", iconUrl=" + str6 + ", eCPM=" + d11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.showContent);
        parcel.writeString(this.appName);
        parcel.writeString(this.simpleDescription);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.packageName);
        parcel.writeString(this.iconUrl);
        Double d11 = this.eCPM;
        if (d11 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeDouble(d11.doubleValue());
    }

    public PsActivateBean(String str, String str2, String str3, String str4, String str5, String str6, Double d11) {
        this.showContent = str;
        this.appName = str2;
        this.simpleDescription = str3;
        this.buttonText = str4;
        this.packageName = str5;
        this.iconUrl = str6;
        this.eCPM = d11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PsActivateBean(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.Double r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.activate.PsActivateBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Double, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

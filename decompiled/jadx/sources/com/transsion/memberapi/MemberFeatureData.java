package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0007J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006)"}, d2 = {"Lcom/transsion/memberapi/MemberFeatureData;", "Landroid/os/Parcelable;", "featureIcon", "", "featureName", "featureLink", "basic", "", "pro", "superscript", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getFeatureIcon", "()Ljava/lang/String;", "getFeatureName", "getFeatureLink", "getBasic", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPro", "getSuperscript", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/memberapi/MemberFeatureData;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberFeatureData implements Parcelable {
    public static final Parcelable.Creator<MemberFeatureData> CREATOR = new a();
    private final Integer basic;
    private final String featureIcon;
    private final String featureLink;
    private final String featureName;
    private final Integer pro;
    private final String superscript;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MemberFeatureData createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            return new MemberFeatureData(readString, readString2, readString3, num, num2, parcel.readString());
        }

        /* renamed from: b */
        public final MemberFeatureData[] newArray(int i11) {
            return new MemberFeatureData[i11];
        }
    }

    public MemberFeatureData() {
        this((String) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberFeatureData copy$default(MemberFeatureData memberFeatureData, String str, String str2, String str3, Integer num, Integer num2, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = memberFeatureData.featureIcon;
        }
        if ((i11 & 2) != 0) {
            str2 = memberFeatureData.featureName;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = memberFeatureData.featureLink;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            num = memberFeatureData.basic;
        }
        Integer num3 = num;
        if ((i11 & 16) != 0) {
            num2 = memberFeatureData.pro;
        }
        Integer num4 = num2;
        if ((i11 & 32) != 0) {
            str4 = memberFeatureData.superscript;
        }
        return memberFeatureData.copy(str, str5, str6, num3, num4, str4);
    }

    public final String component1() {
        return this.featureIcon;
    }

    public final String component2() {
        return this.featureName;
    }

    public final String component3() {
        return this.featureLink;
    }

    public final Integer component4() {
        return this.basic;
    }

    public final Integer component5() {
        return this.pro;
    }

    public final String component6() {
        return this.superscript;
    }

    public final MemberFeatureData copy(String str, String str2, String str3, Integer num, Integer num2, String str4) {
        return new MemberFeatureData(str, str2, str3, num, num2, str4);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberFeatureData)) {
            return false;
        }
        MemberFeatureData memberFeatureData = (MemberFeatureData) obj;
        if (Intrinsics.c(this.featureIcon, memberFeatureData.featureIcon) && Intrinsics.c(this.featureName, memberFeatureData.featureName) && Intrinsics.c(this.featureLink, memberFeatureData.featureLink) && Intrinsics.c(this.basic, memberFeatureData.basic) && Intrinsics.c(this.pro, memberFeatureData.pro) && Intrinsics.c(this.superscript, memberFeatureData.superscript)) {
            return true;
        }
        return false;
    }

    public final Integer getBasic() {
        return this.basic;
    }

    public final String getFeatureIcon() {
        return this.featureIcon;
    }

    public final String getFeatureLink() {
        return this.featureLink;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final Integer getPro() {
        return this.pro;
    }

    public final String getSuperscript() {
        return this.superscript;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str = this.featureIcon;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        String str2 = this.featureName;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        String str3 = this.featureLink;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        Integer num = this.basic;
        if (num == null) {
            i14 = 0;
        } else {
            i14 = num.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        Integer num2 = this.pro;
        if (num2 == null) {
            i15 = 0;
        } else {
            i15 = num2.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str4 = this.superscript;
        if (str4 != null) {
            i16 = str4.hashCode();
        }
        return i21 + i16;
    }

    public String toString() {
        String str = this.featureIcon;
        String str2 = this.featureName;
        String str3 = this.featureLink;
        Integer num = this.basic;
        Integer num2 = this.pro;
        String str4 = this.superscript;
        return "MemberFeatureData(featureIcon=" + str + ", featureName=" + str2 + ", featureLink=" + str3 + ", basic=" + num + ", pro=" + num2 + ", superscript=" + str4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.featureIcon);
        parcel.writeString(this.featureName);
        parcel.writeString(this.featureLink);
        Integer num = this.basic;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.pro;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.superscript);
    }

    public MemberFeatureData(String str, String str2, String str3, Integer num, Integer num2, String str4) {
        this.featureIcon = str;
        this.featureName = str2;
        this.featureLink = str3;
        this.basic = num;
        this.pro = num2;
        this.superscript = str4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MemberFeatureData(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Integer r9, java.lang.Integer r10, java.lang.String r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            java.lang.String r0 = ""
            if (r13 == 0) goto L_0x0008
            r13 = r0
            goto L_0x0009
        L_0x0008:
            r13 = r6
        L_0x0009:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000f
            r1 = r0
            goto L_0x0010
        L_0x000f:
            r1 = r7
        L_0x0010:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0016
            r2 = r0
            goto L_0x0017
        L_0x0016:
            r2 = r8
        L_0x0017:
            r6 = r12 & 8
            r7 = 0
            if (r6 == 0) goto L_0x0020
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
        L_0x0020:
            r3 = r9
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0029
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
        L_0x0029:
            r4 = r10
            r6 = r12 & 32
            if (r6 == 0) goto L_0x0030
            r12 = r0
            goto L_0x0031
        L_0x0030:
            r12 = r11
        L_0x0031:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.memberapi.MemberFeatureData.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

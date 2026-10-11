package com.transsion.usercenter.devicemanagement.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/transsion/usercenter/devicemanagement/model/UpgradeRightDto;", "", "featureIcon", "", "featureName", "featureLink", "basicCount", "", "proCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getFeatureIcon", "()Ljava/lang/String;", "getFeatureName", "getFeatureLink", "getBasicCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProCount", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/usercenter/devicemanagement/model/UpgradeRightDto;", "equals", "", "other", "hashCode", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UpgradeRightDto {
    @SerializedName("basicCount")
    private final Integer basicCount;
    @SerializedName("featureIcon")
    private final String featureIcon;
    @SerializedName("featureLink")
    private final String featureLink;
    @SerializedName("featureName")
    private final String featureName;
    @SerializedName("proCount")
    private final Integer proCount;

    public UpgradeRightDto() {
        this((String) null, (String) null, (String) null, (Integer) null, (Integer) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UpgradeRightDto copy$default(UpgradeRightDto upgradeRightDto, String str, String str2, String str3, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = upgradeRightDto.featureIcon;
        }
        if ((i11 & 2) != 0) {
            str2 = upgradeRightDto.featureName;
        }
        String str4 = str2;
        if ((i11 & 4) != 0) {
            str3 = upgradeRightDto.featureLink;
        }
        String str5 = str3;
        if ((i11 & 8) != 0) {
            num = upgradeRightDto.basicCount;
        }
        Integer num3 = num;
        if ((i11 & 16) != 0) {
            num2 = upgradeRightDto.proCount;
        }
        return upgradeRightDto.copy(str, str4, str5, num3, num2);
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
        return this.basicCount;
    }

    public final Integer component5() {
        return this.proCount;
    }

    public final UpgradeRightDto copy(String str, String str2, String str3, Integer num, Integer num2) {
        return new UpgradeRightDto(str, str2, str3, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpgradeRightDto)) {
            return false;
        }
        UpgradeRightDto upgradeRightDto = (UpgradeRightDto) obj;
        if (Intrinsics.c(this.featureIcon, upgradeRightDto.featureIcon) && Intrinsics.c(this.featureName, upgradeRightDto.featureName) && Intrinsics.c(this.featureLink, upgradeRightDto.featureLink) && Intrinsics.c(this.basicCount, upgradeRightDto.basicCount) && Intrinsics.c(this.proCount, upgradeRightDto.proCount)) {
            return true;
        }
        return false;
    }

    public final Integer getBasicCount() {
        return this.basicCount;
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

    public final Integer getProCount() {
        return this.proCount;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.featureIcon;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.featureName;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str3 = this.featureLink;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Integer num = this.basicCount;
        if (num == null) {
            i14 = 0;
        } else {
            i14 = num.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        Integer num2 = this.proCount;
        if (num2 != null) {
            i15 = num2.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        String str = this.featureIcon;
        String str2 = this.featureName;
        String str3 = this.featureLink;
        Integer num = this.basicCount;
        Integer num2 = this.proCount;
        return "UpgradeRightDto(featureIcon=" + str + ", featureName=" + str2 + ", featureLink=" + str3 + ", basicCount=" + num + ", proCount=" + num2 + ")";
    }

    public UpgradeRightDto(String str, String str2, String str3, Integer num, Integer num2) {
        this.featureIcon = str;
        this.featureName = str2;
        this.featureLink = str3;
        this.basicCount = num;
        this.proCount = num2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UpgradeRightDto(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Integer r8, java.lang.Integer r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.devicemanagement.model.UpgradeRightDto.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

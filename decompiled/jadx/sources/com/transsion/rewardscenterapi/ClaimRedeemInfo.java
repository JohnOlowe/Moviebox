package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006)"}, d2 = {"Lcom/transsion/rewardscenterapi/ClaimRedeemInfo;", "Ljava/io/Serializable;", "id", "", "activityId", "drawResultId", "receiverName", "phone", "", "Lcom/transsion/rewardscenterapi/PhoneInfo;", "email", "address", "postCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getActivityId", "getDrawResultId", "getReceiverName", "getPhone", "()Ljava/util/List;", "getEmail", "getAddress", "getPostCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ClaimRedeemInfo implements Serializable {
    private final String activityId;
    private final String address;
    private final String drawResultId;
    private final String email;

    /* renamed from: id  reason: collision with root package name */
    private final String f60191id;
    private final List<PhoneInfo> phone;
    private final String postCode;
    private final String receiverName;

    public ClaimRedeemInfo() {
        this((String) null, (String) null, (String) null, (String) null, (List) null, (String) null, (String) null, (String) null, 255, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ClaimRedeemInfo copy$default(ClaimRedeemInfo claimRedeemInfo, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, int i11, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        List list2;
        String str12;
        String str13;
        String str14;
        ClaimRedeemInfo claimRedeemInfo2 = claimRedeemInfo;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str8 = claimRedeemInfo2.f60191id;
        } else {
            str8 = str;
        }
        if ((i12 & 2) != 0) {
            str9 = claimRedeemInfo2.activityId;
        } else {
            str9 = str2;
        }
        if ((i12 & 4) != 0) {
            str10 = claimRedeemInfo2.drawResultId;
        } else {
            str10 = str3;
        }
        if ((i12 & 8) != 0) {
            str11 = claimRedeemInfo2.receiverName;
        } else {
            str11 = str4;
        }
        if ((i12 & 16) != 0) {
            list2 = claimRedeemInfo2.phone;
        } else {
            list2 = list;
        }
        if ((i12 & 32) != 0) {
            str12 = claimRedeemInfo2.email;
        } else {
            str12 = str5;
        }
        if ((i12 & 64) != 0) {
            str13 = claimRedeemInfo2.address;
        } else {
            str13 = str6;
        }
        if ((i12 & 128) != 0) {
            str14 = claimRedeemInfo2.postCode;
        } else {
            str14 = str7;
        }
        return claimRedeemInfo.copy(str8, str9, str10, str11, list2, str12, str13, str14);
    }

    public final String component1() {
        return this.f60191id;
    }

    public final String component2() {
        return this.activityId;
    }

    public final String component3() {
        return this.drawResultId;
    }

    public final String component4() {
        return this.receiverName;
    }

    public final List<PhoneInfo> component5() {
        return this.phone;
    }

    public final String component6() {
        return this.email;
    }

    public final String component7() {
        return this.address;
    }

    public final String component8() {
        return this.postCode;
    }

    public final ClaimRedeemInfo copy(String str, String str2, String str3, String str4, List<PhoneInfo> list, String str5, String str6, String str7) {
        return new ClaimRedeemInfo(str, str2, str3, str4, list, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaimRedeemInfo)) {
            return false;
        }
        ClaimRedeemInfo claimRedeemInfo = (ClaimRedeemInfo) obj;
        if (Intrinsics.c(this.f60191id, claimRedeemInfo.f60191id) && Intrinsics.c(this.activityId, claimRedeemInfo.activityId) && Intrinsics.c(this.drawResultId, claimRedeemInfo.drawResultId) && Intrinsics.c(this.receiverName, claimRedeemInfo.receiverName) && Intrinsics.c(this.phone, claimRedeemInfo.phone) && Intrinsics.c(this.email, claimRedeemInfo.email) && Intrinsics.c(this.address, claimRedeemInfo.address) && Intrinsics.c(this.postCode, claimRedeemInfo.postCode)) {
            return true;
        }
        return false;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getDrawResultId() {
        return this.drawResultId;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getId() {
        return this.f60191id;
    }

    public final List<PhoneInfo> getPhone() {
        return this.phone;
    }

    public final String getPostCode() {
        return this.postCode;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.f60191id;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.activityId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.drawResultId;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.receiverName;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        List<PhoneInfo> list = this.phone;
        if (list == null) {
            i15 = 0;
        } else {
            i15 = list.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str5 = this.email;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str6 = this.address;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str7 = this.postCode;
        if (str7 != null) {
            i18 = str7.hashCode();
        }
        return i25 + i18;
    }

    public String toString() {
        String str = this.f60191id;
        String str2 = this.activityId;
        String str3 = this.drawResultId;
        String str4 = this.receiverName;
        List<PhoneInfo> list = this.phone;
        String str5 = this.email;
        String str6 = this.address;
        String str7 = this.postCode;
        return "ClaimRedeemInfo(id=" + str + ", activityId=" + str2 + ", drawResultId=" + str3 + ", receiverName=" + str4 + ", phone=" + list + ", email=" + str5 + ", address=" + str6 + ", postCode=" + str7 + ")";
    }

    public ClaimRedeemInfo(String str, String str2, String str3, String str4, List<PhoneInfo> list, String str5, String str6, String str7) {
        this.f60191id = str;
        this.activityId = str2;
        this.drawResultId = str3;
        this.receiverName = str4;
        this.phone = list;
        this.email = str5;
        this.address = str6;
        this.postCode = str7;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ClaimRedeemInfo(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.util.List r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.ClaimRedeemInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

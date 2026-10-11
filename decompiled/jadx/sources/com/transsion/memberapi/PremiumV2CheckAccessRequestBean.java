package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015Jt\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\bJ\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001a\u0010\u0015¨\u00061"}, d2 = {"Lcom/transsion/memberapi/PremiumV2CheckAccessRequestBean;", "Landroid/os/Parcelable;", "subjectId", "", "entitlementKey", "entitlementProperty", "verifyValue", "se", "", "ep", "eps", "", "resolution", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;)V", "getSubjectId", "()Ljava/lang/String;", "getEntitlementKey", "getEntitlementProperty", "getVerifyValue", "getSe", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEp", "getEps", "()Ljava/util/List;", "getResolution", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;)Lcom/transsion/memberapi/PremiumV2CheckAccessRequestBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PremiumV2CheckAccessRequestBean implements Parcelable {
    public static final Parcelable.Creator<PremiumV2CheckAccessRequestBean> CREATOR = new a();
    private final String entitlementKey;
    private final String entitlementProperty;

    /* renamed from: ep  reason: collision with root package name */
    private final Integer f55819ep;
    private final List<Integer> eps;
    private final Integer resolution;

    /* renamed from: se  reason: collision with root package name */
    private final Integer f55820se;
    private final String subjectId;
    private final String verifyValue;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PremiumV2CheckAccessRequestBean createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            ArrayList arrayList;
            Integer num3;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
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
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                }
            }
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            return new PremiumV2CheckAccessRequestBean(readString, readString2, readString3, readString4, num, num2, arrayList, num3);
        }

        /* renamed from: b */
        public final PremiumV2CheckAccessRequestBean[] newArray(int i11) {
            return new PremiumV2CheckAccessRequestBean[i11];
        }
    }

    public PremiumV2CheckAccessRequestBean(String str, String str2, String str3, String str4, Integer num, Integer num2, List<Integer> list, Integer num3) {
        this.subjectId = str;
        this.entitlementKey = str2;
        this.entitlementProperty = str3;
        this.verifyValue = str4;
        this.f55820se = num;
        this.f55819ep = num2;
        this.eps = list;
        this.resolution = num3;
    }

    public static /* synthetic */ PremiumV2CheckAccessRequestBean copy$default(PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean, String str, String str2, String str3, String str4, Integer num, Integer num2, List list, Integer num3, int i11, Object obj) {
        String str5;
        String str6;
        String str7;
        String str8;
        Integer num4;
        Integer num5;
        List list2;
        Integer num6;
        PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean2 = premiumV2CheckAccessRequestBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str5 = premiumV2CheckAccessRequestBean2.subjectId;
        } else {
            str5 = str;
        }
        if ((i12 & 2) != 0) {
            str6 = premiumV2CheckAccessRequestBean2.entitlementKey;
        } else {
            str6 = str2;
        }
        if ((i12 & 4) != 0) {
            str7 = premiumV2CheckAccessRequestBean2.entitlementProperty;
        } else {
            str7 = str3;
        }
        if ((i12 & 8) != 0) {
            str8 = premiumV2CheckAccessRequestBean2.verifyValue;
        } else {
            str8 = str4;
        }
        if ((i12 & 16) != 0) {
            num4 = premiumV2CheckAccessRequestBean2.f55820se;
        } else {
            num4 = num;
        }
        if ((i12 & 32) != 0) {
            num5 = premiumV2CheckAccessRequestBean2.f55819ep;
        } else {
            num5 = num2;
        }
        if ((i12 & 64) != 0) {
            list2 = premiumV2CheckAccessRequestBean2.eps;
        } else {
            list2 = list;
        }
        if ((i12 & 128) != 0) {
            num6 = premiumV2CheckAccessRequestBean2.resolution;
        } else {
            num6 = num3;
        }
        return premiumV2CheckAccessRequestBean.copy(str5, str6, str7, str8, num4, num5, list2, num6);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.entitlementKey;
    }

    public final String component3() {
        return this.entitlementProperty;
    }

    public final String component4() {
        return this.verifyValue;
    }

    public final Integer component5() {
        return this.f55820se;
    }

    public final Integer component6() {
        return this.f55819ep;
    }

    public final List<Integer> component7() {
        return this.eps;
    }

    public final Integer component8() {
        return this.resolution;
    }

    public final PremiumV2CheckAccessRequestBean copy(String str, String str2, String str3, String str4, Integer num, Integer num2, List<Integer> list, Integer num3) {
        return new PremiumV2CheckAccessRequestBean(str, str2, str3, str4, num, num2, list, num3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PremiumV2CheckAccessRequestBean)) {
            return false;
        }
        PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean = (PremiumV2CheckAccessRequestBean) obj;
        if (Intrinsics.c(this.subjectId, premiumV2CheckAccessRequestBean.subjectId) && Intrinsics.c(this.entitlementKey, premiumV2CheckAccessRequestBean.entitlementKey) && Intrinsics.c(this.entitlementProperty, premiumV2CheckAccessRequestBean.entitlementProperty) && Intrinsics.c(this.verifyValue, premiumV2CheckAccessRequestBean.verifyValue) && Intrinsics.c(this.f55820se, premiumV2CheckAccessRequestBean.f55820se) && Intrinsics.c(this.f55819ep, premiumV2CheckAccessRequestBean.f55819ep) && Intrinsics.c(this.eps, premiumV2CheckAccessRequestBean.eps) && Intrinsics.c(this.resolution, premiumV2CheckAccessRequestBean.resolution)) {
            return true;
        }
        return false;
    }

    public final String getEntitlementKey() {
        return this.entitlementKey;
    }

    public final String getEntitlementProperty() {
        return this.entitlementProperty;
    }

    public final Integer getEp() {
        return this.f55819ep;
    }

    public final List<Integer> getEps() {
        return this.eps;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final Integer getSe() {
        return this.f55820se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getVerifyValue() {
        return this.verifyValue;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.subjectId;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.entitlementKey;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.entitlementProperty;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.verifyValue;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        Integer num = this.f55820se;
        if (num == null) {
            i15 = 0;
        } else {
            i15 = num.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        Integer num2 = this.f55819ep;
        if (num2 == null) {
            i16 = 0;
        } else {
            i16 = num2.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        List<Integer> list = this.eps;
        if (list == null) {
            i17 = 0;
        } else {
            i17 = list.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        Integer num3 = this.resolution;
        if (num3 != null) {
            i18 = num3.hashCode();
        }
        return i25 + i18;
    }

    public String toString() {
        String str = this.subjectId;
        String str2 = this.entitlementKey;
        String str3 = this.entitlementProperty;
        String str4 = this.verifyValue;
        Integer num = this.f55820se;
        Integer num2 = this.f55819ep;
        List<Integer> list = this.eps;
        Integer num3 = this.resolution;
        return "PremiumV2CheckAccessRequestBean(subjectId=" + str + ", entitlementKey=" + str2 + ", entitlementProperty=" + str3 + ", verifyValue=" + str4 + ", se=" + num + ", ep=" + num2 + ", eps=" + list + ", resolution=" + num3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.subjectId);
        parcel.writeString(this.entitlementKey);
        parcel.writeString(this.entitlementProperty);
        parcel.writeString(this.verifyValue);
        Integer num = this.f55820se;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.f55819ep;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        List<Integer> list = this.eps;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Integer intValue : list) {
                parcel.writeInt(intValue.intValue());
            }
        }
        Integer num3 = this.resolution;
        if (num3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(num3.intValue());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PremiumV2CheckAccessRequestBean(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.Integer r13, java.lang.Integer r14, java.util.List r15, java.lang.Integer r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
        /*
            r8 = this;
            r0 = r17
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x0032
            goto L_0x0034
        L_0x0032:
            r2 = r16
        L_0x0034:
            r10 = r8
            r11 = r9
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.memberapi.PremiumV2CheckAccessRequestBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.util.List, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

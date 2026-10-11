package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0006\u0010 \u001a\u00020\u0007J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006,"}, d2 = {"Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceItemsBean;", "Landroid/os/Parcelable;", "id", "", "name", "priceType", "value", "", "count", "countryCode", "imgUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getPriceType", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCount", "getCountryCode", "getImgUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceItemsBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryUserActivityInfoPriceItemsBean implements Parcelable {
    public static final Parcelable.Creator<LotteryUserActivityInfoPriceItemsBean> CREATOR = new a();
    private final Integer count;
    private final String countryCode;

    /* renamed from: id  reason: collision with root package name */
    private final String f52924id;
    private final String imgUrl;
    private final String name;
    private final String priceType;
    private final Integer value;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryUserActivityInfoPriceItemsBean createFromParcel(Parcel parcel) {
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
            return new LotteryUserActivityInfoPriceItemsBean(readString, readString2, readString3, num, num2, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final LotteryUserActivityInfoPriceItemsBean[] newArray(int i11) {
            return new LotteryUserActivityInfoPriceItemsBean[i11];
        }
    }

    public LotteryUserActivityInfoPriceItemsBean() {
        this((String) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LotteryUserActivityInfoPriceItemsBean copy$default(LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = lotteryUserActivityInfoPriceItemsBean.f52924id;
        }
        if ((i11 & 2) != 0) {
            str2 = lotteryUserActivityInfoPriceItemsBean.name;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = lotteryUserActivityInfoPriceItemsBean.priceType;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            num = lotteryUserActivityInfoPriceItemsBean.value;
        }
        Integer num3 = num;
        if ((i11 & 16) != 0) {
            num2 = lotteryUserActivityInfoPriceItemsBean.count;
        }
        Integer num4 = num2;
        if ((i11 & 32) != 0) {
            str4 = lotteryUserActivityInfoPriceItemsBean.countryCode;
        }
        String str8 = str4;
        if ((i11 & 64) != 0) {
            str5 = lotteryUserActivityInfoPriceItemsBean.imgUrl;
        }
        return lotteryUserActivityInfoPriceItemsBean.copy(str, str6, str7, num3, num4, str8, str5);
    }

    public final String component1() {
        return this.f52924id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.priceType;
    }

    public final Integer component4() {
        return this.value;
    }

    public final Integer component5() {
        return this.count;
    }

    public final String component6() {
        return this.countryCode;
    }

    public final String component7() {
        return this.imgUrl;
    }

    public final LotteryUserActivityInfoPriceItemsBean copy(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5) {
        return new LotteryUserActivityInfoPriceItemsBean(str, str2, str3, num, num2, str4, str5);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryUserActivityInfoPriceItemsBean)) {
            return false;
        }
        LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean = (LotteryUserActivityInfoPriceItemsBean) obj;
        if (Intrinsics.c(this.f52924id, lotteryUserActivityInfoPriceItemsBean.f52924id) && Intrinsics.c(this.name, lotteryUserActivityInfoPriceItemsBean.name) && Intrinsics.c(this.priceType, lotteryUserActivityInfoPriceItemsBean.priceType) && Intrinsics.c(this.value, lotteryUserActivityInfoPriceItemsBean.value) && Intrinsics.c(this.count, lotteryUserActivityInfoPriceItemsBean.count) && Intrinsics.c(this.countryCode, lotteryUserActivityInfoPriceItemsBean.countryCode) && Intrinsics.c(this.imgUrl, lotteryUserActivityInfoPriceItemsBean.imgUrl)) {
            return true;
        }
        return false;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getId() {
        return this.f52924id;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPriceType() {
        return this.priceType;
    }

    public final Integer getValue() {
        return this.value;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str = this.f52924id;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = i11 * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str3 = this.priceType;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        Integer num = this.value;
        if (num == null) {
            i14 = 0;
        } else {
            i14 = num.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        Integer num2 = this.count;
        if (num2 == null) {
            i15 = 0;
        } else {
            i15 = num2.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        String str4 = this.countryCode;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i23 = (i22 + i16) * 31;
        String str5 = this.imgUrl;
        if (str5 != null) {
            i17 = str5.hashCode();
        }
        return i23 + i17;
    }

    public String toString() {
        String str = this.f52924id;
        String str2 = this.name;
        String str3 = this.priceType;
        Integer num = this.value;
        Integer num2 = this.count;
        String str4 = this.countryCode;
        String str5 = this.imgUrl;
        return "LotteryUserActivityInfoPriceItemsBean(id=" + str + ", name=" + str2 + ", priceType=" + str3 + ", value=" + num + ", count=" + num2 + ", countryCode=" + str4 + ", imgUrl=" + str5 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f52924id);
        parcel.writeString(this.name);
        parcel.writeString(this.priceType);
        Integer num = this.value;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.count;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.countryCode);
        parcel.writeString(this.imgUrl);
    }

    public LotteryUserActivityInfoPriceItemsBean(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5) {
        this.f52924id = str;
        this.name = str2;
        this.priceType = str3;
        this.value = num;
        this.count = num2;
        this.countryCode = str4;
        this.imgUrl = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LotteryUserActivityInfoPriceItemsBean(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Integer r10, java.lang.Integer r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

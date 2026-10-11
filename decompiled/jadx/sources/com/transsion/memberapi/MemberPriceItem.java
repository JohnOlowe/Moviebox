package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006."}, d2 = {"Lcom/transsion/memberapi/MemberPriceItem;", "", "memberType", "", "description", "", "duration", "currencySymbol", "discountRate", "discountPrice", "", "priceUnit", "price", "skuId", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getMemberType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDescription", "()Ljava/lang/String;", "getDuration", "getCurrencySymbol", "getDiscountRate", "getDiscountPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPriceUnit", "getPrice", "getSkuId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/transsion/memberapi/MemberPriceItem;", "equals", "", "other", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberPriceItem {
    private final String currencySymbol;
    private final String description;
    private final Double discountPrice;
    private final Integer discountRate;
    private final String duration;
    private final Integer memberType;
    private final Double price;
    private final Double priceUnit;
    private final String skuId;

    public MemberPriceItem() {
        this((Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Double) null, (Double) null, (Double) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MemberPriceItem copy$default(MemberPriceItem memberPriceItem, Integer num, String str, String str2, String str3, Integer num2, Double d11, Double d12, Double d13, String str4, int i11, Object obj) {
        Integer num3;
        String str5;
        String str6;
        String str7;
        Integer num4;
        Double d14;
        Double d15;
        Double d16;
        String str8;
        MemberPriceItem memberPriceItem2 = memberPriceItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            num3 = memberPriceItem2.memberType;
        } else {
            num3 = num;
        }
        if ((i12 & 2) != 0) {
            str5 = memberPriceItem2.description;
        } else {
            str5 = str;
        }
        if ((i12 & 4) != 0) {
            str6 = memberPriceItem2.duration;
        } else {
            str6 = str2;
        }
        if ((i12 & 8) != 0) {
            str7 = memberPriceItem2.currencySymbol;
        } else {
            str7 = str3;
        }
        if ((i12 & 16) != 0) {
            num4 = memberPriceItem2.discountRate;
        } else {
            num4 = num2;
        }
        if ((i12 & 32) != 0) {
            d14 = memberPriceItem2.discountPrice;
        } else {
            d14 = d11;
        }
        if ((i12 & 64) != 0) {
            d15 = memberPriceItem2.priceUnit;
        } else {
            d15 = d12;
        }
        if ((i12 & 128) != 0) {
            d16 = memberPriceItem2.price;
        } else {
            d16 = d13;
        }
        if ((i12 & 256) != 0) {
            str8 = memberPriceItem2.skuId;
        } else {
            str8 = str4;
        }
        return memberPriceItem.copy(num3, str5, str6, str7, num4, d14, d15, d16, str8);
    }

    public final Integer component1() {
        return this.memberType;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.duration;
    }

    public final String component4() {
        return this.currencySymbol;
    }

    public final Integer component5() {
        return this.discountRate;
    }

    public final Double component6() {
        return this.discountPrice;
    }

    public final Double component7() {
        return this.priceUnit;
    }

    public final Double component8() {
        return this.price;
    }

    public final String component9() {
        return this.skuId;
    }

    public final MemberPriceItem copy(Integer num, String str, String str2, String str3, Integer num2, Double d11, Double d12, Double d13, String str4) {
        return new MemberPriceItem(num, str, str2, str3, num2, d11, d12, d13, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberPriceItem)) {
            return false;
        }
        MemberPriceItem memberPriceItem = (MemberPriceItem) obj;
        if (Intrinsics.c(this.memberType, memberPriceItem.memberType) && Intrinsics.c(this.description, memberPriceItem.description) && Intrinsics.c(this.duration, memberPriceItem.duration) && Intrinsics.c(this.currencySymbol, memberPriceItem.currencySymbol) && Intrinsics.c(this.discountRate, memberPriceItem.discountRate) && Intrinsics.c(this.discountPrice, memberPriceItem.discountPrice) && Intrinsics.c(this.priceUnit, memberPriceItem.priceUnit) && Intrinsics.c(this.price, memberPriceItem.price) && Intrinsics.c(this.skuId, memberPriceItem.skuId)) {
            return true;
        }
        return false;
    }

    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Double getDiscountPrice() {
        return this.discountPrice;
    }

    public final Integer getDiscountRate() {
        return this.discountRate;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final Integer getMemberType() {
        return this.memberType;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final Double getPriceUnit() {
        return this.priceUnit;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Integer num = this.memberType;
        int i19 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i20 = i11 * 31;
        String str = this.description;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        String str2 = this.duration;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        String str3 = this.currencySymbol;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        Integer num2 = this.discountRate;
        if (num2 == null) {
            i15 = 0;
        } else {
            i15 = num2.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        Double d11 = this.discountPrice;
        if (d11 == null) {
            i16 = 0;
        } else {
            i16 = d11.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        Double d12 = this.priceUnit;
        if (d12 == null) {
            i17 = 0;
        } else {
            i17 = d12.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        Double d13 = this.price;
        if (d13 == null) {
            i18 = 0;
        } else {
            i18 = d13.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str4 = this.skuId;
        if (str4 != null) {
            i19 = str4.hashCode();
        }
        return i27 + i19;
    }

    public String toString() {
        Integer num = this.memberType;
        String str = this.description;
        String str2 = this.duration;
        String str3 = this.currencySymbol;
        Integer num2 = this.discountRate;
        Double d11 = this.discountPrice;
        Double d12 = this.priceUnit;
        Double d13 = this.price;
        String str4 = this.skuId;
        return "MemberPriceItem(memberType=" + num + ", description=" + str + ", duration=" + str2 + ", currencySymbol=" + str3 + ", discountRate=" + num2 + ", discountPrice=" + d11 + ", priceUnit=" + d12 + ", price=" + d13 + ", skuId=" + str4 + ")";
    }

    public MemberPriceItem(Integer num, String str, String str2, String str3, Integer num2, Double d11, Double d12, Double d13, String str4) {
        this.memberType = num;
        this.description = str;
        this.duration = str2;
        this.currencySymbol = str3;
        this.discountRate = num2;
        this.discountPrice = d11;
        this.priceUnit = d12;
        this.price = d13;
        this.skuId = str4;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MemberPriceItem(java.lang.Integer r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.Integer r15, java.lang.Double r16, java.lang.Double r17, java.lang.Double r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.memberapi.MemberPriceItem.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

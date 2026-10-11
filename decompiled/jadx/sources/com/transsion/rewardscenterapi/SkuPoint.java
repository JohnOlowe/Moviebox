package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B·\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¹\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u0006="}, d2 = {"Lcom/transsion/rewardscenterapi/SkuPoint;", "Ljava/io/Serializable;", "skuId", "", "countryCode", "currency", "price", "", "category", "coin", "duration", "formattedPrice", "description", "subDescription", "durationUnitDesc", "durationCount", "currencySymbol", "priceUnit", "bizType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getSkuId", "()Ljava/lang/String;", "getCountryCode", "getCurrency", "getPrice", "()D", "getCategory", "getCoin", "getDuration", "getFormattedPrice", "getDescription", "getSubDescription", "getDurationUnitDesc", "getDurationCount", "getCurrencySymbol", "getPriceUnit", "getBizType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SkuPoint implements Serializable {
    private final String bizType;
    private final String category;
    private final String coin;
    private final String countryCode;
    private final String currency;
    private final String currencySymbol;
    private final String description;
    private final String duration;
    private final String durationCount;
    private final String durationUnitDesc;
    private final String formattedPrice;
    private final double price;
    private final double priceUnit;
    private final String skuId;
    private final String subDescription;

    public SkuPoint() {
        this((String) null, (String) null, (String) null, 0.0d, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0d, (String) null, 32767, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SkuPoint copy$default(SkuPoint skuPoint, String str, String str2, String str3, double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, double d12, String str13, int i11, Object obj) {
        String str14;
        String str15;
        String str16;
        double d13;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        double d14;
        String str26;
        SkuPoint skuPoint2 = skuPoint;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str14 = skuPoint2.skuId;
        } else {
            str14 = str;
        }
        if ((i12 & 2) != 0) {
            str15 = skuPoint2.countryCode;
        } else {
            str15 = str2;
        }
        if ((i12 & 4) != 0) {
            str16 = skuPoint2.currency;
        } else {
            str16 = str3;
        }
        if ((i12 & 8) != 0) {
            d13 = skuPoint2.price;
        } else {
            d13 = d11;
        }
        if ((i12 & 16) != 0) {
            str17 = skuPoint2.category;
        } else {
            str17 = str4;
        }
        if ((i12 & 32) != 0) {
            str18 = skuPoint2.coin;
        } else {
            str18 = str5;
        }
        if ((i12 & 64) != 0) {
            str19 = skuPoint2.duration;
        } else {
            str19 = str6;
        }
        if ((i12 & 128) != 0) {
            str20 = skuPoint2.formattedPrice;
        } else {
            str20 = str7;
        }
        if ((i12 & 256) != 0) {
            str21 = skuPoint2.description;
        } else {
            str21 = str8;
        }
        if ((i12 & 512) != 0) {
            str22 = skuPoint2.subDescription;
        } else {
            str22 = str9;
        }
        if ((i12 & 1024) != 0) {
            str23 = skuPoint2.durationUnitDesc;
        } else {
            str23 = str10;
        }
        if ((i12 & 2048) != 0) {
            str24 = skuPoint2.durationCount;
        } else {
            str24 = str11;
        }
        if ((i12 & 4096) != 0) {
            str25 = skuPoint2.currencySymbol;
        } else {
            str25 = str12;
        }
        String str27 = str25;
        String str28 = str24;
        if ((i12 & 8192) != 0) {
            d14 = skuPoint2.priceUnit;
        } else {
            d14 = d12;
        }
        if ((i12 & 16384) != 0) {
            str26 = skuPoint2.bizType;
        } else {
            str26 = str13;
        }
        return skuPoint.copy(str14, str15, str16, d13, str17, str18, str19, str20, str21, str22, str23, str28, str27, d14, str26);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component10() {
        return this.subDescription;
    }

    public final String component11() {
        return this.durationUnitDesc;
    }

    public final String component12() {
        return this.durationCount;
    }

    public final String component13() {
        return this.currencySymbol;
    }

    public final double component14() {
        return this.priceUnit;
    }

    public final String component15() {
        return this.bizType;
    }

    public final String component2() {
        return this.countryCode;
    }

    public final String component3() {
        return this.currency;
    }

    public final double component4() {
        return this.price;
    }

    public final String component5() {
        return this.category;
    }

    public final String component6() {
        return this.coin;
    }

    public final String component7() {
        return this.duration;
    }

    public final String component8() {
        return this.formattedPrice;
    }

    public final String component9() {
        return this.description;
    }

    public final SkuPoint copy(String str, String str2, String str3, double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, double d12, String str13) {
        return new SkuPoint(str, str2, str3, d11, str4, str5, str6, str7, str8, str9, str10, str11, str12, d12, str13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuPoint)) {
            return false;
        }
        SkuPoint skuPoint = (SkuPoint) obj;
        if (Intrinsics.c(this.skuId, skuPoint.skuId) && Intrinsics.c(this.countryCode, skuPoint.countryCode) && Intrinsics.c(this.currency, skuPoint.currency) && Double.compare(this.price, skuPoint.price) == 0 && Intrinsics.c(this.category, skuPoint.category) && Intrinsics.c(this.coin, skuPoint.coin) && Intrinsics.c(this.duration, skuPoint.duration) && Intrinsics.c(this.formattedPrice, skuPoint.formattedPrice) && Intrinsics.c(this.description, skuPoint.description) && Intrinsics.c(this.subDescription, skuPoint.subDescription) && Intrinsics.c(this.durationUnitDesc, skuPoint.durationUnitDesc) && Intrinsics.c(this.durationCount, skuPoint.durationCount) && Intrinsics.c(this.currencySymbol, skuPoint.currencySymbol) && Double.compare(this.priceUnit, skuPoint.priceUnit) == 0 && Intrinsics.c(this.bizType, skuPoint.bizType)) {
            return true;
        }
        return false;
    }

    public final String getBizType() {
        return this.bizType;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCoin() {
        return this.coin;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getDurationCount() {
        return this.durationCount;
    }

    public final String getDurationUnitDesc() {
        return this.durationUnitDesc;
    }

    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final double getPrice() {
        return this.price;
    }

    public final double getPriceUnit() {
        return this.priceUnit;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getSubDescription() {
        return this.subDescription;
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
        int i19;
        int i20;
        int i21;
        int i22;
        String str = this.skuId;
        int i23 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i24 = i11 * 31;
        String str2 = this.countryCode;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i25 = (i24 + i12) * 31;
        String str3 = this.currency;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int a11 = (((i25 + i13) * 31) + Double.doubleToLongBits(this.price)) * 31;
        String str4 = this.category;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i26 = (a11 + i14) * 31;
        String str5 = this.coin;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i27 = (i26 + i15) * 31;
        String str6 = this.duration;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i28 = (i27 + i16) * 31;
        String str7 = this.formattedPrice;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i29 = (i28 + i17) * 31;
        String str8 = this.description;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i30 = (i29 + i18) * 31;
        String str9 = this.subDescription;
        if (str9 == null) {
            i19 = 0;
        } else {
            i19 = str9.hashCode();
        }
        int i31 = (i30 + i19) * 31;
        String str10 = this.durationUnitDesc;
        if (str10 == null) {
            i20 = 0;
        } else {
            i20 = str10.hashCode();
        }
        int i32 = (i31 + i20) * 31;
        String str11 = this.durationCount;
        if (str11 == null) {
            i21 = 0;
        } else {
            i21 = str11.hashCode();
        }
        int i33 = (i32 + i21) * 31;
        String str12 = this.currencySymbol;
        if (str12 == null) {
            i22 = 0;
        } else {
            i22 = str12.hashCode();
        }
        int a12 = (((i33 + i22) * 31) + Double.doubleToLongBits(this.priceUnit)) * 31;
        String str13 = this.bizType;
        if (str13 != null) {
            i23 = str13.hashCode();
        }
        return a12 + i23;
    }

    public String toString() {
        String str = this.skuId;
        String str2 = this.countryCode;
        String str3 = this.currency;
        double d11 = this.price;
        String str4 = this.category;
        String str5 = this.coin;
        String str6 = this.duration;
        String str7 = this.formattedPrice;
        String str8 = this.description;
        String str9 = this.subDescription;
        String str10 = this.durationUnitDesc;
        String str11 = this.durationCount;
        String str12 = this.currencySymbol;
        double d12 = this.priceUnit;
        String str13 = this.bizType;
        return "SkuPoint(skuId=" + str + ", countryCode=" + str2 + ", currency=" + str3 + ", price=" + d11 + ", category=" + str4 + ", coin=" + str5 + ", duration=" + str6 + ", formattedPrice=" + str7 + ", description=" + str8 + ", subDescription=" + str9 + ", durationUnitDesc=" + str10 + ", durationCount=" + str11 + ", currencySymbol=" + str12 + ", priceUnit=" + d12 + ", bizType=" + str13 + ")";
    }

    public SkuPoint(String str, String str2, String str3, double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, double d12, String str13) {
        this.skuId = str;
        this.countryCode = str2;
        this.currency = str3;
        this.price = d11;
        this.category = str4;
        this.coin = str5;
        this.duration = str6;
        this.formattedPrice = str7;
        this.description = str8;
        this.subDescription = str9;
        this.durationUnitDesc = str10;
        this.durationCount = str11;
        this.currencySymbol = str12;
        this.priceUnit = d12;
        this.bizType = str13;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SkuPoint(java.lang.String r19, java.lang.String r20, java.lang.String r21, double r22, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, double r33, java.lang.String r35, int r36, kotlin.jvm.internal.DefaultConstructorMarker r37) {
        /*
            r18 = this;
            r0 = r36
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r19
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r20
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r21
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0021
            r8 = 0
            goto L_0x0023
        L_0x0021:
            r8 = r22
        L_0x0023:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x0029
            r5 = 0
            goto L_0x002b
        L_0x0029:
            r5 = r24
        L_0x002b:
            r10 = r0 & 32
            if (r10 == 0) goto L_0x0031
            r10 = 0
            goto L_0x0033
        L_0x0031:
            r10 = r25
        L_0x0033:
            r11 = r0 & 64
            if (r11 == 0) goto L_0x0039
            r11 = 0
            goto L_0x003b
        L_0x0039:
            r11 = r26
        L_0x003b:
            r12 = r0 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L_0x0041
            r12 = 0
            goto L_0x0043
        L_0x0041:
            r12 = r27
        L_0x0043:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L_0x0049
            r13 = 0
            goto L_0x004b
        L_0x0049:
            r13 = r28
        L_0x004b:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L_0x0051
            r14 = 0
            goto L_0x0053
        L_0x0051:
            r14 = r29
        L_0x0053:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L_0x0059
            r15 = 0
            goto L_0x005b
        L_0x0059:
            r15 = r30
        L_0x005b:
            r2 = r0 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x0061
            r2 = 0
            goto L_0x0063
        L_0x0061:
            r2 = r31
        L_0x0063:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L_0x0069
            r6 = 0
            goto L_0x006b
        L_0x0069:
            r6 = r32
        L_0x006b:
            r7 = r0 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L_0x0072
            r16 = 0
            goto L_0x0074
        L_0x0072:
            r16 = r33
        L_0x0074:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x007a
            r0 = 0
            goto L_0x007c
        L_0x007a:
            r0 = r35
        L_0x007c:
            r19 = r18
            r20 = r1
            r21 = r3
            r22 = r4
            r23 = r8
            r25 = r5
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            r32 = r2
            r33 = r6
            r34 = r16
            r36 = r0
            r19.<init>(r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r36)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.SkuPoint.<init>(java.lang.String, java.lang.String, java.lang.String, double, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, double, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

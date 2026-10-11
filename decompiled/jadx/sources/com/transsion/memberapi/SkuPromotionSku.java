package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010F\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010G\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00101Jþ\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\u0017HÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010!\u001a\u0004\b+\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010!\u001a\u0004\b/\u0010 R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u00102\u001a\u0004\b3\u00101¨\u0006O"}, d2 = {"Lcom/transsion/memberapi/SkuPromotionSku;", "", "skuId", "", "countryCode", "currency", "price", "", "category", "coin", "duration", "formattedPrice", "description", "subDescription", "durationUnitDesc", "durationCount", "currencySymbol", "priceUnit", "bizType", "title", "hotIcon", "discountPrice", "discountRate", "", "vipLevel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getSkuId", "()Ljava/lang/String;", "getCountryCode", "getCurrency", "getPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCategory", "getCoin", "getDuration", "getFormattedPrice", "getDescription", "getSubDescription", "getDurationUnitDesc", "getDurationCount", "getCurrencySymbol", "getPriceUnit", "getBizType", "getTitle", "getHotIcon", "getDiscountPrice", "getDiscountRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVipLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/memberapi/SkuPromotionSku;", "equals", "", "other", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SkuPromotionSku {
    private final String bizType;
    private final String category;
    private final String coin;
    private final String countryCode;
    private final String currency;
    private final String currencySymbol;
    private final String description;
    private final Double discountPrice;
    private final Integer discountRate;
    private final String duration;
    private final String durationCount;
    private final String durationUnitDesc;
    private final String formattedPrice;
    private final String hotIcon;
    private final Double price;
    private final Double priceUnit;
    private final String skuId;
    private final String subDescription;
    private final String title;
    private final Integer vipLevel;

    public SkuPromotionSku() {
        this((String) null, (String) null, (String) null, (Double) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Double) null, (String) null, (String) null, (String) null, (Double) null, (Integer) null, (Integer) null, 1048575, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SkuPromotionSku copy$default(SkuPromotionSku skuPromotionSku, String str, String str2, String str3, Double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Double d12, String str13, String str14, String str15, Double d13, Integer num, Integer num2, int i11, Object obj) {
        SkuPromotionSku skuPromotionSku2 = skuPromotionSku;
        int i12 = i11;
        return skuPromotionSku.copy((i12 & 1) != 0 ? skuPromotionSku2.skuId : str, (i12 & 2) != 0 ? skuPromotionSku2.countryCode : str2, (i12 & 4) != 0 ? skuPromotionSku2.currency : str3, (i12 & 8) != 0 ? skuPromotionSku2.price : d11, (i12 & 16) != 0 ? skuPromotionSku2.category : str4, (i12 & 32) != 0 ? skuPromotionSku2.coin : str5, (i12 & 64) != 0 ? skuPromotionSku2.duration : str6, (i12 & 128) != 0 ? skuPromotionSku2.formattedPrice : str7, (i12 & 256) != 0 ? skuPromotionSku2.description : str8, (i12 & 512) != 0 ? skuPromotionSku2.subDescription : str9, (i12 & 1024) != 0 ? skuPromotionSku2.durationUnitDesc : str10, (i12 & 2048) != 0 ? skuPromotionSku2.durationCount : str11, (i12 & 4096) != 0 ? skuPromotionSku2.currencySymbol : str12, (i12 & 8192) != 0 ? skuPromotionSku2.priceUnit : d12, (i12 & 16384) != 0 ? skuPromotionSku2.bizType : str13, (i12 & 32768) != 0 ? skuPromotionSku2.title : str14, (i12 & 65536) != 0 ? skuPromotionSku2.hotIcon : str15, (i12 & 131072) != 0 ? skuPromotionSku2.discountPrice : d13, (i12 & 262144) != 0 ? skuPromotionSku2.discountRate : num, (i12 & 524288) != 0 ? skuPromotionSku2.vipLevel : num2);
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

    public final Double component14() {
        return this.priceUnit;
    }

    public final String component15() {
        return this.bizType;
    }

    public final String component16() {
        return this.title;
    }

    public final String component17() {
        return this.hotIcon;
    }

    public final Double component18() {
        return this.discountPrice;
    }

    public final Integer component19() {
        return this.discountRate;
    }

    public final String component2() {
        return this.countryCode;
    }

    public final Integer component20() {
        return this.vipLevel;
    }

    public final String component3() {
        return this.currency;
    }

    public final Double component4() {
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

    public final SkuPromotionSku copy(String str, String str2, String str3, Double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Double d12, String str13, String str14, String str15, Double d13, Integer num, Integer num2) {
        return new SkuPromotionSku(str, str2, str3, d11, str4, str5, str6, str7, str8, str9, str10, str11, str12, d12, str13, str14, str15, d13, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuPromotionSku)) {
            return false;
        }
        SkuPromotionSku skuPromotionSku = (SkuPromotionSku) obj;
        if (Intrinsics.c(this.skuId, skuPromotionSku.skuId) && Intrinsics.c(this.countryCode, skuPromotionSku.countryCode) && Intrinsics.c(this.currency, skuPromotionSku.currency) && Intrinsics.c(this.price, skuPromotionSku.price) && Intrinsics.c(this.category, skuPromotionSku.category) && Intrinsics.c(this.coin, skuPromotionSku.coin) && Intrinsics.c(this.duration, skuPromotionSku.duration) && Intrinsics.c(this.formattedPrice, skuPromotionSku.formattedPrice) && Intrinsics.c(this.description, skuPromotionSku.description) && Intrinsics.c(this.subDescription, skuPromotionSku.subDescription) && Intrinsics.c(this.durationUnitDesc, skuPromotionSku.durationUnitDesc) && Intrinsics.c(this.durationCount, skuPromotionSku.durationCount) && Intrinsics.c(this.currencySymbol, skuPromotionSku.currencySymbol) && Intrinsics.c(this.priceUnit, skuPromotionSku.priceUnit) && Intrinsics.c(this.bizType, skuPromotionSku.bizType) && Intrinsics.c(this.title, skuPromotionSku.title) && Intrinsics.c(this.hotIcon, skuPromotionSku.hotIcon) && Intrinsics.c(this.discountPrice, skuPromotionSku.discountPrice) && Intrinsics.c(this.discountRate, skuPromotionSku.discountRate) && Intrinsics.c(this.vipLevel, skuPromotionSku.vipLevel)) {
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

    public final Double getDiscountPrice() {
        return this.discountPrice;
    }

    public final Integer getDiscountRate() {
        return this.discountRate;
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

    public final String getHotIcon() {
        return this.hotIcon;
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

    public final String getSubDescription() {
        return this.subDescription;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getVipLevel() {
        return this.vipLevel;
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
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str = this.skuId;
        int i30 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i31 = i11 * 31;
        String str2 = this.countryCode;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i32 = (i31 + i12) * 31;
        String str3 = this.currency;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i33 = (i32 + i13) * 31;
        Double d11 = this.price;
        if (d11 == null) {
            i14 = 0;
        } else {
            i14 = d11.hashCode();
        }
        int i34 = (i33 + i14) * 31;
        String str4 = this.category;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i35 = (i34 + i15) * 31;
        String str5 = this.coin;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i36 = (i35 + i16) * 31;
        String str6 = this.duration;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i37 = (i36 + i17) * 31;
        String str7 = this.formattedPrice;
        if (str7 == null) {
            i18 = 0;
        } else {
            i18 = str7.hashCode();
        }
        int i38 = (i37 + i18) * 31;
        String str8 = this.description;
        if (str8 == null) {
            i19 = 0;
        } else {
            i19 = str8.hashCode();
        }
        int i39 = (i38 + i19) * 31;
        String str9 = this.subDescription;
        if (str9 == null) {
            i20 = 0;
        } else {
            i20 = str9.hashCode();
        }
        int i40 = (i39 + i20) * 31;
        String str10 = this.durationUnitDesc;
        if (str10 == null) {
            i21 = 0;
        } else {
            i21 = str10.hashCode();
        }
        int i41 = (i40 + i21) * 31;
        String str11 = this.durationCount;
        if (str11 == null) {
            i22 = 0;
        } else {
            i22 = str11.hashCode();
        }
        int i42 = (i41 + i22) * 31;
        String str12 = this.currencySymbol;
        if (str12 == null) {
            i23 = 0;
        } else {
            i23 = str12.hashCode();
        }
        int i43 = (i42 + i23) * 31;
        Double d12 = this.priceUnit;
        if (d12 == null) {
            i24 = 0;
        } else {
            i24 = d12.hashCode();
        }
        int i44 = (i43 + i24) * 31;
        String str13 = this.bizType;
        if (str13 == null) {
            i25 = 0;
        } else {
            i25 = str13.hashCode();
        }
        int i45 = (i44 + i25) * 31;
        String str14 = this.title;
        if (str14 == null) {
            i26 = 0;
        } else {
            i26 = str14.hashCode();
        }
        int i46 = (i45 + i26) * 31;
        String str15 = this.hotIcon;
        if (str15 == null) {
            i27 = 0;
        } else {
            i27 = str15.hashCode();
        }
        int i47 = (i46 + i27) * 31;
        Double d13 = this.discountPrice;
        if (d13 == null) {
            i28 = 0;
        } else {
            i28 = d13.hashCode();
        }
        int i48 = (i47 + i28) * 31;
        Integer num = this.discountRate;
        if (num == null) {
            i29 = 0;
        } else {
            i29 = num.hashCode();
        }
        int i49 = (i48 + i29) * 31;
        Integer num2 = this.vipLevel;
        if (num2 != null) {
            i30 = num2.hashCode();
        }
        return i49 + i30;
    }

    public String toString() {
        String str = this.skuId;
        String str2 = this.countryCode;
        String str3 = this.currency;
        Double d11 = this.price;
        String str4 = this.category;
        String str5 = this.coin;
        String str6 = this.duration;
        String str7 = this.formattedPrice;
        String str8 = this.description;
        String str9 = this.subDescription;
        String str10 = this.durationUnitDesc;
        String str11 = this.durationCount;
        String str12 = this.currencySymbol;
        Double d12 = this.priceUnit;
        String str13 = this.bizType;
        String str14 = this.title;
        String str15 = this.hotIcon;
        Double d13 = this.discountPrice;
        Integer num = this.discountRate;
        Integer num2 = this.vipLevel;
        return "SkuPromotionSku(skuId=" + str + ", countryCode=" + str2 + ", currency=" + str3 + ", price=" + d11 + ", category=" + str4 + ", coin=" + str5 + ", duration=" + str6 + ", formattedPrice=" + str7 + ", description=" + str8 + ", subDescription=" + str9 + ", durationUnitDesc=" + str10 + ", durationCount=" + str11 + ", currencySymbol=" + str12 + ", priceUnit=" + d12 + ", bizType=" + str13 + ", title=" + str14 + ", hotIcon=" + str15 + ", discountPrice=" + d13 + ", discountRate=" + num + ", vipLevel=" + num2 + ")";
    }

    public SkuPromotionSku(String str, String str2, String str3, Double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Double d12, String str13, String str14, String str15, Double d13, Integer num, Integer num2) {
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
        this.title = str14;
        this.hotIcon = str15;
        this.discountPrice = d13;
        this.discountRate = num;
        this.vipLevel = num2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SkuPromotionSku(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.Double r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.Double r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.Double r39, java.lang.Integer r40, java.lang.Integer r41, int r42, kotlin.jvm.internal.DefaultConstructorMarker r43) {
        /*
            r21 = this;
            r0 = r42
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r22
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r23
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r24
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r25
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r26
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r27
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r28
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r29
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r30
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r31
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r32
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r33
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r34
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r35
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r36
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r37
        L_0x0086:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r38
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r39
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r40
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r20
            if (r0 == 0) goto L_0x00af
            r0 = 0
            goto L_0x00b1
        L_0x00af:
            r0 = r41
        L_0x00b1:
            r22 = r21
            r23 = r1
            r24 = r3
            r25 = r4
            r26 = r5
            r27 = r6
            r28 = r7
            r29 = r8
            r30 = r9
            r31 = r10
            r32 = r11
            r33 = r12
            r34 = r13
            r35 = r14
            r36 = r15
            r37 = r2
            r38 = r16
            r39 = r17
            r40 = r18
            r41 = r19
            r42 = r0
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.memberapi.SkuPromotionSku.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Double, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Double, java.lang.String, java.lang.String, java.lang.String, java.lang.Double, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

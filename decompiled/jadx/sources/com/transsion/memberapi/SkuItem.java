package com.transsion.memberapi;

import androidx.annotation.Keep;
import com.hisavana.common.tracking.TrackingKey;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0007HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0007HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010:J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0016HÆ\u0003JÀ\u0001\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010VJ\u0013\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010ZHÖ\u0003J\t\u0010[\u001a\u00020\u0013HÖ\u0001J\t\u0010\\\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001a\u0010\t\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001a\u0010\r\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\u001a\u0010\u0010\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u001a\u0010\u0011\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u0010\u001cR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006]"}, d2 = {"Lcom/transsion/memberapi/SkuItem;", "Ljava/io/Serializable;", "skuId", "", "countryCode", "currency", "price", "", "category", "coin", "duration", "description", "subDescription", "formattedPrice", "durationUnitDesc", "durationCount", "currencySymbol", "priceUnit", "userPoints", "", "hotIcon", "memberDetail", "Lcom/transsion/memberapi/MemberDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/Integer;Ljava/lang/String;Lcom/transsion/memberapi/MemberDetail;)V", "getSkuId", "()Ljava/lang/String;", "setSkuId", "(Ljava/lang/String;)V", "getCountryCode", "setCountryCode", "getCurrency", "setCurrency", "getPrice", "()D", "setPrice", "(D)V", "getCategory", "setCategory", "getCoin", "setCoin", "getDuration", "setDuration", "getDescription", "setDescription", "getSubDescription", "setSubDescription", "getFormattedPrice", "setFormattedPrice", "getDurationUnitDesc", "setDurationUnitDesc", "getDurationCount", "setDurationCount", "getCurrencySymbol", "setCurrencySymbol", "getPriceUnit", "setPriceUnit", "getUserPoints", "()Ljava/lang/Integer;", "setUserPoints", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHotIcon", "setHotIcon", "getMemberDetail", "()Lcom/transsion/memberapi/MemberDetail;", "setMemberDetail", "(Lcom/transsion/memberapi/MemberDetail;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/Integer;Ljava/lang/String;Lcom/transsion/memberapi/MemberDetail;)Lcom/transsion/memberapi/SkuItem;", "equals", "", "other", "", "hashCode", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SkuItem implements Serializable {
    private String category;
    private String coin;
    private String countryCode;
    private String currency;
    private String currencySymbol;
    private String description;
    private String duration;
    private String durationCount;
    private String durationUnitDesc;
    private String formattedPrice;
    private String hotIcon;
    private MemberDetail memberDetail;
    private double price;
    private double priceUnit;
    private String skuId;
    private String subDescription;
    private Integer userPoints;

    public SkuItem(String str, String str2, String str3, double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, double d12, Integer num, String str13, MemberDetail memberDetail2) {
        String str14 = str3;
        String str15 = str4;
        String str16 = str5;
        String str17 = str6;
        String str18 = str7;
        String str19 = str9;
        String str20 = str10;
        String str21 = str11;
        String str22 = str12;
        Intrinsics.h(str, "skuId");
        Intrinsics.h(str2, "countryCode");
        Intrinsics.h(str14, "currency");
        Intrinsics.h(str15, "category");
        Intrinsics.h(str16, "coin");
        Intrinsics.h(str17, "duration");
        Intrinsics.h(str18, TrackingKey.DESCRIPTION);
        Intrinsics.h(str19, "formattedPrice");
        Intrinsics.h(str20, "durationUnitDesc");
        Intrinsics.h(str21, "durationCount");
        Intrinsics.h(str22, "currencySymbol");
        this.skuId = str;
        this.countryCode = str2;
        this.currency = str14;
        this.price = d11;
        this.category = str15;
        this.coin = str16;
        this.duration = str17;
        this.description = str18;
        this.subDescription = str8;
        this.formattedPrice = str19;
        this.durationUnitDesc = str20;
        this.durationCount = str21;
        this.currencySymbol = str22;
        this.priceUnit = d12;
        this.userPoints = num;
        this.hotIcon = str13;
        this.memberDetail = memberDetail2;
    }

    public static /* synthetic */ SkuItem copy$default(SkuItem skuItem, String str, String str2, String str3, double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, double d12, Integer num, String str13, MemberDetail memberDetail2, int i11, Object obj) {
        SkuItem skuItem2 = skuItem;
        int i12 = i11;
        return skuItem.copy((i12 & 1) != 0 ? skuItem2.skuId : str, (i12 & 2) != 0 ? skuItem2.countryCode : str2, (i12 & 4) != 0 ? skuItem2.currency : str3, (i12 & 8) != 0 ? skuItem2.price : d11, (i12 & 16) != 0 ? skuItem2.category : str4, (i12 & 32) != 0 ? skuItem2.coin : str5, (i12 & 64) != 0 ? skuItem2.duration : str6, (i12 & 128) != 0 ? skuItem2.description : str7, (i12 & 256) != 0 ? skuItem2.subDescription : str8, (i12 & 512) != 0 ? skuItem2.formattedPrice : str9, (i12 & 1024) != 0 ? skuItem2.durationUnitDesc : str10, (i12 & 2048) != 0 ? skuItem2.durationCount : str11, (i12 & 4096) != 0 ? skuItem2.currencySymbol : str12, (i12 & 8192) != 0 ? skuItem2.priceUnit : d12, (i12 & 16384) != 0 ? skuItem2.userPoints : num, (32768 & i12) != 0 ? skuItem2.hotIcon : str13, (i12 & 65536) != 0 ? skuItem2.memberDetail : memberDetail2);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component10() {
        return this.formattedPrice;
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

    public final Integer component15() {
        return this.userPoints;
    }

    public final String component16() {
        return this.hotIcon;
    }

    public final MemberDetail component17() {
        return this.memberDetail;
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
        return this.description;
    }

    public final String component9() {
        return this.subDescription;
    }

    public final SkuItem copy(String str, String str2, String str3, double d11, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, double d12, Integer num, String str13, MemberDetail memberDetail2) {
        String str14 = str;
        Intrinsics.h(str14, "skuId");
        Intrinsics.h(str2, "countryCode");
        Intrinsics.h(str3, "currency");
        Intrinsics.h(str4, "category");
        Intrinsics.h(str5, "coin");
        Intrinsics.h(str6, "duration");
        Intrinsics.h(str7, TrackingKey.DESCRIPTION);
        Intrinsics.h(str9, "formattedPrice");
        Intrinsics.h(str10, "durationUnitDesc");
        Intrinsics.h(str11, "durationCount");
        Intrinsics.h(str12, "currencySymbol");
        return new SkuItem(str14, str2, str3, d11, str4, str5, str6, str7, str8, str9, str10, str11, str12, d12, num, str13, memberDetail2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuItem)) {
            return false;
        }
        SkuItem skuItem = (SkuItem) obj;
        if (Intrinsics.c(this.skuId, skuItem.skuId) && Intrinsics.c(this.countryCode, skuItem.countryCode) && Intrinsics.c(this.currency, skuItem.currency) && Double.compare(this.price, skuItem.price) == 0 && Intrinsics.c(this.category, skuItem.category) && Intrinsics.c(this.coin, skuItem.coin) && Intrinsics.c(this.duration, skuItem.duration) && Intrinsics.c(this.description, skuItem.description) && Intrinsics.c(this.subDescription, skuItem.subDescription) && Intrinsics.c(this.formattedPrice, skuItem.formattedPrice) && Intrinsics.c(this.durationUnitDesc, skuItem.durationUnitDesc) && Intrinsics.c(this.durationCount, skuItem.durationCount) && Intrinsics.c(this.currencySymbol, skuItem.currencySymbol) && Double.compare(this.priceUnit, skuItem.priceUnit) == 0 && Intrinsics.c(this.userPoints, skuItem.userPoints) && Intrinsics.c(this.hotIcon, skuItem.hotIcon) && Intrinsics.c(this.memberDetail, skuItem.memberDetail)) {
            return true;
        }
        return false;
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

    public final String getHotIcon() {
        return this.hotIcon;
    }

    public final MemberDetail getMemberDetail() {
        return this.memberDetail;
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

    public final Integer getUserPoints() {
        return this.userPoints;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int hashCode = ((((((((((((((this.skuId.hashCode() * 31) + this.countryCode.hashCode()) * 31) + this.currency.hashCode()) * 31) + Double.doubleToLongBits(this.price)) * 31) + this.category.hashCode()) * 31) + this.coin.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str = this.subDescription;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int hashCode2 = (((((((((((hashCode + i11) * 31) + this.formattedPrice.hashCode()) * 31) + this.durationUnitDesc.hashCode()) * 31) + this.durationCount.hashCode()) * 31) + this.currencySymbol.hashCode()) * 31) + Double.doubleToLongBits(this.priceUnit)) * 31;
        Integer num = this.userPoints;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i15 = (hashCode2 + i12) * 31;
        String str2 = this.hotIcon;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i16 = (i15 + i13) * 31;
        MemberDetail memberDetail2 = this.memberDetail;
        if (memberDetail2 != null) {
            i14 = memberDetail2.hashCode();
        }
        return i16 + i14;
    }

    public final void setCategory(String str) {
        Intrinsics.h(str, "<set-?>");
        this.category = str;
    }

    public final void setCoin(String str) {
        Intrinsics.h(str, "<set-?>");
        this.coin = str;
    }

    public final void setCountryCode(String str) {
        Intrinsics.h(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setCurrency(String str) {
        Intrinsics.h(str, "<set-?>");
        this.currency = str;
    }

    public final void setCurrencySymbol(String str) {
        Intrinsics.h(str, "<set-?>");
        this.currencySymbol = str;
    }

    public final void setDescription(String str) {
        Intrinsics.h(str, "<set-?>");
        this.description = str;
    }

    public final void setDuration(String str) {
        Intrinsics.h(str, "<set-?>");
        this.duration = str;
    }

    public final void setDurationCount(String str) {
        Intrinsics.h(str, "<set-?>");
        this.durationCount = str;
    }

    public final void setDurationUnitDesc(String str) {
        Intrinsics.h(str, "<set-?>");
        this.durationUnitDesc = str;
    }

    public final void setFormattedPrice(String str) {
        Intrinsics.h(str, "<set-?>");
        this.formattedPrice = str;
    }

    public final void setHotIcon(String str) {
        this.hotIcon = str;
    }

    public final void setMemberDetail(MemberDetail memberDetail2) {
        this.memberDetail = memberDetail2;
    }

    public final void setPrice(double d11) {
        this.price = d11;
    }

    public final void setPriceUnit(double d11) {
        this.priceUnit = d11;
    }

    public final void setSkuId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.skuId = str;
    }

    public final void setSubDescription(String str) {
        this.subDescription = str;
    }

    public final void setUserPoints(Integer num) {
        this.userPoints = num;
    }

    public String toString() {
        String str = this.skuId;
        String str2 = this.countryCode;
        String str3 = this.currency;
        double d11 = this.price;
        String str4 = this.category;
        String str5 = this.coin;
        String str6 = this.duration;
        String str7 = this.description;
        String str8 = this.subDescription;
        String str9 = this.formattedPrice;
        String str10 = this.durationUnitDesc;
        String str11 = this.durationCount;
        String str12 = this.currencySymbol;
        double d12 = this.priceUnit;
        Integer num = this.userPoints;
        String str13 = this.hotIcon;
        MemberDetail memberDetail2 = this.memberDetail;
        return "SkuItem(skuId=" + str + ", countryCode=" + str2 + ", currency=" + str3 + ", price=" + d11 + ", category=" + str4 + ", coin=" + str5 + ", duration=" + str6 + ", description=" + str7 + ", subDescription=" + str8 + ", formattedPrice=" + str9 + ", durationUnitDesc=" + str10 + ", durationCount=" + str11 + ", currencySymbol=" + str12 + ", priceUnit=" + d12 + ", userPoints=" + num + ", hotIcon=" + str13 + ", memberDetail=" + memberDetail2 + ")";
    }
}

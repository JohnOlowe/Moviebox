package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010/\u001a\u000200J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000200HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001J\u0016\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u000200R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u0006<"}, d2 = {"Lcom/transsion/payment/lib/bean/TsSkuBean;", "Landroid/os/Parcelable;", "skuId", "", "coin", "countryCode", "currency", "price", "category", "Lcom/transsion/payment/lib/bean/SkuCategory;", "duration", "description", "formattedPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/payment/lib/bean/SkuCategory;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSkuId", "()Ljava/lang/String;", "setSkuId", "(Ljava/lang/String;)V", "getCoin", "setCoin", "getCountryCode", "setCountryCode", "getCurrency", "setCurrency", "getPrice", "setPrice", "getCategory", "()Lcom/transsion/payment/lib/bean/SkuCategory;", "setCategory", "(Lcom/transsion/payment/lib/bean/SkuCategory;)V", "getDuration", "setDuration", "getDescription", "setDescription", "getFormattedPrice", "setFormattedPrice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class TsSkuBean implements Parcelable {
    public static final Parcelable.Creator<TsSkuBean> CREATOR = new a();
    private SkuCategory category;
    private String coin;
    private String countryCode;
    private String currency;
    private String description;
    private String duration;
    private String formattedPrice;
    private String price;
    private String skuId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TsSkuBean createFromParcel(Parcel parcel) {
            SkuCategory valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                valueOf = SkuCategory.valueOf(parcel.readString());
            }
            return new TsSkuBean(readString, readString2, readString3, readString4, readString5, valueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final TsSkuBean[] newArray(int i11) {
            return new TsSkuBean[i11];
        }
    }

    public TsSkuBean(String str, String str2, String str3, String str4, String str5, SkuCategory skuCategory, String str6, String str7, String str8) {
        this.skuId = str;
        this.coin = str2;
        this.countryCode = str3;
        this.currency = str4;
        this.price = str5;
        this.category = skuCategory;
        this.duration = str6;
        this.description = str7;
        this.formattedPrice = str8;
    }

    public static /* synthetic */ TsSkuBean copy$default(TsSkuBean tsSkuBean, String str, String str2, String str3, String str4, String str5, SkuCategory skuCategory, String str6, String str7, String str8, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        SkuCategory skuCategory2;
        String str14;
        String str15;
        String str16;
        TsSkuBean tsSkuBean2 = tsSkuBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = tsSkuBean2.skuId;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = tsSkuBean2.coin;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = tsSkuBean2.countryCode;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            str12 = tsSkuBean2.currency;
        } else {
            str12 = str4;
        }
        if ((i12 & 16) != 0) {
            str13 = tsSkuBean2.price;
        } else {
            str13 = str5;
        }
        if ((i12 & 32) != 0) {
            skuCategory2 = tsSkuBean2.category;
        } else {
            skuCategory2 = skuCategory;
        }
        if ((i12 & 64) != 0) {
            str14 = tsSkuBean2.duration;
        } else {
            str14 = str6;
        }
        if ((i12 & 128) != 0) {
            str15 = tsSkuBean2.description;
        } else {
            str15 = str7;
        }
        if ((i12 & 256) != 0) {
            str16 = tsSkuBean2.formattedPrice;
        } else {
            str16 = str8;
        }
        return tsSkuBean.copy(str9, str10, str11, str12, str13, skuCategory2, str14, str15, str16);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component2() {
        return this.coin;
    }

    public final String component3() {
        return this.countryCode;
    }

    public final String component4() {
        return this.currency;
    }

    public final String component5() {
        return this.price;
    }

    public final SkuCategory component6() {
        return this.category;
    }

    public final String component7() {
        return this.duration;
    }

    public final String component8() {
        return this.description;
    }

    public final String component9() {
        return this.formattedPrice;
    }

    public final TsSkuBean copy(String str, String str2, String str3, String str4, String str5, SkuCategory skuCategory, String str6, String str7, String str8) {
        return new TsSkuBean(str, str2, str3, str4, str5, skuCategory, str6, str7, str8);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TsSkuBean)) {
            return false;
        }
        TsSkuBean tsSkuBean = (TsSkuBean) obj;
        if (Intrinsics.c(this.skuId, tsSkuBean.skuId) && Intrinsics.c(this.coin, tsSkuBean.coin) && Intrinsics.c(this.countryCode, tsSkuBean.countryCode) && Intrinsics.c(this.currency, tsSkuBean.currency) && Intrinsics.c(this.price, tsSkuBean.price) && this.category == tsSkuBean.category && Intrinsics.c(this.duration, tsSkuBean.duration) && Intrinsics.c(this.description, tsSkuBean.description) && Intrinsics.c(this.formattedPrice, tsSkuBean.formattedPrice)) {
            return true;
        }
        return false;
    }

    public final SkuCategory getCategory() {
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

    public final String getDescription() {
        return this.description;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final String getPrice() {
        return this.price;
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
        String str = this.skuId;
        int i19 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i20 = i11 * 31;
        String str2 = this.coin;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        String str3 = this.countryCode;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        String str4 = this.currency;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str5 = this.price;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        SkuCategory skuCategory = this.category;
        if (skuCategory == null) {
            i16 = 0;
        } else {
            i16 = skuCategory.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        String str6 = this.duration;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        String str7 = this.description;
        if (str7 == null) {
            i18 = 0;
        } else {
            i18 = str7.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str8 = this.formattedPrice;
        if (str8 != null) {
            i19 = str8.hashCode();
        }
        return i27 + i19;
    }

    public final void setCategory(SkuCategory skuCategory) {
        this.category = skuCategory;
    }

    public final void setCoin(String str) {
        this.coin = str;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final void setFormattedPrice(String str) {
        this.formattedPrice = str;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }

    public String toString() {
        String str = this.skuId;
        String str2 = this.coin;
        String str3 = this.countryCode;
        String str4 = this.currency;
        String str5 = this.price;
        SkuCategory skuCategory = this.category;
        String str6 = this.duration;
        String str7 = this.description;
        String str8 = this.formattedPrice;
        return "TsSkuBean(skuId=" + str + ", coin=" + str2 + ", countryCode=" + str3 + ", currency=" + str4 + ", price=" + str5 + ", category=" + skuCategory + ", duration=" + str6 + ", description=" + str7 + ", formattedPrice=" + str8 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.skuId);
        parcel.writeString(this.coin);
        parcel.writeString(this.countryCode);
        parcel.writeString(this.currency);
        parcel.writeString(this.price);
        SkuCategory skuCategory = this.category;
        if (skuCategory == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(skuCategory.name());
        }
        parcel.writeString(this.duration);
        parcel.writeString(this.description);
        parcel.writeString(this.formattedPrice);
    }
}

/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoPriceItemsBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Integer count;
    private final String countryCode;
    private final String id;
    private final String imgUrl;
    private final String name;
    private final String priceType;
    private final Integer value;

    static {
        LotteryUserActivityInfoPriceItemsBean$a lotteryUserActivityInfoPriceItemsBean$a = new LotteryUserActivityInfoPriceItemsBean$a();
        CREATOR = lotteryUserActivityInfoPriceItemsBean$a;
    }

    public LotteryUserActivityInfoPriceItemsBean() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public LotteryUserActivityInfoPriceItemsBean(String string2, String string3, String string4, Integer n8, Integer n9, String string5, String string6) {
        this.id = string2;
        this.name = string3;
        this.priceType = string4;
        this.value = n8;
        this.count = n9;
        this.countryCode = string5;
        this.imgUrl = string6;
    }

    public /* synthetic */ LotteryUserActivityInfoPriceItemsBean(String object, String object2, String string2, Integer object3, Integer n8, String object4, String string3, int n9, DefaultConstructorMarker object5) {
        String string4;
        int n10 = n9 & 1;
        if (n10 != 0) {
            n10 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n11 = n9 & 2;
        Object object6 = n11 != 0 ? null : object2;
        n11 = n9 & 4;
        String string5 = n11 != 0 ? null : string2;
        n11 = n9 & 8;
        Object object7 = n11 != 0 ? null : object3;
        n11 = n9 & 0x10;
        Integer n12 = n11 != 0 ? null : n8;
        n11 = n9 & 0x20;
        Object object8 = n11 != 0 ? null : object4;
        n11 = n9 & 0x40;
        if (n11 != 0) {
            n9 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        object = this;
        object2 = object5;
        string2 = object6;
        object3 = string5;
        n8 = object7;
        object4 = n12;
        string3 = object8;
        this((String)object5, (String)object6, string5, (Integer)object7, n12, (String)object8, string4);
    }

    public static /* synthetic */ LotteryUserActivityInfoPriceItemsBean copy$default(LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean, String string2, String object, String string3, Integer object2, Integer object3, String object4, String object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = lotteryUserActivityInfoPriceItemsBean.id;
        }
        if ((n9 = n8 & 2) != 0) {
            object = lotteryUserActivityInfoPriceItemsBean.name;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = lotteryUserActivityInfoPriceItemsBean.priceType;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = lotteryUserActivityInfoPriceItemsBean.value;
        }
        Integer n11 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = lotteryUserActivityInfoPriceItemsBean.count;
        }
        Integer n12 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = lotteryUserActivityInfoPriceItemsBean.countryCode;
        }
        String string5 = object4;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            object5 = lotteryUserActivityInfoPriceItemsBean.imgUrl;
        }
        String string6 = object5;
        object = lotteryUserActivityInfoPriceItemsBean;
        string3 = string2;
        object2 = object6;
        object3 = string4;
        object4 = n11;
        object5 = n12;
        object6 = string6;
        return lotteryUserActivityInfoPriceItemsBean.copy(string2, (String)object2, string4, n11, n12, string5, string6);
    }

    public final String component1() {
        return this.id;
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

    public final LotteryUserActivityInfoPriceItemsBean copy(String string2, String string3, String string4, Integer n8, Integer n9, String string5, String string6) {
        LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean = new LotteryUserActivityInfoPriceItemsBean(string2, string3, string4, n8, n9, string5, string6);
        return lotteryUserActivityInfoPriceItemsBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserActivityInfoPriceItemsBean;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserActivityInfoPriceItemsBean)object;
        Object object2 = this.id;
        Object object3 = ((LotteryUserActivityInfoPriceItemsBean)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((LotteryUserActivityInfoPriceItemsBean)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.priceType;
        object3 = ((LotteryUserActivityInfoPriceItemsBean)object).priceType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.value;
        object3 = ((LotteryUserActivityInfoPriceItemsBean)object).value;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.count;
        object3 = ((LotteryUserActivityInfoPriceItemsBean)object).count;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryCode;
        object3 = ((LotteryUserActivityInfoPriceItemsBean)object).countryCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.imgUrl;
        object = ((LotteryUserActivityInfoPriceItemsBean)object).imgUrl;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getId() {
        return this.id;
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
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.priceType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.value;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.count;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.imgUrl;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        String string4 = this.priceType;
        Integer n8 = this.value;
        Integer n9 = this.count;
        String string5 = this.countryCode;
        String string6 = this.imgUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserActivityInfoPriceItemsBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", priceType=");
        stringBuilder.append(string4);
        stringBuilder.append(", value=");
        stringBuilder.append(n8);
        stringBuilder.append(", count=");
        stringBuilder.append(n9);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string5);
        stringBuilder.append(", imgUrl=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.priceType;
        parcel.writeString((String)object);
        object = this.value;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.count;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.countryCode;
        parcel.writeString((String)object);
        object = this.imgUrl;
        parcel.writeString((String)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.CountryItem$a;
import com.transsion.home.tv.bean.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

public final class CountryItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String countryCode;
    private String countryFlag;
    private ImageInfo countryFlagImage;
    private String countryName;
    private transient boolean isSelected;
    private String timezone;

    static {
        CountryItem$a countryItem$a = new CountryItem$a();
        CREATOR = countryItem$a;
        $stable = 8;
    }

    public CountryItem(String string2, String string3, String string4, ImageInfo imageInfo, String string5) {
        this.timezone = string2;
        this.countryCode = string3;
        this.countryName = string4;
        this.countryFlagImage = imageInfo;
        this.countryFlag = string5;
    }

    public static /* synthetic */ CountryItem copy$default(CountryItem countryItem, String string2, String object, String string3, ImageInfo object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = countryItem.timezone;
        }
        if ((n9 = n8 & 2) != 0) {
            object = countryItem.countryCode;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = countryItem.countryName;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = countryItem.countryFlagImage;
        }
        ImageInfo imageInfo = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = countryItem.countryFlag;
        }
        String string6 = string4;
        object = countryItem;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string6;
        return countryItem.copy(string2, (String)object2, string5, imageInfo, string6);
    }

    public static /* synthetic */ void isSelected$annotations() {
    }

    public final String component1() {
        return this.timezone;
    }

    public final String component2() {
        return this.countryCode;
    }

    public final String component3() {
        return this.countryName;
    }

    public final ImageInfo component4() {
        return this.countryFlagImage;
    }

    public final String component5() {
        return this.countryFlag;
    }

    public final CountryItem copy(String string2, String string3, String string4, ImageInfo imageInfo, String string5) {
        CountryItem countryItem = new CountryItem(string2, string3, string4, imageInfo, string5);
        return countryItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CountryItem;
        if (!bl2) {
            return false;
        }
        object = (CountryItem)object;
        Object object2 = this.timezone;
        Object object3 = ((CountryItem)object).timezone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryCode;
        object3 = ((CountryItem)object).countryCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryName;
        object3 = ((CountryItem)object).countryName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryFlagImage;
        object3 = ((CountryItem)object).countryFlagImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryFlag;
        object = ((CountryItem)object).countryFlag;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryFlag() {
        return this.countryFlag;
    }

    public final ImageInfo getCountryFlagImage() {
        return this.countryFlagImage;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.timezone;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.countryCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryFlagImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ImageInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryFlag;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public final void setCountryFlag(String string2) {
        this.countryFlag = string2;
    }

    public final void setCountryFlagImage(ImageInfo imageInfo) {
        this.countryFlagImage = imageInfo;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public final void setTimezone(String string2) {
        this.timezone = string2;
    }

    public String toString() {
        String string2 = this.timezone;
        String string3 = this.countryCode;
        String string4 = this.countryName;
        ImageInfo imageInfo = this.countryFlagImage;
        String string5 = this.countryFlag;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CountryItem(timezone=");
        stringBuilder.append(string2);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string3);
        stringBuilder.append(", countryName=");
        stringBuilder.append(string4);
        stringBuilder.append(", countryFlagImage=");
        stringBuilder.append(imageInfo);
        stringBuilder.append(", countryFlag=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.timezone;
        parcel.writeString((String)object);
        object = this.countryCode;
        parcel.writeString((String)object);
        object = this.countryName;
        parcel.writeString((String)object);
        object = this.countryFlagImage;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            ((ImageInfo)object).writeToParcel(parcel, n8);
        }
        string2 = this.countryFlag;
        parcel.writeString(string2);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvHomeTabItem$a;
import com.transsion.shorttv._channel.model.ShortTvNameImage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvHomeTabItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String displayType;
    private String name;
    private ShortTvNameImage nameImage;
    private ShortTvNameImage selectNameImage;
    private String tabCode;
    private Integer tabId;
    private String type;
    private String url;

    static {
        ShortTvHomeTabItem$a shortTvHomeTabItem$a = new ShortTvHomeTabItem$a();
        CREATOR = shortTvHomeTabItem$a;
    }

    public ShortTvHomeTabItem(String string2, Integer n8, String string3, String string4, String string5, ShortTvNameImage shortTvNameImage, ShortTvNameImage shortTvNameImage2, String string6) {
        Intrinsics.h(string4, "url");
        this.name = string2;
        this.tabId = n8;
        this.type = string3;
        this.url = string4;
        this.tabCode = string5;
        this.nameImage = shortTvNameImage;
        this.selectNameImage = shortTvNameImage2;
        this.displayType = string6;
    }

    public /* synthetic */ ShortTvHomeTabItem(String string2, Integer n8, String string3, String string4, String string5, ShortTvNameImage shortTvNameImage, ShortTvNameImage shortTvNameImage2, String string6, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        String string7;
        int n10 = n9;
        int n11 = n9 & 0x20;
        ShortTvNameImage shortTvNameImage3 = n11 != 0 ? null : shortTvNameImage;
        n11 = n10 & 0x40;
        ShortTvNameImage shortTvNameImage4 = n11 != 0 ? null : shortTvNameImage2;
        String string8 = (n10 &= 0x80) != 0 ? (string7 = "SHORTTV") : string6;
        this(string2, n8, string3, string4, string5, shortTvNameImage3, shortTvNameImage4, string8);
    }

    public static /* synthetic */ ShortTvHomeTabItem copy$default(ShortTvHomeTabItem shortTvHomeTabItem, String string2, Integer n8, String string3, String string4, String string5, ShortTvNameImage shortTvNameImage, ShortTvNameImage shortTvNameImage2, String string6, int n9, Object object) {
        ShortTvHomeTabItem shortTvHomeTabItem2 = shortTvHomeTabItem;
        int n10 = n9;
        int n11 = n9 & 1;
        String string7 = n11 != 0 ? shortTvHomeTabItem.name : string2;
        int n12 = n10 & 2;
        Integer n13 = n12 != 0 ? shortTvHomeTabItem2.tabId : n8;
        int n14 = n10 & 4;
        String string8 = n14 != 0 ? shortTvHomeTabItem2.type : string3;
        int n15 = n10 & 8;
        String string9 = n15 != 0 ? shortTvHomeTabItem2.url : string4;
        int n16 = n10 & 0x10;
        String string10 = n16 != 0 ? shortTvHomeTabItem2.tabCode : string5;
        int n17 = n10 & 0x20;
        ShortTvNameImage shortTvNameImage3 = n17 != 0 ? shortTvHomeTabItem2.nameImage : shortTvNameImage;
        int n18 = n10 & 0x40;
        ShortTvNameImage shortTvNameImage4 = n18 != 0 ? shortTvHomeTabItem2.selectNameImage : shortTvNameImage2;
        String string11 = (n10 &= 0x80) != 0 ? shortTvHomeTabItem2.displayType : string6;
        string2 = string7;
        n8 = n13;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        shortTvNameImage = shortTvNameImage3;
        shortTvNameImage2 = shortTvNameImage4;
        string6 = string11;
        return shortTvHomeTabItem.copy(string7, n13, string8, string9, string10, shortTvNameImage3, shortTvNameImage4, string11);
    }

    public final String component1() {
        return this.name;
    }

    public final Integer component2() {
        return this.tabId;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.tabCode;
    }

    public final ShortTvNameImage component6() {
        return this.nameImage;
    }

    public final ShortTvNameImage component7() {
        return this.selectNameImage;
    }

    public final String component8() {
        return this.displayType;
    }

    public final ShortTvHomeTabItem copy(String string2, Integer n8, String string3, String string4, String string5, ShortTvNameImage shortTvNameImage, ShortTvNameImage shortTvNameImage2, String string6) {
        Intrinsics.h(string4, "url");
        ShortTvHomeTabItem shortTvHomeTabItem = new ShortTvHomeTabItem(string2, n8, string3, string4, string5, shortTvNameImage, shortTvNameImage2, string6);
        return shortTvHomeTabItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTvHomeTabItem;
        if (!bl2) {
            return false;
        }
        object = (ShortTvHomeTabItem)object;
        Object object2 = this.name;
        Object object3 = ((ShortTvHomeTabItem)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabId;
        object3 = ((ShortTvHomeTabItem)object).tabId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((ShortTvHomeTabItem)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((ShortTvHomeTabItem)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabCode;
        object3 = ((ShortTvHomeTabItem)object).tabCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nameImage;
        object3 = ((ShortTvHomeTabItem)object).nameImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.selectNameImage;
        object3 = ((ShortTvHomeTabItem)object).selectNameImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.displayType;
        object = ((ShortTvHomeTabItem)object).displayType;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDisplayType() {
        return this.displayType;
    }

    public final String getName() {
        return this.name;
    }

    public final ShortTvNameImage getNameImage() {
        return this.nameImage;
    }

    public final ShortTvNameImage getSelectNameImage() {
        return this.selectNameImage;
    }

    public final String getTabCode() {
        return this.tabCode;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.name;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.tabId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.url.hashCode();
        n9 = (n9 + n8) * 31;
        object = this.tabCode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nameImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ShortTvNameImage)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.selectNameImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ShortTvNameImage)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.displayType;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isOpenLandPage() {
        return false;
    }

    public final void setDisplayType(String string2) {
        this.displayType = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNameImage(ShortTvNameImage shortTvNameImage) {
        this.nameImage = shortTvNameImage;
    }

    public final void setSelectNameImage(ShortTvNameImage shortTvNameImage) {
        this.selectNameImage = shortTvNameImage;
    }

    public final void setTabCode(String string2) {
        this.tabCode = string2;
    }

    public final void setTabId(Integer n8) {
        this.tabId = n8;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public String toString() {
        String string2 = this.name;
        Integer n8 = this.tabId;
        String string3 = this.type;
        String string4 = this.url;
        String string5 = this.tabCode;
        ShortTvNameImage shortTvNameImage = this.nameImage;
        ShortTvNameImage shortTvNameImage2 = this.selectNameImage;
        String string6 = this.displayType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvHomeTabItem(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", tabId=");
        stringBuilder.append(n8);
        stringBuilder.append(", type=");
        stringBuilder.append(string3);
        stringBuilder.append(", url=");
        stringBuilder.append(string4);
        stringBuilder.append(", tabCode=");
        stringBuilder.append(string5);
        stringBuilder.append(", nameImage=");
        stringBuilder.append(shortTvNameImage);
        stringBuilder.append(", selectNameImage=");
        stringBuilder.append(shortTvNameImage2);
        stringBuilder.append(", displayType=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.name;
        parcel.writeString((String)object);
        object = this.tabId;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = (Integer)object;
            parcel.writeInt(n10);
        }
        object = this.type;
        parcel.writeString((String)object);
        object = this.url;
        parcel.writeString((String)object);
        object = this.tabCode;
        parcel.writeString((String)object);
        object = this.nameImage;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ShortTvNameImage)object).writeToParcel(parcel, n8);
        }
        object = this.selectNameImage;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ShortTvNameImage)object).writeToParcel(parcel, n8);
        }
        String string2 = this.displayType;
        parcel.writeString(string2);
    }
}


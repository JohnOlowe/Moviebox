/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.HomeTabItem$a;
import com.transsion.home.bean.NameImage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HomeTabItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String displayType;
    private Boolean isEducationTab;
    private String name;
    private NameImage nameImage;
    private NameImage selectNameImage;
    private String tabCode;
    private Integer tabId;
    private String type;
    private String url;

    static {
        HomeTabItem$a homeTabItem$a = new HomeTabItem$a();
        CREATOR = homeTabItem$a;
        $stable = 8;
    }

    public HomeTabItem(String string2, Integer n8, String string3, String string4, String string5, NameImage nameImage, NameImage nameImage2, String string6, Boolean bl) {
        Intrinsics.h(string4, "url");
        this.name = string2;
        this.tabId = n8;
        this.type = string3;
        this.url = string4;
        this.tabCode = string5;
        this.nameImage = nameImage;
        this.selectNameImage = nameImage2;
        this.displayType = string6;
        this.isEducationTab = bl;
    }

    public /* synthetic */ HomeTabItem(String string2, Integer n8, String string3, String string4, String string5, NameImage nameImage, NameImage nameImage2, String string6, Boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bl2;
        String string7;
        int n10 = n9;
        int n11 = n9 & 0x20;
        NameImage nameImage3 = n11 != 0 ? null : nameImage;
        n11 = n10 & 0x40;
        NameImage nameImage4 = n11 != 0 ? null : nameImage2;
        n11 = n10 & 0x80;
        String string8 = n11 != 0 ? (string7 = "REDIRECT") : string6;
        Boolean bl3 = (n10 &= 0x100) != 0 ? (bl2 = Boolean.FALSE) : bl;
        this(string2, n8, string3, string4, string5, nameImage3, nameImage4, string8, bl3);
    }

    public static /* synthetic */ HomeTabItem copy$default(HomeTabItem homeTabItem, String string2, Integer n8, String string3, String string4, String string5, NameImage nameImage, NameImage nameImage2, String string6, Boolean bl, int n9, Object object) {
        HomeTabItem homeTabItem2 = homeTabItem;
        int n10 = n9;
        int n11 = n9 & 1;
        String string7 = n11 != 0 ? homeTabItem.name : string2;
        int n12 = n10 & 2;
        Integer n13 = n12 != 0 ? homeTabItem2.tabId : n8;
        int n14 = n10 & 4;
        String string8 = n14 != 0 ? homeTabItem2.type : string3;
        int n15 = n10 & 8;
        String string9 = n15 != 0 ? homeTabItem2.url : string4;
        int n16 = n10 & 0x10;
        String string10 = n16 != 0 ? homeTabItem2.tabCode : string5;
        int n17 = n10 & 0x20;
        NameImage nameImage3 = n17 != 0 ? homeTabItem2.nameImage : nameImage;
        int n18 = n10 & 0x40;
        NameImage nameImage4 = n18 != 0 ? homeTabItem2.selectNameImage : nameImage2;
        int n19 = n10 & 0x80;
        String string11 = n19 != 0 ? homeTabItem2.displayType : string6;
        Boolean bl2 = (n10 &= 0x100) != 0 ? homeTabItem2.isEducationTab : bl;
        string2 = string7;
        n8 = n13;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        nameImage = nameImage3;
        nameImage2 = nameImage4;
        string6 = string11;
        bl = bl2;
        return homeTabItem.copy(string7, n13, string8, string9, string10, nameImage3, nameImage4, string11, bl2);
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

    public final NameImage component6() {
        return this.nameImage;
    }

    public final NameImage component7() {
        return this.selectNameImage;
    }

    public final String component8() {
        return this.displayType;
    }

    public final Boolean component9() {
        return this.isEducationTab;
    }

    public final HomeTabItem copy(String string2, Integer n8, String string3, String string4, String string5, NameImage nameImage, NameImage nameImage2, String string6, Boolean bl) {
        Intrinsics.h(string4, "url");
        HomeTabItem homeTabItem = new HomeTabItem(string2, n8, string3, string4, string5, nameImage, nameImage2, string6, bl);
        return homeTabItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HomeTabItem;
        if (!bl2) {
            return false;
        }
        object = (HomeTabItem)object;
        Object object2 = this.name;
        Object object3 = ((HomeTabItem)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabId;
        object3 = ((HomeTabItem)object).tabId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((HomeTabItem)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((HomeTabItem)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabCode;
        object3 = ((HomeTabItem)object).tabCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nameImage;
        object3 = ((HomeTabItem)object).nameImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.selectNameImage;
        object3 = ((HomeTabItem)object).selectNameImage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.displayType;
        object3 = ((HomeTabItem)object).displayType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isEducationTab;
        object = ((HomeTabItem)object).isEducationTab;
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

    public final NameImage getNameImage() {
        return this.nameImage;
    }

    public final NameImage getSelectNameImage() {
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
            n8 = ((NameImage)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.selectNameImage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((NameImage)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.displayType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isEducationTab;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isEducationTab() {
        return this.isEducationTab;
    }

    public final boolean isOpenLandPage() {
        String string2 = this.displayType;
        String string3 = "NEW_PAGE";
        int n8 = Intrinsics.c(string2, string3);
        if (n8 != 0 && (n8 = (string2 = this.url).length()) > 0) {
            n8 = 1;
        } else {
            n8 = 0;
            string2 = null;
        }
        return n8 != 0;
    }

    public final void setDisplayType(String string2) {
        this.displayType = string2;
    }

    public final void setEducationTab(Boolean bl) {
        this.isEducationTab = bl;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNameImage(NameImage nameImage) {
        this.nameImage = nameImage;
    }

    public final void setSelectNameImage(NameImage nameImage) {
        this.selectNameImage = nameImage;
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
        NameImage nameImage = this.nameImage;
        NameImage nameImage2 = this.selectNameImage;
        String string6 = this.displayType;
        Boolean bl = this.isEducationTab;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomeTabItem(name=");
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
        stringBuilder.append(nameImage);
        stringBuilder.append(", selectNameImage=");
        stringBuilder.append(nameImage2);
        stringBuilder.append(", displayType=");
        stringBuilder.append(string6);
        stringBuilder.append(", isEducationTab=");
        stringBuilder.append(bl);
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
            ((NameImage)object).writeToParcel(parcel, n8);
        }
        object = this.selectNameImage;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((NameImage)object).writeToParcel(parcel, n8);
        }
        Object object2 = this.displayType;
        parcel.writeString((String)object2);
        object2 = this.isEducationTab;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object2).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
    }
}


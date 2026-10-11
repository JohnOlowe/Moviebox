/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import com.transsion.bean.HomePopupInfo$a;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int closeDelay;
    private String externalUrl;
    private final long id;
    private String img;
    private String innerUrl;
    private final String name;
    private int type;

    static {
        HomePopupInfo$a homePopupInfo$a = new HomePopupInfo$a();
        CREATOR = homePopupInfo$a;
    }

    public HomePopupInfo(long l8, String string2, int n8, String string3, int n9, String string4, String string5) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "img");
        Intrinsics.h(string4, "innerUrl");
        Intrinsics.h(string5, "externalUrl");
        this.id = l8;
        this.name = string2;
        this.type = n8;
        this.img = string3;
        this.closeDelay = n9;
        this.innerUrl = string4;
        this.externalUrl = string5;
    }

    public static /* synthetic */ HomePopupInfo copy$default(HomePopupInfo homePopupInfo, long l8, String string2, int n8, String string3, int n9, String string4, String string5, int n10, Object object) {
        HomePopupInfo homePopupInfo2 = homePopupInfo;
        int n11 = n10 & 1;
        long l9 = n11 != 0 ? homePopupInfo.id : l8;
        int n12 = n10 & 2;
        String string6 = n12 != 0 ? homePopupInfo2.name : string2;
        int n13 = n10 & 4;
        n13 = n13 != 0 ? homePopupInfo2.type : n8;
        int n14 = n10 & 8;
        String string7 = n14 != 0 ? homePopupInfo2.img : string3;
        int n15 = n10 & 0x10;
        n15 = n15 != 0 ? homePopupInfo2.closeDelay : n9;
        int n16 = n10 & 0x20;
        String string8 = n16 != 0 ? homePopupInfo2.innerUrl : string4;
        int n17 = n10 & 0x40;
        String string9 = n17 != 0 ? homePopupInfo2.externalUrl : string5;
        l8 = l9;
        string2 = string6;
        n8 = n13;
        string3 = string7;
        n9 = n15;
        string4 = string8;
        string5 = string9;
        return homePopupInfo.copy(l9, string6, n13, string7, n15, string8, string9);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.type;
    }

    public final String component4() {
        return this.img;
    }

    public final int component5() {
        return this.closeDelay;
    }

    public final String component6() {
        return this.innerUrl;
    }

    public final String component7() {
        return this.externalUrl;
    }

    public final HomePopupInfo copy(long l8, String string2, int n8, String string3, int n9, String string4, String string5) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "img");
        Intrinsics.h(string4, "innerUrl");
        Intrinsics.h(string5, "externalUrl");
        HomePopupInfo homePopupInfo = new HomePopupInfo(l8, string2, n8, string3, n9, string4, string5);
        return homePopupInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HomePopupInfo;
        if (n8 == 0) {
            return false;
        }
        object = (HomePopupInfo)object;
        long l8 = this.id;
        long l9 = ((HomePopupInfo)object).id;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        String string2 = this.name;
        String string3 = ((HomePopupInfo)object).name;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.type;
        int n9 = ((HomePopupInfo)object).type;
        if (n8 != n9) {
            return false;
        }
        string2 = this.img;
        string3 = ((HomePopupInfo)object).img;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.closeDelay;
        n9 = ((HomePopupInfo)object).closeDelay;
        if (n8 != n9) {
            return false;
        }
        string2 = this.innerUrl;
        string3 = ((HomePopupInfo)object).innerUrl;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.externalUrl;
        object = ((HomePopupInfo)object).externalUrl;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getCloseDelay() {
        return this.closeDelay;
    }

    public final String getExternalUrl() {
        return this.externalUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getInnerUrl() {
        return this.innerUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int n8 = s.a(this.id) * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.type;
        n8 = (n8 + n9) * 31;
        n9 = this.img.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.closeDelay;
        n8 = (n8 + n9) * 31;
        n9 = this.innerUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.externalUrl.hashCode();
        return n8 + n9;
    }

    public final void setExternalUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.externalUrl = string2;
    }

    public final void setImg(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.img = string2;
    }

    public final void setInnerUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.innerUrl = string2;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public String toString() {
        long l8 = this.id;
        String string2 = this.name;
        int n8 = this.type;
        String string3 = this.img;
        int n9 = this.closeDelay;
        String string4 = this.innerUrl;
        String string5 = this.externalUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePopupInfo(id=");
        stringBuilder.append(l8);
        stringBuilder.append(", name=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(", img=");
        stringBuilder.append(string3);
        stringBuilder.append(", closeDelay=");
        stringBuilder.append(n9);
        stringBuilder.append(", innerUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", externalUrl=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        long l8 = this.id;
        parcel.writeLong(l8);
        String string2 = this.name;
        parcel.writeString(string2);
        n8 = this.type;
        parcel.writeInt(n8);
        string2 = this.img;
        parcel.writeString(string2);
        n8 = this.closeDelay;
        parcel.writeInt(n8);
        string2 = this.innerUrl;
        parcel.writeString(string2);
        string2 = this.externalUrl;
        parcel.writeString(string2);
    }
}


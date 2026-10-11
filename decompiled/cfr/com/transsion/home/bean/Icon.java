/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.Icon$a;
import kotlin.jvm.internal.Intrinsics;

public final class Icon
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String defaultBigIcon;
    private final String defaultIcon;
    private String selectBigIcon;
    private final String selectIcon;

    static {
        Icon$a icon$a = new Icon$a();
        CREATOR = icon$a;
        $stable = 8;
    }

    public Icon(String string2, String string3, String string4, String string5) {
        this.selectIcon = string2;
        this.defaultIcon = string3;
        this.defaultBigIcon = string4;
        this.selectBigIcon = string5;
    }

    public static /* synthetic */ Icon copy$default(Icon icon, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = icon.selectIcon;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = icon.defaultIcon;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = icon.defaultBigIcon;
        }
        if ((n8 &= 8) != 0) {
            string5 = icon.selectBigIcon;
        }
        return icon.copy(string2, string3, string4, string5);
    }

    public final String component1() {
        return this.selectIcon;
    }

    public final String component2() {
        return this.defaultIcon;
    }

    public final String component3() {
        return this.defaultBigIcon;
    }

    public final String component4() {
        return this.selectBigIcon;
    }

    public final Icon copy(String string2, String string3, String string4, String string5) {
        Icon icon = new Icon(string2, string3, string4, string5);
        return icon;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Icon;
        if (!bl2) {
            return false;
        }
        object = (Icon)object;
        String string2 = this.selectIcon;
        String string3 = ((Icon)object).selectIcon;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.defaultIcon;
        string3 = ((Icon)object).defaultIcon;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.defaultBigIcon;
        string3 = ((Icon)object).defaultBigIcon;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.selectBigIcon;
        object = ((Icon)object).selectBigIcon;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDefaultBigIcon() {
        return this.defaultBigIcon;
    }

    public final String getDefaultIcon() {
        return this.defaultIcon;
    }

    public final String getSelectBigIcon() {
        return this.selectBigIcon;
    }

    public final String getSelectIcon() {
        return this.selectIcon;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.selectIcon;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.defaultIcon;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.defaultBigIcon;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.selectBigIcon;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setDefaultBigIcon(String string2) {
        this.defaultBigIcon = string2;
    }

    public final void setSelectBigIcon(String string2) {
        this.selectBigIcon = string2;
    }

    public String toString() {
        String string2 = this.selectIcon;
        String string3 = this.defaultIcon;
        String string4 = this.defaultBigIcon;
        String string5 = this.selectBigIcon;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Icon(selectIcon=");
        stringBuilder.append(string2);
        stringBuilder.append(", defaultIcon=");
        stringBuilder.append(string3);
        stringBuilder.append(", defaultBigIcon=");
        stringBuilder.append(string4);
        stringBuilder.append(", selectBigIcon=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.selectIcon;
        parcel.writeString(string2);
        string2 = this.defaultIcon;
        parcel.writeString(string2);
        string2 = this.defaultBigIcon;
        parcel.writeString(string2);
        string2 = this.selectBigIcon;
        parcel.writeString(string2);
    }
}


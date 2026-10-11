/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.Text$a;
import kotlin.jvm.internal.Intrinsics;

public final class Text
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String defaultColor;
    private final String selectColor;

    static {
        Text$a text$a = new Text$a();
        CREATOR = text$a;
        $stable = 8;
    }

    public Text(String string2, String string3) {
        Intrinsics.h(string2, "selectColor");
        Intrinsics.h(string3, "defaultColor");
        this.selectColor = string2;
        this.defaultColor = string3;
    }

    public static /* synthetic */ Text copy$default(Text text, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = text.selectColor;
        }
        if ((n8 &= 2) != 0) {
            string3 = text.defaultColor;
        }
        return text.copy(string2, string3);
    }

    public final String component1() {
        return this.selectColor;
    }

    public final String component2() {
        return this.defaultColor;
    }

    public final Text copy(String string2, String string3) {
        Intrinsics.h(string2, "selectColor");
        Intrinsics.h(string3, "defaultColor");
        Text text = new Text(string2, string3);
        return text;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Text;
        if (!bl2) {
            return false;
        }
        object = (Text)object;
        String string2 = this.selectColor;
        String string3 = ((Text)object).selectColor;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.defaultColor;
        object = ((Text)object).defaultColor;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDefaultColor() {
        return this.defaultColor;
    }

    public final String getSelectColor() {
        return this.selectColor;
    }

    public int hashCode() {
        int n8 = this.selectColor.hashCode() * 31;
        int n9 = this.defaultColor.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.selectColor;
        String string3 = this.defaultColor;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Text(selectColor=");
        stringBuilder.append(string2);
        stringBuilder.append(", defaultColor=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.selectColor;
        parcel.writeString(string2);
        string2 = this.defaultColor;
        parcel.writeString(string2);
    }
}


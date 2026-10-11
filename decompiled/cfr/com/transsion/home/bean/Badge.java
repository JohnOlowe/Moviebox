/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.Badge$a;
import kotlin.jvm.internal.Intrinsics;

public final class Badge
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private final String bgHue;
    private final String text;

    static {
        Badge$a badge$a = new Badge$a();
        CREATOR = badge$a;
        $stable = 8;
    }

    public Badge(String string2, String string3) {
        Intrinsics.h(string2, "text");
        Intrinsics.h(string3, "bgHue");
        this.text = string2;
        this.bgHue = string3;
    }

    public static /* synthetic */ Badge copy$default(Badge badge, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = badge.text;
        }
        if ((n8 &= 2) != 0) {
            string3 = badge.bgHue;
        }
        return badge.copy(string2, string3);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.bgHue;
    }

    public final Badge copy(String string2, String string3) {
        Intrinsics.h(string2, "text");
        Intrinsics.h(string3, "bgHue");
        Badge badge = new Badge(string2, string3);
        return badge;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Badge;
        if (!bl2) {
            return false;
        }
        object = (Badge)object;
        String string2 = this.text;
        String string3 = ((Badge)object).text;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.bgHue;
        object = ((Badge)object).bgHue;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getBgHue() {
        return this.bgHue;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int n8 = this.text.hashCode() * 31;
        int n9 = this.bgHue.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.text;
        String string3 = this.bgHue;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Badge(text=");
        stringBuilder.append(string2);
        stringBuilder.append(", bgHue=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.text;
        parcel.writeString(string2);
        string2 = this.bgHue;
        parcel.writeString(string2);
    }
}


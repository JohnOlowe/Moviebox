/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.download.UserPreferOption$a;
import kotlin.jvm.internal.Intrinsics;

public final class UserPreferOption
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String id;
    private final String name;

    static {
        UserPreferOption$a userPreferOption$a = new UserPreferOption$a();
        CREATOR = userPreferOption$a;
    }

    public UserPreferOption(String string2, String string3) {
        this.id = string2;
        this.name = string3;
    }

    public static /* synthetic */ UserPreferOption copy$default(UserPreferOption userPreferOption, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = userPreferOption.id;
        }
        if ((n8 &= 2) != 0) {
            string3 = userPreferOption.name;
        }
        return userPreferOption.copy(string2, string3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final UserPreferOption copy(String string2, String string3) {
        UserPreferOption userPreferOption = new UserPreferOption(string2, string3);
        return userPreferOption;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UserPreferOption;
        if (!bl2) {
            return false;
        }
        object = (UserPreferOption)object;
        String string2 = this.id;
        String string3 = ((UserPreferOption)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        object = ((UserPreferOption)object).name;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8;
        String string2 = this.id;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.name;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserPreferOption(id=");
        String string2 = this.id;
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        string2 = this.name;
        stringBuilder.append(string2);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.id;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
    }
}


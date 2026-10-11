/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberRights$a;
import kotlin.jvm.internal.Intrinsics;

public final class MemberRights
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String description;
    private final String icon;

    static {
        MemberRights$a memberRights$a = new MemberRights$a();
        CREATOR = memberRights$a;
    }

    public MemberRights(String string2, String string3) {
        Intrinsics.h(string2, "icon");
        Intrinsics.h(string3, "description");
        this.icon = string2;
        this.description = string3;
    }

    public static /* synthetic */ MemberRights copy$default(MemberRights memberRights, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = memberRights.icon;
        }
        if ((n8 &= 2) != 0) {
            string3 = memberRights.description;
        }
        return memberRights.copy(string2, string3);
    }

    public final String component1() {
        return this.icon;
    }

    public final String component2() {
        return this.description;
    }

    public final MemberRights copy(String string2, String string3) {
        Intrinsics.h(string2, "icon");
        Intrinsics.h(string3, "description");
        MemberRights memberRights = new MemberRights(string2, string3);
        return memberRights;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberRights;
        if (!bl2) {
            return false;
        }
        object = (MemberRights)object;
        String string2 = this.icon;
        String string3 = ((MemberRights)object).icon;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.description;
        object = ((MemberRights)object).description;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public int hashCode() {
        int n8 = this.icon.hashCode() * 31;
        int n9 = this.description.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.icon;
        String string3 = this.description;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberRights(icon=");
        stringBuilder.append(string2);
        stringBuilder.append(", description=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.icon;
        parcel.writeString(string2);
        string2 = this.description;
        parcel.writeString(string2);
    }
}


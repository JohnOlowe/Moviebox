/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.DisplayMeta$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DisplayMeta
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String layoutType;

    static {
        DisplayMeta$a displayMeta$a = new DisplayMeta$a();
        CREATOR = displayMeta$a;
    }

    public DisplayMeta() {
        this(null, 1, null);
    }

    public DisplayMeta(String string2) {
        Intrinsics.h(string2, "layoutType");
        this.layoutType = string2;
    }

    public /* synthetic */ DisplayMeta(String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = "";
        }
        this(string2);
    }

    public static /* synthetic */ DisplayMeta copy$default(DisplayMeta displayMeta, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = displayMeta.layoutType;
        }
        return displayMeta.copy(string2);
    }

    public final String component1() {
        return this.layoutType;
    }

    public final DisplayMeta copy(String string2) {
        Intrinsics.h(string2, "layoutType");
        DisplayMeta displayMeta = new DisplayMeta(string2);
        return displayMeta;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DisplayMeta;
        if (!bl2) {
            return false;
        }
        object = (DisplayMeta)object;
        String string2 = this.layoutType;
        object = ((DisplayMeta)object).layoutType;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getLayoutType() {
        return this.layoutType;
    }

    public int hashCode() {
        return this.layoutType.hashCode();
    }

    public final void setLayoutType(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.layoutType = string2;
    }

    public String toString() {
        String string2 = this.layoutType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DisplayMeta(layoutType=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.layoutType;
        parcel.writeString(string2);
    }
}


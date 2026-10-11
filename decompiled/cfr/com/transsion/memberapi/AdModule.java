/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.AdModule$a;
import kotlin.jvm.internal.Intrinsics;

public final class AdModule
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String adStyle;
    private final Boolean enable;

    static {
        AdModule$a adModule$a = new AdModule$a();
        CREATOR = adModule$a;
    }

    public AdModule(Boolean bl, String string2) {
        this.enable = bl;
        this.adStyle = string2;
    }

    public static /* synthetic */ AdModule copy$default(AdModule adModule, Boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = adModule.enable;
        }
        if ((n8 &= 2) != 0) {
            string2 = adModule.adStyle;
        }
        return adModule.copy(bl, string2);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.adStyle;
    }

    public final AdModule copy(Boolean bl, String string2) {
        AdModule adModule = new AdModule(bl, string2);
        return adModule;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AdModule;
        if (!bl2) {
            return false;
        }
        object = (AdModule)object;
        Object object2 = this.enable;
        Boolean bl3 = ((AdModule)object).enable;
        bl2 = Intrinsics.c(object2, bl3);
        if (!bl2) {
            return false;
        }
        object2 = this.adStyle;
        object = ((AdModule)object).adStyle;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getAdStyle() {
        return this.adStyle;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.enable;
        int n9 = 0;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        n8 *= 31;
        String string2 = this.adStyle;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        Boolean bl = this.enable;
        String string2 = this.adStyle;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdModule(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", adStyle=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.enable;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
        }
        parcel.writeInt(n8);
        object = this.adStyle;
        parcel.writeString((String)object);
    }
}


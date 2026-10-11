/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.OrModule$a;
import kotlin.jvm.internal.Intrinsics;

public final class OrModule
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Boolean enable;

    static {
        OrModule$a orModule$a = new OrModule$a();
        CREATOR = orModule$a;
    }

    public OrModule(Boolean bl) {
        this.enable = bl;
    }

    public static /* synthetic */ OrModule copy$default(OrModule orModule, Boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = orModule.enable;
        }
        return orModule.copy(bl);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final OrModule copy(Boolean bl) {
        OrModule orModule = new OrModule(bl);
        return orModule;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof OrModule;
        if (!bl2) {
            return false;
        }
        object = (OrModule)object;
        Boolean bl3 = this.enable;
        object = ((OrModule)object).enable;
        boolean bl4 = Intrinsics.c(bl3, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.enable;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        return n8;
    }

    public String toString() {
        Boolean bl = this.enable;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OrModule(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Boolean bl = this.enable;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = bl.booleanValue() ? 1 : 0;
        }
        parcel.writeInt(n8);
    }
}


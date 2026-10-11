/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.mcc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.mcc.LocalMcc$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LocalMcc
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String Country;
    private String CountryCode;
    private String Iso;
    private String Mcc;
    private int id;

    static {
        LocalMcc$a localMcc$a = new LocalMcc$a();
        CREATOR = localMcc$a;
    }

    public LocalMcc(int n8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "Country");
        Intrinsics.h(string3, "Mcc");
        Intrinsics.h(string4, "Iso");
        Intrinsics.h(string5, "CountryCode");
        this.id = n8;
        this.Country = string2;
        this.Mcc = string3;
        this.Iso = string4;
        this.CountryCode = string5;
    }

    public /* synthetic */ LocalMcc(int n8, String string2, String string3, String string4, String string5, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8, string2, string3, string4, string5);
    }

    public static /* synthetic */ LocalMcc copy$default(LocalMcc localMcc, int n8, String object, String string2, String object2, String string3, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = localMcc.id;
        }
        if ((n10 = n9 & 2) != 0) {
            object = localMcc.Country;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string2 = localMcc.Mcc;
        }
        String string4 = string2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = localMcc.Iso;
        }
        String string5 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            string3 = localMcc.CountryCode;
        }
        String string6 = string3;
        object = localMcc;
        object2 = object3;
        string3 = string4;
        object3 = string6;
        return localMcc.copy(n8, (String)object2, string4, string5, string6);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.Country;
    }

    public final String component3() {
        return this.Mcc;
    }

    public final String component4() {
        return this.Iso;
    }

    public final String component5() {
        return this.CountryCode;
    }

    public final LocalMcc copy(int n8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "Country");
        Intrinsics.h(string3, "Mcc");
        Intrinsics.h(string4, "Iso");
        Intrinsics.h(string5, "CountryCode");
        LocalMcc localMcc = new LocalMcc(n8, string2, string3, string4, string5);
        return localMcc;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof LocalMcc;
        if (n8 == 0) {
            return false;
        }
        object = (LocalMcc)object;
        n8 = this.id;
        int n9 = ((LocalMcc)object).id;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.Country;
        String string3 = ((LocalMcc)object).Country;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.Mcc;
        string3 = ((LocalMcc)object).Mcc;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.Iso;
        string3 = ((LocalMcc)object).Iso;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.CountryCode;
        object = ((LocalMcc)object).CountryCode;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getCountry() {
        return this.Country;
    }

    public final String getCountryCode() {
        return this.CountryCode;
    }

    public final int getId() {
        return this.id;
    }

    public final String getIso() {
        return this.Iso;
    }

    public final String getMcc() {
        return this.Mcc;
    }

    public int hashCode() {
        int n8 = this.id * 31;
        int n9 = this.Country.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.Mcc.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.Iso.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.CountryCode.hashCode();
        return n8 + n9;
    }

    public final void setCountry(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.Country = string2;
    }

    public final void setCountryCode(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.CountryCode = string2;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setIso(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.Iso = string2;
    }

    public final void setMcc(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.Mcc = string2;
    }

    public String toString() {
        int n8 = this.id;
        String string2 = this.Country;
        String string3 = this.Mcc;
        String string4 = this.Iso;
        String string5 = this.CountryCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocalMcc(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", Country=");
        stringBuilder.append(string2);
        stringBuilder.append(", Mcc=");
        stringBuilder.append(string3);
        stringBuilder.append(", Iso=");
        stringBuilder.append(string4);
        stringBuilder.append(", CountryCode=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.id;
        parcel.writeInt(n8);
        String string2 = this.Country;
        parcel.writeString(string2);
        string2 = this.Mcc;
        parcel.writeString(string2);
        string2 = this.Iso;
        parcel.writeString(string2);
        string2 = this.CountryCode;
        parcel.writeString(string2);
    }
}


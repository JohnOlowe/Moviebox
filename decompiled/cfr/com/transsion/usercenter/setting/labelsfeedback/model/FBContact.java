/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact$a;
import com.transsnet.loginapi.bean.Country;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FBContact
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Country country;
    private String phone;

    static {
        FBContact$a fBContact$a = new FBContact$a();
        CREATOR = fBContact$a;
    }

    public FBContact(Country country, String string2) {
        Intrinsics.h(string2, "phone");
        this.country = country;
        this.phone = string2;
    }

    public /* synthetic */ FBContact(Country country, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            string2 = "";
        }
        this(country, string2);
    }

    public static /* synthetic */ FBContact copy$default(FBContact fBContact, Country country, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            country = fBContact.country;
        }
        if ((n8 &= 2) != 0) {
            string2 = fBContact.phone;
        }
        return fBContact.copy(country, string2);
    }

    public final Country component1() {
        return this.country;
    }

    public final String component2() {
        return this.phone;
    }

    public final FBContact copy(Country country, String string2) {
        Intrinsics.h(string2, "phone");
        FBContact fBContact = new FBContact(country, string2);
        return fBContact;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FBContact;
        if (!bl2) {
            return false;
        }
        object = (FBContact)object;
        Object object2 = this.country;
        Country country = ((FBContact)object).country;
        bl2 = Intrinsics.c(object2, country);
        if (!bl2) {
            return false;
        }
        object2 = this.phone;
        object = ((FBContact)object).phone;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Country getCountry() {
        return this.country;
    }

    public final boolean getNeedCountry() {
        Object object = this.phone;
        int n8 = object.length();
        if (n8 > 0 && (object = this.country) == null) {
            n8 = 1;
        } else {
            n8 = 0;
            object = null;
        }
        return n8 != 0;
    }

    public final boolean getNeedPhone() {
        boolean bl;
        Object object = this.country;
        if (object != null && !(bl = (object = this.phone).length())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getWhole() {
        String string2;
        int n8;
        Object object = this.country;
        if (object != null && (n8 = (string2 = this.phone).length()) > 0) {
            string2 = ((Country)object).getCountry_s();
            object = ((Country)object).getCode();
            String string3 = this.phone;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" +");
            stringBuilder.append((String)object);
            stringBuilder.append(" ");
            stringBuilder.append(string3);
            return stringBuilder.toString();
        }
        return null;
    }

    public int hashCode() {
        int n8;
        Country country = this.country;
        if (country == null) {
            n8 = 0;
            country = null;
        } else {
            n8 = country.hashCode();
        }
        int n9 = this.phone.hashCode();
        return (n8 *= 31) + n9;
    }

    public final void setCountry(Country country) {
        this.country = country;
    }

    public final void setPhone(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.phone = string2;
    }

    public String toString() {
        Country country = this.country;
        String string2 = this.phone;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FBContact(country=");
        stringBuilder.append(country);
        stringBuilder.append(", phone=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.country;
        parcel.writeSerializable((Serializable)object);
        object = this.phone;
        parcel.writeString((String)object);
    }
}


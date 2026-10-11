/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.core.r;
import com.transsion.room.api.bean.RoomGeo$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomGeo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String address;
    private String city;
    private String countryCode;
    private double lat;
    private double lon;
    private String poi;
    private String province;

    static {
        RoomGeo$a roomGeo$a = new RoomGeo$a();
        CREATOR = roomGeo$a;
    }

    public RoomGeo(double d9, double d10, String string2, String string3, String string4, String string5, String string6) {
        this.lon = d9;
        this.lat = d10;
        this.countryCode = string2;
        this.province = string3;
        this.city = string4;
        this.address = string5;
        this.poi = string6;
    }

    public /* synthetic */ RoomGeo(double d9, double d10, String string2, String string3, String string4, String string5, String string6, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 4;
        String string7 = n9 != 0 ? null : string2;
        n9 = n8 & 8;
        String string8 = n9 != 0 ? null : string3;
        n9 = n8 & 0x10;
        String string9 = n9 != 0 ? null : string4;
        n9 = n8 & 0x20;
        String string10 = n9 != 0 ? null : string5;
        n9 = n8 & 0x40;
        String string11 = n9 != 0 ? null : string6;
        this(d9, d10, string7, string8, string9, string10, string11);
    }

    public static /* synthetic */ RoomGeo copy$default(RoomGeo roomGeo, double d9, double d10, String string2, String string3, String string4, String string5, String string6, int n8, Object object) {
        RoomGeo roomGeo2 = roomGeo;
        int n9 = n8 & 1;
        double d11 = n9 != 0 ? roomGeo.lon : d9;
        int n10 = n8 & 2;
        double d12 = n10 != 0 ? roomGeo2.lat : d10;
        int n11 = n8 & 4;
        String string7 = n11 != 0 ? roomGeo2.countryCode : string2;
        int n12 = n8 & 8;
        String string8 = n12 != 0 ? roomGeo2.province : string3;
        int n13 = n8 & 0x10;
        String string9 = n13 != 0 ? roomGeo2.city : string4;
        int n14 = n8 & 0x20;
        String string10 = n14 != 0 ? roomGeo2.address : string5;
        int n15 = n8 & 0x40;
        String string11 = n15 != 0 ? roomGeo2.poi : string6;
        d9 = d11;
        d10 = d12;
        string2 = string7;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        return roomGeo.copy(d11, d12, string7, string8, string9, string10, string11);
    }

    public final double component1() {
        return this.lon;
    }

    public final double component2() {
        return this.lat;
    }

    public final String component3() {
        return this.countryCode;
    }

    public final String component4() {
        return this.province;
    }

    public final String component5() {
        return this.city;
    }

    public final String component6() {
        return this.address;
    }

    public final String component7() {
        return this.poi;
    }

    public final RoomGeo copy(double d9, double d10, String string2, String string3, String string4, String string5, String string6) {
        RoomGeo roomGeo = new RoomGeo(d9, d10, string2, string3, string4, string5, string6);
        return roomGeo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RoomGeo;
        if (n8 == 0) {
            return false;
        }
        object = (RoomGeo)object;
        double d9 = this.lon;
        double d10 = ((RoomGeo)object).lon;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        d9 = this.lat;
        d10 = ((RoomGeo)object).lat;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        String string2 = this.countryCode;
        String string3 = ((RoomGeo)object).countryCode;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.province;
        string3 = ((RoomGeo)object).province;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.city;
        string3 = ((RoomGeo)object).city;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.address;
        string3 = ((RoomGeo)object).address;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.poi;
        object = ((RoomGeo)object).poi;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLon() {
        return this.lon;
    }

    public final String getPoi() {
        return this.poi;
    }

    public final String getProvince() {
        return this.province;
    }

    public int hashCode() {
        double d9 = this.lon;
        int n8 = r.a(d9) * 31;
        double d10 = this.lat;
        int n9 = r.a(d10);
        n8 = (n8 + n9) * 31;
        String string2 = this.countryCode;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string2 = this.province;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string2 = this.city;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string2 = this.address;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string2 = this.poi;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n8 + n10;
    }

    public final void setAddress(String string2) {
        this.address = string2;
    }

    public final void setCity(String string2) {
        this.city = string2;
    }

    public final void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public final void setLat(double d9) {
        this.lat = d9;
    }

    public final void setLon(double d9) {
        this.lon = d9;
    }

    public final void setPoi(String string2) {
        this.poi = string2;
    }

    public final void setProvince(String string2) {
        this.province = string2;
    }

    public String toString() {
        double d9 = this.lon;
        double d10 = this.lat;
        String string2 = this.countryCode;
        String string3 = this.province;
        String string4 = this.city;
        String string5 = this.address;
        String string6 = this.poi;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomGeo(lon=");
        stringBuilder.append(d9);
        stringBuilder.append(", lat=");
        stringBuilder.append(d10);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string2);
        stringBuilder.append(", province=");
        stringBuilder.append(string3);
        stringBuilder.append(", city=");
        stringBuilder.append(string4);
        stringBuilder.append(", address=");
        stringBuilder.append(string5);
        stringBuilder.append(", poi=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        double d9 = this.lon;
        parcel.writeDouble(d9);
        d9 = this.lat;
        parcel.writeDouble(d9);
        String string2 = this.countryCode;
        parcel.writeString(string2);
        string2 = this.province;
        parcel.writeString(string2);
        string2 = this.city;
        parcel.writeString(string2);
        string2 = this.address;
        parcel.writeString(string2);
        string2 = this.poi;
        parcel.writeString(string2);
    }
}


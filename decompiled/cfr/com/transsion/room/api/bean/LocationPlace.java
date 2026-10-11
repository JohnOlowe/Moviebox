/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api.bean;

import android.location.Address;
import in.a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LocationPlace
extends a
implements Serializable {
    private String address;
    private transient String countryCode;
    private transient String distance;
    private Double lat;
    private transient Address locationAddress;
    private Double lon;
    private String name;

    public LocationPlace() {
        this(null, null, null, null, 15, null);
    }

    public LocationPlace(String string2, String string3, Double d9, Double d10) {
        this.name = string2;
        this.address = string3;
        this.lat = d9;
        this.lon = d10;
    }

    public /* synthetic */ LocationPlace(String string2, String string3, Double d9, Double d10, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            d9 = null;
        }
        if ((n8 &= 8) != 0) {
            d10 = null;
        }
        this(string2, string3, d9, d10);
    }

    public static /* synthetic */ LocationPlace copy$default(LocationPlace locationPlace, String string2, String string3, Double d9, Double d10, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = locationPlace.name;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = locationPlace.address;
        }
        if ((n9 = n8 & 4) != 0) {
            d9 = locationPlace.lat;
        }
        if ((n8 &= 8) != 0) {
            d10 = locationPlace.lon;
        }
        return locationPlace.copy(string2, string3, d9, d10);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.address;
    }

    public final Double component3() {
        return this.lat;
    }

    public final Double component4() {
        return this.lon;
    }

    public final LocationPlace copy(String string2, String string3, Double d9, Double d10) {
        LocationPlace locationPlace = new LocationPlace(string2, string3, d9, d10);
        return locationPlace;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LocationPlace;
        if (!bl2) {
            return false;
        }
        object = (LocationPlace)object;
        Object object2 = this.name;
        Object object3 = ((LocationPlace)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.address;
        object3 = ((LocationPlace)object).address;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lat;
        object3 = ((LocationPlace)object).lat;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lon;
        object = ((LocationPlace)object).lon;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final Double getLat() {
        return this.lat;
    }

    public final Address getLocationAddress() {
        return this.locationAddress;
    }

    public final Double getLon() {
        return this.lon;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.name;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.address;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.lat;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.lon;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setAddress(String string2) {
        this.address = string2;
    }

    public final void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public final void setDistance(String string2) {
        this.distance = string2;
    }

    public final void setLat(Double d9) {
        this.lat = d9;
    }

    public final void setLocationAddress(Address address) {
        this.locationAddress = address;
    }

    public final void setLon(Double d9) {
        this.lon = d9;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public String toString() {
        String string2 = this.name;
        String string3 = this.address;
        Double d9 = this.lat;
        Double d10 = this.lon;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocationPlace(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", address=");
        stringBuilder.append(string3);
        stringBuilder.append(", lat=");
        stringBuilder.append(d9);
        stringBuilder.append(", lon=");
        stringBuilder.append(d10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}


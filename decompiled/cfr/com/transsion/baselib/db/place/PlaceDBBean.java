/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.place;

import androidx.compose.animation.core.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PlaceDBBean {
    private String address;
    private String distance;
    private double latitude;
    private double longitude;
    private String name;

    public PlaceDBBean() {
        this(0.0, 0.0, null, null, null, 31, null);
    }

    public PlaceDBBean(double d9, double d10, String string2, String string3, String string4) {
        this.latitude = d9;
        this.longitude = d10;
        this.name = string2;
        this.address = string3;
        this.distance = string4;
    }

    public /* synthetic */ PlaceDBBean(double d9, double d10, String string2, String object, String string3, int n8, DefaultConstructorMarker object2) {
        String string4;
        int n9 = n8 & 1;
        double d11 = -1.0;
        double d12 = n9 != 0 ? d11 : d9;
        int n10 = n8 & 2;
        if (n10 == 0) {
            d11 = d10;
        }
        n10 = n8 & 4;
        if (n10 != 0) {
            n9 = 0;
            object2 = null;
        } else {
            object2 = string2;
        }
        n10 = n8 & 8;
        Object object3 = n10 != 0 ? null : object;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        object = object2;
        string3 = object3;
        this(d12, d11, (String)object2, (String)object3, string4);
    }

    public static /* synthetic */ PlaceDBBean copy$default(PlaceDBBean placeDBBean, double d9, double d10, String string2, String string3, String string4, int n8, Object object) {
        PlaceDBBean placeDBBean2 = placeDBBean;
        int n9 = n8 & 1;
        double d11 = n9 != 0 ? placeDBBean.latitude : d9;
        int n10 = n8 & 2;
        double d12 = n10 != 0 ? placeDBBean2.longitude : d10;
        int n11 = n8 & 4;
        String string5 = n11 != 0 ? placeDBBean2.name : string2;
        int n12 = n8 & 8;
        String string6 = n12 != 0 ? placeDBBean2.address : string3;
        int n13 = n8 & 0x10;
        String string7 = n13 != 0 ? placeDBBean2.distance : string4;
        d9 = d11;
        d10 = d12;
        string2 = string5;
        string3 = string6;
        string4 = string7;
        return placeDBBean.copy(d11, d12, string5, string6, string7);
    }

    public final double component1() {
        return this.latitude;
    }

    public final double component2() {
        return this.longitude;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.address;
    }

    public final String component5() {
        return this.distance;
    }

    public final PlaceDBBean copy(double d9, double d10, String string2, String string3, String string4) {
        PlaceDBBean placeDBBean = new PlaceDBBean(d9, d10, string2, string3, string4);
        return placeDBBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PlaceDBBean;
        if (n8 == 0) {
            return false;
        }
        object = (PlaceDBBean)object;
        double d9 = this.latitude;
        double d10 = ((PlaceDBBean)object).latitude;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        d9 = this.longitude;
        d10 = ((PlaceDBBean)object).longitude;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        String string2 = this.name;
        String string3 = ((PlaceDBBean)object).name;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.address;
        string3 = ((PlaceDBBean)object).address;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.distance;
        object = ((PlaceDBBean)object).distance;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        double d9 = this.latitude;
        int n8 = r.a(d9) * 31;
        double d10 = this.longitude;
        int n9 = r.a(d10);
        n8 = (n8 + n9) * 31;
        String string2 = this.name;
        int n10 = 0;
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
        string2 = this.distance;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n8 + n10;
    }

    public final void setAddress(String string2) {
        this.address = string2;
    }

    public final void setDistance(String string2) {
        this.distance = string2;
    }

    public final void setLatitude(double d9) {
        this.latitude = d9;
    }

    public final void setLongitude(double d9) {
        this.longitude = d9;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public String toString() {
        double d9 = this.latitude;
        double d10 = this.longitude;
        String string2 = this.name;
        String string3 = this.address;
        String string4 = this.distance;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlaceDBBean(latitude=");
        stringBuilder.append(d9);
        stringBuilder.append(", longitude=");
        stringBuilder.append(d10);
        stringBuilder.append(", name=");
        stringBuilder.append(string2);
        stringBuilder.append(", address=");
        stringBuilder.append(string3);
        stringBuilder.append(", distance=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}


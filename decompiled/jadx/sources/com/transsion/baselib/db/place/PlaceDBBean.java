package com.transsion.baselib.db.place;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006%"}, d2 = {"Lcom/transsion/baselib/db/place/PlaceDBBean;", "", "latitude", "", "longitude", "name", "", "address", "distance", "<init>", "(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLatitude", "()D", "setLatitude", "(D)V", "getLongitude", "setLongitude", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getAddress", "setAddress", "getDistance", "setDistance", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PlaceDBBean {
    private String address;
    private String distance;
    private double latitude;
    private double longitude;
    private String name;

    public PlaceDBBean() {
        this(0.0d, 0.0d, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PlaceDBBean copy$default(PlaceDBBean placeDBBean, double d11, double d12, String str, String str2, String str3, int i11, Object obj) {
        double d13;
        double d14;
        String str4;
        String str5;
        String str6;
        PlaceDBBean placeDBBean2 = placeDBBean;
        if ((i11 & 1) != 0) {
            d13 = placeDBBean2.latitude;
        } else {
            d13 = d11;
        }
        if ((i11 & 2) != 0) {
            d14 = placeDBBean2.longitude;
        } else {
            d14 = d12;
        }
        if ((i11 & 4) != 0) {
            str4 = placeDBBean2.name;
        } else {
            str4 = str;
        }
        if ((i11 & 8) != 0) {
            str5 = placeDBBean2.address;
        } else {
            str5 = str2;
        }
        if ((i11 & 16) != 0) {
            str6 = placeDBBean2.distance;
        } else {
            str6 = str3;
        }
        return placeDBBean.copy(d13, d14, str4, str5, str6);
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

    public final PlaceDBBean copy(double d11, double d12, String str, String str2, String str3) {
        return new PlaceDBBean(d11, d12, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceDBBean)) {
            return false;
        }
        PlaceDBBean placeDBBean = (PlaceDBBean) obj;
        if (Double.compare(this.latitude, placeDBBean.latitude) == 0 && Double.compare(this.longitude, placeDBBean.longitude) == 0 && Intrinsics.c(this.name, placeDBBean.name) && Intrinsics.c(this.address, placeDBBean.address) && Intrinsics.c(this.distance, placeDBBean.distance)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int a11 = ((Double.doubleToLongBits(this.latitude) * 31) + Double.doubleToLongBits(this.longitude)) * 31;
        String str = this.name;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = (a11 + i11) * 31;
        String str2 = this.address;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str3 = this.distance;
        if (str3 != null) {
            i13 = str3.hashCode();
        }
        return i15 + i13;
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final void setDistance(String str) {
        this.distance = str;
    }

    public final void setLatitude(double d11) {
        this.latitude = d11;
    }

    public final void setLongitude(double d11) {
        this.longitude = d11;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public String toString() {
        double d11 = this.latitude;
        double d12 = this.longitude;
        String str = this.name;
        String str2 = this.address;
        String str3 = this.distance;
        return "PlaceDBBean(latitude=" + d11 + ", longitude=" + d12 + ", name=" + str + ", address=" + str2 + ", distance=" + str3 + ")";
    }

    public PlaceDBBean(double d11, double d12, String str, String str2, String str3) {
        this.latitude = d11;
        this.longitude = d12;
        this.name = str;
        this.address = str2;
        this.distance = str3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PlaceDBBean(double r6, double r8, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r5 = this;
            r14 = r13 & 1
            r0 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r14 == 0) goto L_0x0008
            r2 = r0
            goto L_0x0009
        L_0x0008:
            r2 = r6
        L_0x0009:
            r6 = r13 & 2
            if (r6 == 0) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r0 = r8
        L_0x000f:
            r6 = r13 & 4
            r7 = 0
            if (r6 == 0) goto L_0x0016
            r14 = r7
            goto L_0x0017
        L_0x0016:
            r14 = r10
        L_0x0017:
            r6 = r13 & 8
            if (r6 == 0) goto L_0x001d
            r4 = r7
            goto L_0x001e
        L_0x001d:
            r4 = r11
        L_0x001e:
            r6 = r13 & 16
            if (r6 == 0) goto L_0x0024
            r13 = r7
            goto L_0x0025
        L_0x0024:
            r13 = r12
        L_0x0025:
            r6 = r5
            r7 = r2
            r9 = r0
            r11 = r14
            r12 = r4
            r6.<init>(r7, r9, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.place.PlaceDBBean.<init>(double, double, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

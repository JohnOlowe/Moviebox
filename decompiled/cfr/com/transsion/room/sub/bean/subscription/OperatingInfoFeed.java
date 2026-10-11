/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.OperatingInfoFeed$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class OperatingInfoFeed
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int appointmentCnt;
    private String appointmentDate;
    private String tag;

    static {
        OperatingInfoFeed$a operatingInfoFeed$a = new OperatingInfoFeed$a();
        CREATOR = operatingInfoFeed$a;
    }

    public OperatingInfoFeed() {
        this(null, null, 0, 7, null);
    }

    public OperatingInfoFeed(String string2, String string3, int n8) {
        this.tag = string2;
        this.appointmentDate = string3;
        this.appointmentCnt = n8;
    }

    public /* synthetic */ OperatingInfoFeed(String string2, String string3, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(string2, string3, n8);
    }

    public static /* synthetic */ OperatingInfoFeed copy$default(OperatingInfoFeed operatingInfoFeed, String string2, String string3, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = operatingInfoFeed.tag;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = operatingInfoFeed.appointmentDate;
        }
        if ((n9 &= 4) != 0) {
            n8 = operatingInfoFeed.appointmentCnt;
        }
        return operatingInfoFeed.copy(string2, string3, n8);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.appointmentDate;
    }

    public final int component3() {
        return this.appointmentCnt;
    }

    public final OperatingInfoFeed copy(String string2, String string3, int n8) {
        OperatingInfoFeed operatingInfoFeed = new OperatingInfoFeed(string2, string3, n8);
        return operatingInfoFeed;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof OperatingInfoFeed;
        if (n8 == 0) {
            return false;
        }
        object = (OperatingInfoFeed)object;
        String string2 = this.tag;
        String string3 = ((OperatingInfoFeed)object).tag;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.appointmentDate;
        string3 = ((OperatingInfoFeed)object).appointmentDate;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.appointmentCnt;
        int n9 = ((OperatingInfoFeed)object).appointmentCnt;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getAppointmentCnt() {
        return this.appointmentCnt;
    }

    public final String getAppointmentDate() {
        return this.appointmentDate;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int n8;
        String string2 = this.tag;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.appointmentDate;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.appointmentCnt;
        return n8 + n9;
    }

    public final void setAppointmentCnt(int n8) {
        this.appointmentCnt = n8;
    }

    public final void setAppointmentDate(String string2) {
        this.appointmentDate = string2;
    }

    public final void setTag(String string2) {
        this.tag = string2;
    }

    public String toString() {
        String string2 = this.tag;
        String string3 = this.appointmentDate;
        int n8 = this.appointmentCnt;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OperatingInfoFeed(tag=");
        stringBuilder.append(string2);
        stringBuilder.append(", appointmentDate=");
        stringBuilder.append(string3);
        stringBuilder.append(", appointmentCnt=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.tag;
        parcel.writeString(string2);
        string2 = this.appointmentDate;
        parcel.writeString(string2);
        n8 = this.appointmentCnt;
        parcel.writeInt(n8);
    }
}


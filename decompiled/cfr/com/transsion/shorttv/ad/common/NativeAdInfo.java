/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.ad.common.NativeAdInfo$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NativeAdInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String callActionTitle;
    private String description;
    private String title;

    static {
        NativeAdInfo$a nativeAdInfo$a = new NativeAdInfo$a();
        CREATOR = nativeAdInfo$a;
    }

    public NativeAdInfo() {
        this(null, null, null, 7, null);
    }

    public NativeAdInfo(String string2, String string3, String string4) {
        this.title = string2;
        this.description = string3;
        this.callActionTitle = string4;
    }

    public /* synthetic */ NativeAdInfo(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            string4 = null;
        }
        this(string2, string3, string4);
    }

    public static /* synthetic */ NativeAdInfo copy$default(NativeAdInfo nativeAdInfo, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = nativeAdInfo.title;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = nativeAdInfo.description;
        }
        if ((n8 &= 4) != 0) {
            string4 = nativeAdInfo.callActionTitle;
        }
        return nativeAdInfo.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.callActionTitle;
    }

    public final NativeAdInfo copy(String string2, String string3, String string4) {
        NativeAdInfo nativeAdInfo = new NativeAdInfo(string2, string3, string4);
        return nativeAdInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof NativeAdInfo;
        if (!bl2) {
            return false;
        }
        object = (NativeAdInfo)object;
        String string2 = this.title;
        String string3 = ((NativeAdInfo)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.description;
        string3 = ((NativeAdInfo)object).description;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.callActionTitle;
        object = ((NativeAdInfo)object).callActionTitle;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCallActionTitle() {
        return this.callActionTitle;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.description;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.callActionTitle;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setCallActionTitle(String string2) {
        this.callActionTitle = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.description;
        String string4 = this.callActionTitle;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NativeAdInfo(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", description=");
        stringBuilder.append(string3);
        stringBuilder.append(", callActionTitle=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.title;
        parcel.writeString(string2);
        string2 = this.description;
        parcel.writeString(string2);
        string2 = this.callActionTitle;
        parcel.writeString(string2);
    }
}


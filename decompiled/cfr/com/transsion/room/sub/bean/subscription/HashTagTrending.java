/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.HashTagTrending$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String referId;
    private String tag;
    private String tagType;
    private String title;

    static {
        HashTagTrending$a hashTagTrending$a = new HashTagTrending$a();
        CREATOR = hashTagTrending$a;
    }

    public HashTagTrending() {
        this(null, null, null, null, 15, null);
    }

    public HashTagTrending(String string2, String string3, String string4, String string5) {
        this.tag = string2;
        this.title = string3;
        this.tagType = string4;
        this.referId = string5;
    }

    public /* synthetic */ HashTagTrending(String string2, String string3, String string4, String string5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = null;
        }
        if ((n8 &= 8) != 0) {
            string5 = null;
        }
        this(string2, string3, string4, string5);
    }

    public static /* synthetic */ HashTagTrending copy$default(HashTagTrending hashTagTrending, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = hashTagTrending.tag;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = hashTagTrending.title;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = hashTagTrending.tagType;
        }
        if ((n8 &= 8) != 0) {
            string5 = hashTagTrending.referId;
        }
        return hashTagTrending.copy(string2, string3, string4, string5);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.tagType;
    }

    public final String component4() {
        return this.referId;
    }

    public final HashTagTrending copy(String string2, String string3, String string4, String string5) {
        HashTagTrending hashTagTrending = new HashTagTrending(string2, string3, string4, string5);
        return hashTagTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HashTagTrending;
        if (!bl2) {
            return false;
        }
        object = (HashTagTrending)object;
        String string2 = this.tag;
        String string3 = ((HashTagTrending)object).tag;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((HashTagTrending)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.tagType;
        string3 = ((HashTagTrending)object).tagType;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.referId;
        object = ((HashTagTrending)object).referId;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getReferId() {
        return this.referId;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.tag;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.title;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.tagType;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.referId;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setReferId(String string2) {
        this.referId = string2;
    }

    public final void setTag(String string2) {
        this.tag = string2;
    }

    public final void setTagType(String string2) {
        this.tagType = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.tag;
        String string3 = this.title;
        String string4 = this.tagType;
        String string5 = this.referId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HashTagTrending(tag=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", tagType=");
        stringBuilder.append(string4);
        stringBuilder.append(", referId=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.tag;
        parcel.writeString(string2);
        string2 = this.title;
        parcel.writeString(string2);
        string2 = this.tagType;
        parcel.writeString(string2);
        string2 = this.referId;
        parcel.writeString(string2);
    }
}


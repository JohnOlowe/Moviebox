/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoHasTag$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoHasTag
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String referId;
    private String tag;
    private String tagType;
    private String title;

    static {
        ShorttvModel$UGCVideoHasTag$a shorttvModel$UGCVideoHasTag$a = new ShorttvModel$UGCVideoHasTag$a();
        CREATOR = shorttvModel$UGCVideoHasTag$a;
    }

    public ShorttvModel$UGCVideoHasTag() {
        this(null, null, null, null, 15, null);
    }

    public ShorttvModel$UGCVideoHasTag(String string2, String string3, String string4, String string5) {
        this.tag = string2;
        this.title = string3;
        this.tagType = string4;
        this.referId = string5;
    }

    public /* synthetic */ ShorttvModel$UGCVideoHasTag(String string2, String string3, String string4, String string5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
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

    public static /* synthetic */ ShorttvModel$UGCVideoHasTag copy$default(ShorttvModel$UGCVideoHasTag shorttvModel$UGCVideoHasTag, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shorttvModel$UGCVideoHasTag.tag;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = shorttvModel$UGCVideoHasTag.title;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = shorttvModel$UGCVideoHasTag.tagType;
        }
        if ((n8 &= 8) != 0) {
            string5 = shorttvModel$UGCVideoHasTag.referId;
        }
        return shorttvModel$UGCVideoHasTag.copy(string2, string3, string4, string5);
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

    public final ShorttvModel$UGCVideoHasTag copy(String string2, String string3, String string4, String string5) {
        ShorttvModel$UGCVideoHasTag shorttvModel$UGCVideoHasTag = new ShorttvModel$UGCVideoHasTag(string2, string3, string4, string5);
        return shorttvModel$UGCVideoHasTag;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$UGCVideoHasTag;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$UGCVideoHasTag)object;
        String string2 = this.tag;
        String string3 = ((ShorttvModel$UGCVideoHasTag)object).tag;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((ShorttvModel$UGCVideoHasTag)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.tagType;
        string3 = ((ShorttvModel$UGCVideoHasTag)object).tagType;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.referId;
        object = ((ShorttvModel$UGCVideoHasTag)object).referId;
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
        stringBuilder.append("UGCVideoHasTag(tag=");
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


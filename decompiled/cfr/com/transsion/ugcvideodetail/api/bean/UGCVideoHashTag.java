/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoHashTag
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String deepLink;
    private String referId;
    private String tag;
    private String tagType;
    private String title;

    static {
        UGCVideoHashTag$a uGCVideoHashTag$a = new UGCVideoHashTag$a();
        CREATOR = uGCVideoHashTag$a;
    }

    public UGCVideoHashTag() {
        this(null, null, null, null, null, 31, null);
    }

    public UGCVideoHashTag(String string2, String string3, String string4, String string5, String string6) {
        this.tag = string2;
        this.title = string3;
        this.tagType = string4;
        this.referId = string5;
        this.deepLink = string6;
    }

    public /* synthetic */ UGCVideoHashTag(String object, String object2, String string2, String string3, String string4, int n8, DefaultConstructorMarker object3) {
        String string5;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n10 = n8 & 2;
        Object object4 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string6 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string7 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        object = this;
        object2 = object3;
        string2 = object4;
        string3 = string6;
        string4 = string7;
        this((String)object3, (String)object4, string6, string7, string5);
    }

    public static /* synthetic */ UGCVideoHashTag copy$default(UGCVideoHashTag uGCVideoHashTag, String string2, String object, String string3, String object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCVideoHashTag.tag;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCVideoHashTag.title;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = uGCVideoHashTag.tagType;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = uGCVideoHashTag.referId;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = uGCVideoHashTag.deepLink;
        }
        String string7 = string4;
        object = uGCVideoHashTag;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string7;
        return uGCVideoHashTag.copy(string2, (String)object2, string5, string6, string7);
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

    public final String component5() {
        return this.deepLink;
    }

    public final UGCVideoHashTag copy(String string2, String string3, String string4, String string5, String string6) {
        UGCVideoHashTag uGCVideoHashTag = new UGCVideoHashTag(string2, string3, string4, string5, string6);
        return uGCVideoHashTag;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoHashTag;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoHashTag)object;
        String string2 = this.tag;
        String string3 = ((UGCVideoHashTag)object).tag;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((UGCVideoHashTag)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.tagType;
        string3 = ((UGCVideoHashTag)object).tagType;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.referId;
        string3 = ((UGCVideoHashTag)object).referId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.deepLink;
        object = ((UGCVideoHashTag)object).deepLink;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDeepLink() {
        return this.deepLink;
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
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.deepLink;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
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
        String string6 = this.deepLink;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoHashTag(tag=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", tagType=");
        stringBuilder.append(string4);
        stringBuilder.append(", referId=");
        stringBuilder.append(string5);
        stringBuilder.append(", deepLink=");
        stringBuilder.append(string6);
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
        string2 = this.deepLink;
        parcel.writeString(string2);
    }
}


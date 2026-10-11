/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.Tag$a;
import kotlin.jvm.internal.Intrinsics;

public final class Tag
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String category;
    private String categoryID;
    private String isHot;
    private String name;
    private String tagID;

    static {
        Tag$a tag$a = new Tag$a();
        CREATOR = tag$a;
    }

    public Tag(String string2, String string3, String string4, String string5, String string6) {
        this.tagID = string2;
        this.name = string3;
        this.category = string4;
        this.isHot = string5;
        this.categoryID = string6;
    }

    public static /* synthetic */ Tag copy$default(Tag tag, String string2, String object, String string3, String object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = tag.tagID;
        }
        if ((n9 = n8 & 2) != 0) {
            object = tag.name;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = tag.category;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = tag.isHot;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = tag.categoryID;
        }
        String string7 = string4;
        object = tag;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string7;
        return tag.copy(string2, (String)object2, string5, string6, string7);
    }

    public final String component1() {
        return this.tagID;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.category;
    }

    public final String component4() {
        return this.isHot;
    }

    public final String component5() {
        return this.categoryID;
    }

    public final Tag copy(String string2, String string3, String string4, String string5, String string6) {
        Tag tag = new Tag(string2, string3, string4, string5, string6);
        return tag;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Tag;
        if (!bl2) {
            return false;
        }
        object = (Tag)object;
        String string2 = this.tagID;
        String string3 = ((Tag)object).tagID;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        string3 = ((Tag)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.category;
        string3 = ((Tag)object).category;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.isHot;
        string3 = ((Tag)object).isHot;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.categoryID;
        object = ((Tag)object).categoryID;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCategoryID() {
        return this.categoryID;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTagID() {
        return this.tagID;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.tagID;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.name;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.category;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.isHot;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.categoryID;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final String isHot() {
        return this.isHot;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setCategoryID(String string2) {
        this.categoryID = string2;
    }

    public final void setHot(String string2) {
        this.isHot = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setTagID(String string2) {
        this.tagID = string2;
    }

    public String toString() {
        String string2 = this.tagID;
        String string3 = this.name;
        String string4 = this.category;
        String string5 = this.isHot;
        String string6 = this.categoryID;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Tag(tagID=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", category=");
        stringBuilder.append(string4);
        stringBuilder.append(", isHot=");
        stringBuilder.append(string5);
        stringBuilder.append(", categoryID=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.tagID;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
        string2 = this.category;
        parcel.writeString(string2);
        string2 = this.isHot;
        parcel.writeString(string2);
        string2 = this.categoryID;
        parcel.writeString(string2);
    }
}


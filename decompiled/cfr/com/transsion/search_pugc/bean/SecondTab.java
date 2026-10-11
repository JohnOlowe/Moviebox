/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SecondTab$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SecondTab
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String tagType;
    private final String tagValue;

    static {
        SecondTab$a secondTab$a = new SecondTab$a();
        CREATOR = secondTab$a;
    }

    public SecondTab() {
        this(null, null, 3, null);
    }

    public SecondTab(String string2, String string3) {
        Intrinsics.h(string2, "tagType");
        Intrinsics.h(string3, "tagValue");
        this.tagType = string2;
        this.tagValue = string3;
    }

    public /* synthetic */ SecondTab(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n8 &= 2) != 0) {
            string3 = string4;
        }
        this(string2, string3);
    }

    public static /* synthetic */ SecondTab copy$default(SecondTab secondTab, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = secondTab.tagType;
        }
        if ((n8 &= 2) != 0) {
            string3 = secondTab.tagValue;
        }
        return secondTab.copy(string2, string3);
    }

    public final String component1() {
        return this.tagType;
    }

    public final String component2() {
        return this.tagValue;
    }

    public final SecondTab copy(String string2, String string3) {
        Intrinsics.h(string2, "tagType");
        Intrinsics.h(string3, "tagValue");
        SecondTab secondTab = new SecondTab(string2, string3);
        return secondTab;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SecondTab;
        if (!bl2) {
            return false;
        }
        object = (SecondTab)object;
        String string2 = this.tagType;
        String string3 = ((SecondTab)object).tagType;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.tagValue;
        object = ((SecondTab)object).tagValue;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final String getTagValue() {
        return this.tagValue;
    }

    public int hashCode() {
        int n8 = this.tagType.hashCode() * 31;
        int n9 = this.tagValue.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.tagType;
        String string3 = this.tagValue;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SecondTab(tagType=");
        stringBuilder.append(string2);
        stringBuilder.append(", tagValue=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.tagType;
        parcel.writeString(string2);
        string2 = this.tagValue;
        parcel.writeString(string2);
    }
}


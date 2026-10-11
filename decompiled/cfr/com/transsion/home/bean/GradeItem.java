/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.GradeItem$a;
import kotlin.jvm.internal.Intrinsics;

public final class GradeItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String grade;
    private String name;
    private String shortName;

    static {
        GradeItem$a gradeItem$a = new GradeItem$a();
        CREATOR = gradeItem$a;
        $stable = 8;
    }

    public GradeItem(String string2, String string3, String string4) {
        this.name = string2;
        this.grade = string3;
        this.shortName = string4;
    }

    public static /* synthetic */ GradeItem copy$default(GradeItem gradeItem, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = gradeItem.name;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = gradeItem.grade;
        }
        if ((n8 &= 4) != 0) {
            string4 = gradeItem.shortName;
        }
        return gradeItem.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.grade;
    }

    public final String component3() {
        return this.shortName;
    }

    public final GradeItem copy(String string2, String string3, String string4) {
        GradeItem gradeItem = new GradeItem(string2, string3, string4);
        return gradeItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GradeItem;
        if (!bl2) {
            return false;
        }
        object = (GradeItem)object;
        String string2 = this.name;
        String string3 = ((GradeItem)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.grade;
        string3 = ((GradeItem)object).grade;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.shortName;
        object = ((GradeItem)object).shortName;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getGrade() {
        return this.grade;
    }

    public final String getName() {
        return this.name;
    }

    public final String getShortName() {
        return this.shortName;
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
        String string3 = this.grade;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.shortName;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setGrade(String string2) {
        this.grade = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setShortName(String string2) {
        this.shortName = string2;
    }

    public String toString() {
        String string2 = this.name;
        String string3 = this.grade;
        String string4 = this.shortName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GradeItem(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", grade=");
        stringBuilder.append(string3);
        stringBuilder.append(", shortName=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.name;
        parcel.writeString(string2);
        string2 = this.grade;
        parcel.writeString(string2);
        string2 = this.shortName;
        parcel.writeString(string2);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.ugc.UGCFilterGrade$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterGrade
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String descName;
    private String grade;

    static {
        UGCFilterGrade$a uGCFilterGrade$a = new UGCFilterGrade$a();
        CREATOR = uGCFilterGrade$a;
        $stable = 8;
    }

    public UGCFilterGrade() {
        this(null, null, 3, null);
    }

    public UGCFilterGrade(String string2, String string3) {
        this.grade = string2;
        this.descName = string3;
    }

    public /* synthetic */ UGCFilterGrade(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        this(string2, string3);
    }

    public static /* synthetic */ UGCFilterGrade copy$default(UGCFilterGrade uGCFilterGrade, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCFilterGrade.grade;
        }
        if ((n8 &= 2) != 0) {
            string3 = uGCFilterGrade.descName;
        }
        return uGCFilterGrade.copy(string2, string3);
    }

    public final String component1() {
        return this.grade;
    }

    public final String component2() {
        return this.descName;
    }

    public final UGCFilterGrade copy(String string2, String string3) {
        UGCFilterGrade uGCFilterGrade = new UGCFilterGrade(string2, string3);
        return uGCFilterGrade;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCFilterGrade;
        if (!bl2) {
            return false;
        }
        object = (UGCFilterGrade)object;
        String string2 = this.grade;
        String string3 = ((UGCFilterGrade)object).grade;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.descName;
        object = ((UGCFilterGrade)object).descName;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDescName() {
        return this.descName;
    }

    public final String getGrade() {
        return this.grade;
    }

    public int hashCode() {
        int n8;
        String string2 = this.grade;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.descName;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setDescName(String string2) {
        this.descName = string2;
    }

    public final void setGrade(String string2) {
        this.grade = string2;
    }

    public String toString() {
        String string2 = this.grade;
        String string3 = this.descName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCFilterGrade(grade=");
        stringBuilder.append(string2);
        stringBuilder.append(", descName=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.grade;
        parcel.writeString(string2);
        string2 = this.descName;
        parcel.writeString(string2);
    }
}


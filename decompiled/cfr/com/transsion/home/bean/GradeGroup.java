/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.GradeGroup$a;
import com.transsion.home.bean.GradeItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class GradeGroup
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List grades;
    private String title;

    static {
        GradeGroup$a gradeGroup$a = new GradeGroup$a();
        CREATOR = gradeGroup$a;
        $stable = 8;
    }

    public GradeGroup(String string2, List list2) {
        this.title = string2;
        this.grades = list2;
    }

    public static /* synthetic */ GradeGroup copy$default(GradeGroup gradeGroup, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = gradeGroup.title;
        }
        if ((n8 &= 2) != 0) {
            list2 = gradeGroup.grades;
        }
        return gradeGroup.copy(string2, list2);
    }

    public final String component1() {
        return this.title;
    }

    public final List component2() {
        return this.grades;
    }

    public final GradeGroup copy(String string2, List list2) {
        GradeGroup gradeGroup = new GradeGroup(string2, list2);
        return gradeGroup;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GradeGroup;
        if (!bl2) {
            return false;
        }
        object = (GradeGroup)object;
        Object object2 = this.title;
        String string2 = ((GradeGroup)object).title;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.grades;
        object = ((GradeGroup)object).grades;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getGrades() {
        return this.grades;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        String string2 = this.title;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.grades;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public final void setGrades(List list2) {
        this.grades = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        List list2 = this.grades;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GradeGroup(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", grades=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.grades;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                GradeItem gradeItem = (GradeItem)iterator.next();
                if (gradeItem == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n9);
                gradeItem.writeToParcel(parcel, n8);
            }
        }
    }
}


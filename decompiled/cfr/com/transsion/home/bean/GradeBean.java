/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.GradeBean$a;
import com.transsion.home.bean.GradeGroup;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class GradeBean
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List levels;

    static {
        GradeBean$a gradeBean$a = new GradeBean$a();
        CREATOR = gradeBean$a;
        $stable = 8;
    }

    public GradeBean(List list2) {
        this.levels = list2;
    }

    public static /* synthetic */ GradeBean copy$default(GradeBean gradeBean, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = gradeBean.levels;
        }
        return gradeBean.copy(list2);
    }

    public final List component1() {
        return this.levels;
    }

    public final GradeBean copy(List list2) {
        GradeBean gradeBean = new GradeBean(list2);
        return gradeBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GradeBean;
        if (!bl2) {
            return false;
        }
        object = (GradeBean)object;
        List list2 = this.levels;
        object = ((GradeBean)object).levels;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getLevels() {
        return this.levels;
    }

    public int hashCode() {
        int n8;
        List list2 = this.levels;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public final void setLevels(List list2) {
        this.levels = list2;
    }

    public String toString() {
        List list2 = this.levels;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GradeBean(levels=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.levels;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                GradeGroup gradeGroup = (GradeGroup)object.next();
                gradeGroup.writeToParcel(parcel, n8);
            }
        }
    }
}


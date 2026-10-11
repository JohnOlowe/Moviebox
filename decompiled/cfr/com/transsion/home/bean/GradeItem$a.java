/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.GradeItem;
import kotlin.jvm.internal.Intrinsics;

public final class GradeItem$a
implements Parcelable.Creator {
    public final GradeItem a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        GradeItem gradeItem = new GradeItem(string2, string3, (String)object);
        return gradeItem;
    }

    public final GradeItem[] b(int n8) {
        return new GradeItem[n8];
    }
}


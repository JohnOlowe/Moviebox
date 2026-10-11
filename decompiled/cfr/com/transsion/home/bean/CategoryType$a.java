/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.CategoryType;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryType$a
implements Parcelable.Creator {
    public final CategoryType a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        CategoryType categoryType = new CategoryType(string2, (String)object);
        return categoryType;
    }

    public final CategoryType[] b(int n8) {
        return new CategoryType[n8];
    }
}


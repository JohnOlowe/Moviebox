/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryItemBean$a
implements Parcelable.Creator {
    public final CategoryItemBean a(Parcel object) {
        Integer n8;
        Intrinsics.h(object, "parcel");
        int n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            n8 = n9;
        }
        String string2 = ((Parcel)object).readString();
        object = (Subject)((Parcel)object).readSerializable();
        CategoryItemBean categoryItemBean = new CategoryItemBean(n8, string2, (Subject)object);
        return categoryItemBean;
    }

    public final CategoryItemBean[] b(int n8) {
        return new CategoryItemBean[n8];
    }
}


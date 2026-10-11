/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.CategoryBean;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryBean$a
implements Parcelable.Creator {
    public final CategoryBean a(Parcel object) {
        CategoryBean categoryBean;
        Serializable serializable;
        Serializable serializable2;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            serializable2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            serializable = new ArrayList(n8);
            categoryBean = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                ClassLoader classLoader = CategoryBean.class.getClassLoader();
                classLoader = ((Parcel)object).readParcelable(classLoader);
                ((ArrayList)serializable).add(classLoader);
            }
            serializable2 = serializable;
        }
        serializable = (Pager)((Parcel)object).readSerializable();
        object = ((Parcel)object).readString();
        categoryBean = new CategoryBean(string2, (List)((Object)serializable2), (Pager)serializable, (String)object);
        return categoryBean;
    }

    public final CategoryBean[] b(int n8) {
        return new CategoryBean[n8];
    }
}


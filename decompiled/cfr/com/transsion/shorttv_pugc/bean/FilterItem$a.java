/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.FilterItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class FilterItem$a
implements Parcelable.Creator {
    public final FilterItem a(Parcel parcel) {
        FilterItem filterItem;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        Object object = parcel.readSerializable();
        Serializable serializable = object;
        serializable = (Cover)object;
        int n8 = parcel.readInt();
        boolean bl = true;
        float f9 = Float.MIN_VALUE;
        boolean bl2 = n8 != 0 ? bl : false;
        int n9 = parcel.readInt();
        if (n9 == 0) {
            bl = false;
            f9 = 0.0f;
        }
        object = filterItem;
        filterItem = new FilterItem(string2, string3, (Cover)serializable, bl2, bl);
        return filterItem;
    }

    public final FilterItem[] b(int n8) {
        return new FilterItem[n8];
    }
}


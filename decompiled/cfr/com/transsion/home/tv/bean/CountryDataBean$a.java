/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.CountryDataBean;
import com.transsion.home.tv.bean.CountryItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class CountryDataBean$a
implements Parcelable.Creator {
    public final CountryDataBean a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList arrayList = null;
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = CountryItem.CREATOR.createFromParcel((Parcel)object);
        }
        object2 = (CountryItem)object2;
        int n10 = ((Parcel)object).readInt();
        if (n10 != 0) {
            n9 = ((Parcel)object).readInt();
            ArrayList arrayList2 = new ArrayList(n9);
            for (int i8 = 0; i8 != n9; ++i8) {
                Object t8 = CountryItem.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(t8);
            }
            arrayList = arrayList2;
        }
        object = new CountryDataBean((CountryItem)object2, arrayList);
        return object;
    }

    public final CountryDataBean[] b(int n8) {
        return new CountryDataBean[n8];
    }
}


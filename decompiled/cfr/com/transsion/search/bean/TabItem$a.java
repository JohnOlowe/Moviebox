/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.TabItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class TabItem$a
implements Parcelable.Creator {
    public final TabItem a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = TabItem.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        object = new TabItem(string2, string3, arrayList);
        return object;
    }

    public final TabItem[] b(int n8) {
        return new TabItem[n8];
    }
}


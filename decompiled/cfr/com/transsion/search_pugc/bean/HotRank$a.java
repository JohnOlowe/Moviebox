/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotRank;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class HotRank$a
implements Parcelable.Creator {
    public final HotRank a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        ArrayList<Serializable> arrayList = new ArrayList<Serializable>(n8);
        for (int i8 = 0; i8 != n8; ++i8) {
            Serializable serializable = ((Parcel)object).readSerializable();
            arrayList.add(serializable);
        }
        object = new HotRank(string2, string3, arrayList);
        return object;
    }

    public final HotRank[] b(int n8) {
        return new HotRank[n8];
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.bean.VerticalRank;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class VerticalRank$a
implements Parcelable.Creator {
    public final VerticalRank a(Parcel object) {
        VerticalRank verticalRank;
        Serializable serializable;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        Serializable serializable2 = serializable = ((Parcel)object).readSerializable();
        serializable2 = (Cover)serializable;
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            object = n9;
        }
        serializable = verticalRank;
        verticalRank = new VerticalRank(string2, string3, string4, (Cover)serializable2, (Integer)object);
        return verticalRank;
    }

    public final VerticalRank[] b(int n8) {
        return new VerticalRank[n8];
    }
}


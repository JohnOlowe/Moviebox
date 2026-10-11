/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.bean.VerticalRank;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SuggestEntity$a
implements Parcelable.Creator {
    public final SuggestEntity a(Parcel object) {
        SuggestEntity suggestEntity;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        Serializable serializable = null;
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object3 = object2 = Integer.valueOf(n8);
        }
        Object object4 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object2 = VerticalRank.CREATOR;
            serializable = object2.createFromParcel((Parcel)object);
        }
        Object object5 = serializable;
        object5 = serializable;
        Object object6 = object2 = ((Parcel)object).readSerializable();
        object6 = (Subject)object2;
        object = (Staff)((Parcel)object).readSerializable();
        object2 = suggestEntity;
        serializable = object3;
        object3 = object4;
        object4 = object5;
        object5 = object6;
        object6 = object;
        suggestEntity = new SuggestEntity((Integer)serializable, (String)object3, (VerticalRank)object4, (Subject)object5, (Staff)object);
        return suggestEntity;
    }

    public final SuggestEntity[] b(int n8) {
        return new SuggestEntity[n8];
    }
}


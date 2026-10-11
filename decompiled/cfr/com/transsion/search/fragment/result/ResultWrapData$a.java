/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.result.ResultType;
import com.transsion.search.fragment.result.ResultWrapData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ResultWrapData$a
implements Parcelable.Creator {
    public final ResultWrapData a(Parcel parcel) {
        ResultWrapData resultWrapData;
        Intrinsics.h(parcel, "parcel");
        ResultType resultType = ResultType.valueOf(parcel.readString());
        Object object = parcel.readSerializable();
        Serializable serializable = object;
        serializable = (Subject)object;
        object = parcel.readSerializable();
        Serializable serializable2 = object;
        serializable2 = (Staff)object;
        object = parcel.readSerializable();
        Serializable serializable3 = object;
        serializable3 = (Group)object;
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object = null;
        } else {
            object = VerticalRank.CREATOR.createFromParcel(parcel);
        }
        Serializable serializable4 = object;
        serializable4 = (VerticalRank)object;
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        object = resultWrapData;
        resultWrapData = new ResultWrapData(resultType, (Subject)serializable, (Staff)serializable2, (Group)serializable3, (VerticalRank)serializable4, string2, string3);
        return resultWrapData;
    }

    public final ResultWrapData[] b(int n8) {
        return new ResultWrapData[n8];
    }
}


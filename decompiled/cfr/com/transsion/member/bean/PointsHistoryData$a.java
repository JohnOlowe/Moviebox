/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.member.bean.Pager;
import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.bean.PointsHistoryItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PointsHistoryData$a
implements Parcelable.Creator {
    public final PointsHistoryData a(Parcel object) {
        PointsHistoryData pointsHistoryData;
        Serializable serializable;
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            serializable = new ArrayList(n8);
            pointsHistoryData = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = PointsHistoryItem.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)serializable).add(t8);
            }
            object2 = serializable;
        }
        serializable = (Pager)((Parcel)object).readSerializable();
        object = ((Parcel)object).readString();
        pointsHistoryData = new PointsHistoryData((List)object2, (Pager)serializable, (String)object);
        return pointsHistoryData;
    }

    public final PointsHistoryData[] b(int n8) {
        return new PointsHistoryData[n8];
    }
}


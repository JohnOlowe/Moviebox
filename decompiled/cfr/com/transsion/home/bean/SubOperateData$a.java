/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SubOperateData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SubOperateData$a
implements Parcelable.Creator {
    public final SubOperateData a(Parcel object) {
        SubOperateData subOperateData;
        String string2;
        Object object2;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            string2 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                subOperateData = OperateItem.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(subOperateData);
            }
            object3 = object2;
        }
        object2 = ((Parcel)object).readString();
        string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        subOperateData = new SubOperateData((List)object3, (String)object2, string2, (String)object);
        return subOperateData;
    }

    public final SubOperateData[] b(int n8) {
        return new SubOperateData[n8];
    }
}


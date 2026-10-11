/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class MainOperateData$a
implements Parcelable.Creator {
    public final MainOperateData a(Parcel object) {
        Object object2;
        ArrayList arrayList;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        Integer n9 = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList2 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                object2 = OperateItem.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(object2);
            }
            arrayList = arrayList2;
        }
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            n9 = n8;
        }
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        object2 = object;
        object = new MainOperateData(arrayList, string3, string4, n9, string5, string6);
        return object;
    }

    public final MainOperateData[] b(int n8) {
        return new MainOperateData[n8];
    }
}


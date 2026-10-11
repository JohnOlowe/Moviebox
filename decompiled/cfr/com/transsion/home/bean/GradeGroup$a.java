/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.GradeGroup;
import com.transsion.home.bean.GradeItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class GradeGroup$a
implements Parcelable.Creator {
    public final GradeGroup a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        ArrayList<Object> arrayList = null;
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            ArrayList<Object> arrayList2 = new ArrayList<Object>(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object e9;
                int n9 = ((Parcel)object).readInt();
                if (n9 == 0) {
                    n9 = 0;
                    e9 = null;
                } else {
                    e9 = GradeItem.CREATOR.createFromParcel((Parcel)object);
                }
                arrayList2.add(e9);
            }
            arrayList = arrayList2;
        }
        object = new GradeGroup(string2, arrayList);
        return object;
    }

    public final GradeGroup[] b(int n8) {
        return new GradeGroup[n8];
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.GradeBean;
import com.transsion.home.bean.GradeGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class GradeBean$a
implements Parcelable.Creator {
    public final GradeBean a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = GradeGroup.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        object2 = new GradeBean((List)object);
        return object2;
    }

    public final GradeBean[] b(int n8) {
        return new GradeBean[n8];
    }
}


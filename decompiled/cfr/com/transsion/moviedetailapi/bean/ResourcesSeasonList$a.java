/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class ResourcesSeasonList$a
implements Parcelable.Creator {
    public final ResourcesSeasonList a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList arrayList = null;
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = n8;
        }
        int n10 = ((Parcel)object).readInt();
        if (n10 != 0) {
            n9 = ((Parcel)object).readInt();
            ArrayList arrayList2 = new ArrayList(n9);
            for (int i8 = 0; i8 != n9; ++i8) {
                Object t8 = ResourcesSeason.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(t8);
            }
            arrayList = arrayList2;
        }
        object = new ResourcesSeasonList((Integer)object2, arrayList);
        return object;
    }

    public final ResourcesSeasonList[] b(int n8) {
        return new ResourcesSeasonList[n8];
    }
}


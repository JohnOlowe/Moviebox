/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.ResolutionItem;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class ResourcesSeason$a
implements Parcelable.Creator {
    public final ResourcesSeason a(Parcel object) {
        boolean bl;
        Object object2;
        boolean bl2;
        ArrayList arrayList;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        int n9 = ((Parcel)object).readInt();
        String string2 = ((Parcel)object).readString();
        int bl22 = ((Parcel)object).readInt();
        if (bl22 == 0) {
            boolean bl3 = false;
            object3 = null;
            arrayList = null;
        } else {
            boolean bl4 = ((Parcel)object).readInt();
            arrayList = new ArrayList(bl4 ? 1 : 0);
            for (bl2 = false; bl2 != bl4; bl2 += 1) {
                object2 = ResolutionItem.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(object2);
            }
        }
        int n10 = ((Parcel)object).readInt();
        bl2 = n10 != 0 ? (bl = true) : false;
        object3 = ResourcesSeason.class.getClassLoader();
        object = ((Parcel)object).readParcelable((ClassLoader)object3);
        object2 = object;
        object2 = (VipInfo)object;
        object = new ResourcesSeason(n8, n9, string2, arrayList, bl2, (VipInfo)object2);
        return object;
    }

    public final ResourcesSeason[] b(int n8) {
        return new ResourcesSeason[n8];
    }
}


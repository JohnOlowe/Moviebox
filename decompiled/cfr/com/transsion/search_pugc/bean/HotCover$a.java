/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.search_pugc.bean.HotCover;
import kotlin.jvm.internal.Intrinsics;

public final class HotCover$a
implements Parcelable.Creator {
    public final HotCover a(Parcel object) {
        HotCover hotCover;
        Object object2;
        Integer n8;
        Object object3;
        Integer n9;
        Intrinsics.h(object, "parcel");
        int n10 = ((Parcel)object).readInt();
        Integer n11 = null;
        if (n10 == 0) {
            n9 = null;
        } else {
            n10 = ((Parcel)object).readInt();
            object3 = n10;
            n9 = object3;
        }
        n10 = ((Parcel)object).readInt();
        if (n10 == 0) {
            n8 = null;
        } else {
            n10 = ((Parcel)object).readInt();
            object3 = n10;
            n8 = object3;
        }
        n10 = ((Parcel)object).readInt();
        if (n10 == 0) {
            object2 = null;
        } else {
            n10 = ((Parcel)object).readInt();
            object2 = object3 = Integer.valueOf(n10);
        }
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        Object object4 = ((Parcel)object).readString();
        Object object5 = object3 = ((Parcel)object).readSerializable();
        object5 = (GifBean)object3;
        Object object6 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object3 = hotCover;
        n11 = n9;
        n9 = n8;
        n8 = object2;
        object2 = string2;
        string2 = string3;
        string3 = object4;
        object4 = object5;
        object5 = object6;
        object6 = object;
        hotCover = new HotCover(n11, n9, n8, (String)object2, string2, string3, (GifBean)object4, (String)object5, (String)object);
        return hotCover;
    }

    public final HotCover[] b(int n8) {
        return new HotCover[n8];
    }
}


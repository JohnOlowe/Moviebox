/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelItem$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final TvChannelItem a(Parcel parcel) {
        ArrayList arrayList;
        Object object;
        Object object2;
        Parcel parcel2 = parcel;
        Object object3 = "parcel";
        Intrinsics.h(parcel, (String)object3);
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        Object object4 = null;
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = parcel.readInt();
            object2 = object3 = Integer.valueOf(n8);
        }
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = ImageInfo.CREATOR.createFromParcel(parcel2);
        }
        Object object5 = object3;
        object5 = (ImageInfo)object3;
        ArrayList<String> arrayList2 = parcel.createStringArrayList();
        n8 = parcel.readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = parcel.readInt();
            object = object3 = Integer.valueOf(n8);
        }
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 != 0) {
            n8 = parcel.readInt();
            object4 = new ArrayList(n8);
            arrayList = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object3 = StreamItem.CREATOR.createFromParcel(parcel2);
                ((ArrayList)object4).add(object3);
            }
        }
        arrayList = object4;
        object4 = parcel2;
        return new TvChannelItem(string2, (Integer)object2, string3, string4, string5, (ImageInfo)object5, arrayList2, (Integer)object, string6, string7, string8, string9, arrayList);
    }

    public final TvChannelItem[] b(int n8) {
        return new TvChannelItem[n8];
    }
}


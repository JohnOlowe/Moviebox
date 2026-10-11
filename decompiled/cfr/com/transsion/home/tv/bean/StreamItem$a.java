/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.StreamItem;
import kotlin.jvm.internal.Intrinsics;

public final class StreamItem$a
implements Parcelable.Creator {
    public final StreamItem a(Parcel object) {
        StreamItem streamItem;
        Object object2;
        Integer n8;
        Object object3;
        Object object4;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        Integer n10 = null;
        if (n9 == 0) {
            object4 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = object3 = Integer.valueOf(n9);
        }
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).readString();
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object3 = n9;
            n8 = object3;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object2 = object3 = Integer.valueOf(n9);
        }
        Object object6 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object3 = streamItem;
        n10 = object4;
        object4 = string4;
        string4 = string5;
        string5 = object5;
        object5 = n8;
        n8 = object2;
        object2 = object6;
        object6 = object;
        streamItem = new StreamItem(string2, string3, n10, (String)object4, string4, string5, (Integer)object5, n8, (String)object2, (String)object);
        return streamItem;
    }

    public final StreamItem[] b(int n8) {
        return new StreamItem[n8];
    }
}


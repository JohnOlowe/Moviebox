/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.SafeTag;
import com.transsion.ad.ps.model.Tag;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ItemDetail$a
implements Parcelable.Creator {
    public final ItemDetail a(Parcel parcel) {
        ItemDetail itemDetail;
        Serializable serializable;
        Object object;
        int n8;
        Object object2;
        Object object3;
        ArrayList<Serializable> arrayList;
        int n9;
        Object object4;
        Object object5 = parcel;
        Serializable serializable2 = "parcel";
        Intrinsics.h(parcel, (String)((Object)serializable2));
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        int n10 = parcel.readInt();
        if (n10 == 0) {
            object4 = null;
        } else {
            n10 = parcel.readInt();
            serializable2 = n10;
            object4 = serializable2;
        }
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        String string11 = parcel.readString();
        String string12 = parcel.readString();
        n10 = parcel.readInt();
        if (n10 == 0) {
            n9 = 0;
            arrayList = null;
        } else {
            n10 = parcel.readInt();
            object3 = new ArrayList(n10);
            arrayList = null;
            for (n9 = 0; n9 != n10; ++n9) {
                int n11 = parcel.readInt();
                if (n11 == 0) {
                    n11 = n10;
                    n10 = 0;
                    serializable2 = null;
                } else {
                    n11 = n10;
                    serializable2 = SafeTag.CREATOR.createFromParcel((Parcel)object5);
                }
                ((ArrayList)object3).add(serializable2);
                n10 = n11;
            }
            arrayList = object3;
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            object2 = arrayList;
            n10 = 0;
            serializable2 = null;
        } else {
            n10 = parcel.readInt();
            object3 = new ArrayList(n10);
            object2 = arrayList;
            arrayList = null;
            for (n9 = 0; n9 != n10; ++n9) {
                n8 = parcel.readInt();
                if (n8 == 0) {
                    n8 = n10;
                    n10 = 0;
                    serializable2 = null;
                } else {
                    n8 = n10;
                    serializable2 = Tag.CREATOR.createFromParcel((Parcel)object5);
                }
                ((ArrayList)object3).add(serializable2);
                n10 = n8;
            }
            serializable2 = object3;
        }
        int n12 = parcel.readInt();
        if (n12 == 0) {
            n8 = 0;
            object = null;
        } else {
            n12 = parcel.readInt();
            object = object3 = Integer.valueOf(n12);
        }
        String string13 = parcel.readString();
        n12 = parcel.readInt();
        if (n12 == 0) {
            boolean bl = false;
            object5 = null;
        } else {
            n12 = parcel.readInt();
            arrayList = new ArrayList<Serializable>(n12);
            object5 = null;
            for (int i8 = 0; i8 != n12; ++i8) {
                int n13;
                int n14 = parcel.readInt();
                if (n14 == 0) {
                    n13 = n12;
                    n12 = 0;
                    object3 = null;
                } else {
                    n14 = parcel.readInt();
                    serializable = Integer.valueOf(n14);
                    n13 = n12;
                    object3 = serializable;
                }
                arrayList.add((Serializable)object3);
                n12 = n13;
            }
            object5 = arrayList;
        }
        String string14 = parcel.readString();
        String string15 = parcel.readString();
        String string16 = parcel.readString();
        String string17 = parcel.readString();
        object3 = itemDetail;
        arrayList = object2;
        serializable = object;
        object2 = string13;
        object = object5;
        itemDetail = new ItemDetail(string2, string3, string4, string5, string6, string7, string8, (Integer)object4, string9, string10, string11, string12, arrayList, (List)((Object)serializable2), (Integer)serializable, string13, (List)object5, string14, string15, string16, string17);
        return itemDetail;
    }

    public final ItemDetail[] b(int n8) {
        return new ItemDetail[n8];
    }
}


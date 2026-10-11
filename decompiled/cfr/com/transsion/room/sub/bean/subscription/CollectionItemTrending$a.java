/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CollectionItemTrending;
import com.transsion.room.sub.bean.subscription.CoverTrending;
import com.transsion.room.sub.bean.subscription.CreatorTrending;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class CollectionItemTrending$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final CollectionItemTrending a(Parcel object) {
        Object object2;
        ArrayList arrayList;
        void var2_8;
        void var2_5;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        Object object3 = null;
        if (n8 == 0) {
            n8 = 0;
            Object var2_3 = null;
        } else {
            Object t8 = CoverTrending.CREATOR.createFromParcel((Parcel)object);
        }
        CoverTrending coverTrending = var2_5;
        coverTrending = (CoverTrending)var2_5;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            Object var2_6 = null;
        } else {
            Object t9 = CreatorTrending.CREATOR.createFromParcel((Parcel)object);
        }
        CreatorTrending creatorTrending = var2_8;
        creatorTrending = (CreatorTrending)var2_8;
        String string6 = ((Parcel)object).readString();
        ArrayList<String> arrayList2 = ((Parcel)object).createStringArrayList();
        int n9 = ((Parcel)object).readInt();
        String string7 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            object3 = new ArrayList(n8);
            arrayList = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object2 = ((Parcel)object).readSerializable();
                ((ArrayList)object3).add(object2);
            }
        }
        arrayList = object3;
        object2 = ((Parcel)object).readString();
        object3 = object;
        return new CollectionItemTrending(string3, string4, string5, coverTrending, creatorTrending, string6, arrayList2, n9, string7, arrayList, (String)object2);
    }

    public final CollectionItemTrending[] b(int n8) {
        return new CollectionItemTrending[n8];
    }
}


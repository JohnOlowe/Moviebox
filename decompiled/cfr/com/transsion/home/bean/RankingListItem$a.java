/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.RankingListItem;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class RankingListItem$a
implements Parcelable.Creator {
    public final RankingListItem a(Parcel object) {
        ClassLoader classLoader;
        ArrayList<Serializable> arrayList;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList<ClassLoader> arrayList2 = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Serializable>(n8);
            classLoader = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Serializable serializable = ((Parcel)object).readSerializable();
                arrayList.add(serializable);
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList<ClassLoader>(n8);
            while (n9 != n8) {
                classLoader = RankingListItem.class.getClassLoader();
                classLoader = ((Parcel)object).readParcelable(classLoader);
                arrayList2.add(classLoader);
                ++n9;
            }
        }
        object = ((Parcel)object).readString();
        RankingListItem rankingListItem = new RankingListItem(string2, arrayList, arrayList2, (String)object);
        return rankingListItem;
    }

    public final RankingListItem[] b(int n8) {
        return new RankingListItem[n8];
    }
}


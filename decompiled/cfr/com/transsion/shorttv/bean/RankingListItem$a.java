/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.bean.RankingListItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class RankingListItem$a
implements Parcelable.Creator {
    public final RankingListItem a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList<Serializable> arrayList = new ArrayList<Serializable>(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Serializable serializable = ((Parcel)object).readSerializable();
                arrayList.add(serializable);
            }
            object = arrayList;
        }
        RankingListItem rankingListItem = new RankingListItem(string2, string3, (List)object);
        return rankingListItem;
    }

    public final RankingListItem[] b(int n8) {
        return new RankingListItem[n8];
    }
}


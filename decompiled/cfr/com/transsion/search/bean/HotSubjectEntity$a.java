/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.HotSearchKeyWord;
import com.transsion.search.bean.HotSubjectEntity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class HotSubjectEntity$a
implements Parcelable.Creator {
    public final HotSubjectEntity a(Parcel object) {
        Object e9;
        ArrayList arrayList;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList<Object> arrayList2 = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n8);
            e9 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = HotRankItem.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList<Object>(n8);
            while (n9 != n8) {
                e9 = HotSearchKeyWord.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(e9);
                ++n9;
            }
        }
        object = new HotSubjectEntity(arrayList, arrayList2);
        return object;
    }

    public final HotSubjectEntity[] b(int n8) {
        return new HotSubjectEntity[n8];
    }
}


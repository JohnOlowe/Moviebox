/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.result.ResultWrapData;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class SearchResultEntity$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final SearchResultEntity a(Parcel object) {
        ArrayList arrayList;
        Serializable serializable;
        Intrinsics.h(object, "parcel");
        Serializable serializable2 = serializable = ((Parcel)object).readSerializable();
        serializable2 = (Pager)serializable;
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList arrayList2 = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n8);
            Object var10_10 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = TabItem.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList(n8);
            while (n9 != n8) {
                Object t9 = ResultWrapData.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(t9);
                ++n9;
            }
        }
        ArrayList arrayList3 = arrayList2;
        return new SearchResultEntity((Pager)serializable2, null, string2, arrayList, arrayList2, 2, null);
    }

    public final SearchResultEntity[] b(int n8) {
        return new SearchResultEntity[n8];
    }
}


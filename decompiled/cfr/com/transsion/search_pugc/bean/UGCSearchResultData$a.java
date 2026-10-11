/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.bean.UGCPager;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCSearchResultData$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final UGCSearchResultData a(Parcel object) {
        Object t8;
        Object object2;
        void var2_5;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = null;
        if (n8 == 0) {
            n8 = 0;
            Object var2_3 = null;
        } else {
            Object t9 = UGCPager.CREATOR.createFromParcel((Parcel)object);
        }
        UGCPager uGCPager = var2_5;
        uGCPager = (UGCPager)var2_5;
        n8 = ((Parcel)object).readInt();
        ArrayList arrayList2 = new ArrayList(n8);
        int n9 = 0;
        String string3 = null;
        for (int i8 = 0; i8 != n8; ++i8) {
            object2 = SearchResultItem.CREATOR.createFromParcel((Parcel)object);
            arrayList2.add(object2);
        }
        string3 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        object2 = new ArrayList(n8);
        String string4 = null;
        for (int i9 = 0; i9 != n8; ++i9) {
            t8 = SearchTab.CREATOR.createFromParcel((Parcel)object);
            ((ArrayList)object2).add(t8);
        }
        string4 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n8);
            while (n9 != n8) {
                t8 = SecondTab.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
                ++n9;
            }
        }
        t8 = arrayList;
        return new UGCSearchResultData(uGCPager, arrayList2, string3, (List)object2, string4, arrayList);
    }

    public final UGCSearchResultData[] b(int n8) {
        return new UGCSearchResultData[n8];
    }
}


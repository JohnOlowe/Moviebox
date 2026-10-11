/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchTab;
import kotlin.jvm.internal.Intrinsics;

public final class SearchTab$a
implements Parcelable.Creator {
    public final SearchTab a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        SearchTab searchTab = new SearchTab(string2, (String)object);
        return searchTab;
    }

    public final SearchTab[] b(int n8) {
        return new SearchTab[n8];
    }
}


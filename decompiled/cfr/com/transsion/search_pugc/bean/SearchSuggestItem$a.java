/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import kotlin.jvm.internal.Intrinsics;

public final class SearchSuggestItem$a
implements Parcelable.Creator {
    public final SearchSuggestItem a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        ClassLoader classLoader = SearchSuggestItem.class.getClassLoader();
        object = (UGCVerticalRank)((Parcel)object).readParcelable(classLoader);
        SearchSuggestItem searchSuggestItem = new SearchSuggestItem(string2, string3, (UGCVerticalRank)object);
        return searchSuggestItem;
    }

    public final SearchSuggestItem[] b(int n8) {
        return new SearchSuggestItem[n8];
    }
}


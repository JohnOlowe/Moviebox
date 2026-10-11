/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SearchResultItem$a
implements Parcelable.Creator {
    public final SearchResultItem a(Parcel parcel) {
        SearchResultItem searchResultItem;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        Object object = parcel.readSerializable();
        Serializable serializable = object;
        serializable = (UGCVideo)object;
        object = SearchResultItem.class;
        Object object2 = ((Class)object).getClassLoader();
        object2 = (UGCCollection)parcel.readParcelable((ClassLoader)object2);
        Object object3 = ((Class)object).getClassLoader();
        object3 = (UGCVerticalRank)parcel.readParcelable((ClassLoader)object3);
        object = ((Class)object).getClassLoader();
        Object object4 = object = parcel.readParcelable((ClassLoader)object);
        object4 = (UGCVideoHashTag)object;
        String string3 = parcel.readString();
        object = searchResultItem;
        searchResultItem = new SearchResultItem(string2, (UGCVideo)serializable, (UGCCollection)object2, (UGCVerticalRank)object3, (UGCVideoHashTag)object4, string3);
        return searchResultItem;
    }

    public final SearchResultItem[] b(int n8) {
        return new SearchResultItem[n8];
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.SearchSuggestEntity;
import com.transsion.search.bean.SuggestEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SearchSuggestEntity$a
implements Parcelable.Creator {
    public final SearchSuggestEntity a(Parcel object) {
        SearchSuggestEntity searchSuggestEntity;
        Object object2;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            searchSuggestEntity = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = SuggestEntity.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(t8);
            }
            object3 = object2;
        }
        object2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        searchSuggestEntity = new SearchSuggestEntity((List)object3, (String)object2, (String)object);
        return searchSuggestEntity;
    }

    public final SearchSuggestEntity[] b(int n8) {
        return new SearchSuggestEntity[n8];
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.result.SearchResultTabFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchResultTabFragment$a {
    private SearchResultTabFragment$a() {
    }

    public /* synthetic */ SearchResultTabFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchResultTabFragment a(String object, TabItem tabItem, SearchResultEntity searchResultEntity, String string2) {
        Bundle bundle = new Bundle();
        String string3 = "tabKeyword";
        bundle.putString(string3, (String)object);
        object = "tabItem";
        bundle.putParcelable((String)object, tabItem);
        if (searchResultEntity != null) {
            object = "tabResult";
            bundle.putParcelable((String)object, searchResultEntity);
        }
        bundle.putString("searchFrom", string2);
        object = new SearchResultTabFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}


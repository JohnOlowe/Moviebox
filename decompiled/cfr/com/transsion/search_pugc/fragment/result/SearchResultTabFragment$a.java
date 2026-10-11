/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.os.Bundle;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchResultTabFragment$a {
    private SearchResultTabFragment$a() {
    }

    public /* synthetic */ SearchResultTabFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchResultTabFragment a(String string2, UGCSearchResultData uGCSearchResultData, SearchTab searchTab, String string3, String string4) {
        SearchResultTabFragment searchResultTabFragment = new SearchResultTabFragment();
        Bundle bundle = new Bundle();
        bundle.putString("keyword", string2);
        bundle.putParcelable("tabItem", searchTab);
        bundle.putParcelable("searchData", uGCSearchResultData);
        bundle.putString("searchFrom", string3);
        bundle.putString("form_ugc_video_id", string4);
        searchResultTabFragment.setArguments(bundle);
        return searchResultTabFragment;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment;

import android.os.Bundle;
import com.transsion.search.fragment.SearchSubjectFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchSubjectFragment$a {
    private SearchSubjectFragment$a() {
    }

    public /* synthetic */ SearchSubjectFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchSubjectFragment a(String string2, String string3, boolean bl) {
        SearchSubjectFragment searchSubjectFragment = new SearchSubjectFragment();
        Bundle bundle = new Bundle();
        bundle.putString("hot_search_word", string2);
        bundle.putString("keyword", string3);
        bundle.putBoolean("back_exit", bl);
        searchSubjectFragment.setArguments(bundle);
        return searchSubjectFragment;
    }
}


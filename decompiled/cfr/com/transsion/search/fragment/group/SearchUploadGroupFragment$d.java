/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import com.transsion.publish.api.GroupBean;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import com.transsion.search.viewmodel.SearchViewModel;
import sq.a;

public final class SearchUploadGroupFragment$d
implements a {
    final /* synthetic */ SearchUploadGroupFragment a;

    SearchUploadGroupFragment$d(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public void a() {
        SearchViewModel searchViewModel;
        Object object = SearchUploadGroupFragment.access$getSelectGroup$p(this.a);
        if (object != null && (object = ((GroupBean)object).getGroupId()) != null && (searchViewModel = SearchUploadGroupFragment.access$getMSearchViewModel$p(this.a)) != null) {
            searchViewModel.y((String)object);
        }
    }

    public void b() {
    }
}


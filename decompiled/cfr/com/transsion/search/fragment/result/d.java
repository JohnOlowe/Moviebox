/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.view.View;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.search.fragment.result.SearchResultFragment;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ SearchResultFragment a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ResourcesRequestView c;

    public /* synthetic */ d(SearchResultFragment searchResultFragment, String string2, ResourcesRequestView resourcesRequestView) {
        this.a = searchResultFragment;
        this.b = string2;
        this.c = resourcesRequestView;
    }

    public final void onClick(View view) {
        SearchResultFragment searchResultFragment = this.a;
        String string2 = this.b;
        ResourcesRequestView resourcesRequestView = this.c;
        SearchResultFragment.e0(searchResultFragment, string2, resourcesRequestView, view);
    }
}


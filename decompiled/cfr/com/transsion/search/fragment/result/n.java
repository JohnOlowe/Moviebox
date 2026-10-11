/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.view.View;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.search.fragment.result.SearchResultTabFragment;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ SearchResultTabFragment a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ResourcesRequestView c;

    public /* synthetic */ n(SearchResultTabFragment searchResultTabFragment, String string2, ResourcesRequestView resourcesRequestView) {
        this.a = searchResultTabFragment;
        this.b = string2;
        this.c = resourcesRequestView;
    }

    public final void onClick(View view) {
        SearchResultTabFragment searchResultTabFragment = this.a;
        String string2 = this.b;
        ResourcesRequestView resourcesRequestView = this.c;
        SearchResultTabFragment.b0(searchResultTabFragment, string2, resourcesRequestView, view);
    }
}


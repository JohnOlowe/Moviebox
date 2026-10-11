package com.transsion.search.fragment.result;

import android.view.View;
import com.transsion.baseui.widget.ResourcesRequestView;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultTabFragment f60942a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f60943b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ResourcesRequestView f60944c;

    public /* synthetic */ n(SearchResultTabFragment searchResultTabFragment, String str, ResourcesRequestView resourcesRequestView) {
        this.f60942a = searchResultTabFragment;
        this.f60943b = str;
        this.f60944c = resourcesRequestView;
    }

    public final void onClick(View view) {
        SearchResultTabFragment.E0(this.f60942a, this.f60943b, this.f60944c, view);
    }
}

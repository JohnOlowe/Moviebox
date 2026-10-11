package com.transsion.search.fragment.result;

import android.view.View;
import com.transsion.baseui.widget.ResourcesRequestView;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment f60929a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f60930b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ResourcesRequestView f60931c;

    public /* synthetic */ d(SearchResultFragment searchResultFragment, String str, ResourcesRequestView resourcesRequestView) {
        this.f60929a = searchResultFragment;
        this.f60930b = str;
        this.f60931c = resourcesRequestView;
    }

    public final void onClick(View view) {
        SearchResultFragment.t0(this.f60929a, this.f60930b, this.f60931c, view);
    }
}

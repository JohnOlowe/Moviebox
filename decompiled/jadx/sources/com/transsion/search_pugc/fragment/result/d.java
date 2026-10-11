package com.transsion.search_pugc.fragment.result;

import com.transsion.publish.model.PostEntity;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment f64637a;

    public /* synthetic */ d(SearchResultFragment searchResultFragment) {
        this.f64637a = searchResultFragment;
    }

    public final Object invoke(Object obj) {
        return SearchResultFragment.q0(this.f64637a, (PostEntity) obj);
    }
}

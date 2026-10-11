package com.transsion.search.fragment.result;

import com.transsion.publish.model.PostEntity;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultFragment f60928a;

    public /* synthetic */ c(SearchResultFragment searchResultFragment) {
        this.f60928a = searchResultFragment;
    }

    public final Object invoke(Object obj) {
        return SearchResultFragment.q0(this.f60928a, (PostEntity) obj);
    }
}

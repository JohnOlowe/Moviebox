package com.transsion.home.fragment.tab;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseHomeSubFragment f54518a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseProviderMultiAdapter f54519b;

    public /* synthetic */ e(BaseHomeSubFragment baseHomeSubFragment, BaseProviderMultiAdapter baseProviderMultiAdapter) {
        this.f54518a = baseHomeSubFragment;
        this.f54519b = baseProviderMultiAdapter;
    }

    public final Object invoke(Object obj) {
        return HomePreferencesUiHelperKt.p(this.f54518a, this.f54519b, (Pair) obj);
    }
}

/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ BaseHomeSubFragment a;
    public final /* synthetic */ BaseProviderMultiAdapter b;

    public /* synthetic */ e(BaseHomeSubFragment baseHomeSubFragment, BaseProviderMultiAdapter baseProviderMultiAdapter) {
        this.a = baseHomeSubFragment;
        this.b = baseProviderMultiAdapter;
    }

    public final Object invoke(Object object) {
        BaseHomeSubFragment baseHomeSubFragment = this.a;
        BaseProviderMultiAdapter baseProviderMultiAdapter = this.b;
        object = (Pair)object;
        return HomePreferencesUiHelperKt.d(baseHomeSubFragment, baseProviderMultiAdapter, (Pair)object);
    }
}


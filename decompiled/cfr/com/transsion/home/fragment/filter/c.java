/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.tn.lib.view.NoNetworkBigView;
import com.transsion.home.fragment.filter.FilterFragment;
import kotlin.jvm.functions.Function0;

public final class c
implements Function0 {
    public final /* synthetic */ NoNetworkBigView a;
    public final /* synthetic */ FilterFragment b;

    public /* synthetic */ c(NoNetworkBigView noNetworkBigView, FilterFragment filterFragment) {
        this.a = noNetworkBigView;
        this.b = filterFragment;
    }

    public final Object invoke() {
        NoNetworkBigView noNetworkBigView = this.a;
        FilterFragment filterFragment = this.b;
        return FilterFragment.v0(noNetworkBigView, filterFragment);
    }
}


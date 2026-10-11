/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.filter.FilterFragment;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ FilterFragment a;

    public /* synthetic */ i(FilterFragment filterFragment) {
        this.a = filterFragment;
    }

    public final Object invoke(Object object) {
        FilterFragment filterFragment = this.a;
        object = (RefreshBaseDto)object;
        return FilterFragment.t0(filterFragment, (RefreshBaseDto)object);
    }
}


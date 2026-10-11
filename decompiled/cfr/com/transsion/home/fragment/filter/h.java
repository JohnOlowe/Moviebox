/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.fragment.filter.FilterFragment;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ FilterFragment a;

    public /* synthetic */ h(FilterFragment filterFragment) {
        this.a = filterFragment;
    }

    public final Object invoke(Object object) {
        FilterFragment filterFragment = this.a;
        object = (BaseDto)object;
        return FilterFragment.E0(filterFragment, (BaseDto)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.transsion.home.fragment.filter.FilterFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import tl.a;

final class FilterFragment$initFilter$1
extends FunctionReferenceImpl
implements Function1 {
    FilterFragment$initFilter$1(Object object) {
        super(1, object, FilterFragment.class, "reportClick", "reportClick(Lcom/transsion/home/view/filter/item/FilterItem;)V", 0);
    }

    public final void invoke(a a9) {
        Intrinsics.h(a9, "p0");
        FilterFragment.N0((FilterFragment)this.receiver, a9);
    }
}


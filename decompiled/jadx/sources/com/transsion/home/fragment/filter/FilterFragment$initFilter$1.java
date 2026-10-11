package com.transsion.home.fragment.filter;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import tl.a;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
/* synthetic */ class FilterFragment$initFilter$1 extends FunctionReferenceImpl implements Function1<a, Unit> {
    FilterFragment$initFilter$1(Object obj) {
        super(1, obj, FilterFragment.class, "reportClick", "reportClick(Lcom/transsion/home/view/filter/item/FilterItem;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return Unit.f74408a;
    }

    public final void invoke(a aVar) {
        Intrinsics.h(aVar, "p0");
        ((FilterFragment) this.receiver).y1(aVar);
    }
}

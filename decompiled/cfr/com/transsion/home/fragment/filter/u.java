/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import kotlin.jvm.functions.Function1;

public final class u
implements Function1 {
    public final /* synthetic */ UGCFilterFragment a;

    public /* synthetic */ u(UGCFilterFragment uGCFilterFragment) {
        this.a = uGCFilterFragment;
    }

    public final Object invoke(Object object) {
        UGCFilterFragment uGCFilterFragment = this.a;
        object = (UGCFilterItem)object;
        return UGCFilterFragment.x0(uGCFilterFragment, (UGCFilterItem)object);
    }
}


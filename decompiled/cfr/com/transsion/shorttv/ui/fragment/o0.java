/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.functions.Function1;

public final class o0
implements Function1 {
    public final /* synthetic */ ShortTvDetailListFragment a;

    public /* synthetic */ o0(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public final Object invoke(Object object) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        object = (ShortTVItem)object;
        return ShortTvDetailListFragment.n0(shortTvDetailListFragment, (ShortTVItem)object);
    }
}


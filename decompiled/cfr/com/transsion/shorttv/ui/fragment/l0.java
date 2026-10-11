/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.functions.Function1;

public final class l0
implements Function1 {
    public final /* synthetic */ ShortTvDetailListFragment a;

    public /* synthetic */ l0(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public final Object invoke(Object object) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        object = (Subject)object;
        return ShortTvDetailListFragment.r0(shortTvDetailListFragment, (Subject)object);
    }
}


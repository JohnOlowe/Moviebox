/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.functions.Function1;

public final class u
implements Function1 {
    public final /* synthetic */ ShortTvDetailListFragment a;

    public /* synthetic */ u(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public final Object invoke(Object object) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        object = (ShorttvModel$UGCVideo)object;
        return ShortTvDetailListFragment.l0(shortTvDetailListFragment, (ShorttvModel$UGCVideo)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.content.Context;
import com.transsion.shorttv.base.widget.NoNetworkBigView;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.functions.Function0;

public final class b0
implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ NoNetworkBigView b;
    public final /* synthetic */ ShortTvDetailListFragment c;

    public /* synthetic */ b0(Context context, NoNetworkBigView noNetworkBigView, ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = context;
        this.b = noNetworkBigView;
        this.c = shortTvDetailListFragment;
    }

    public final Object invoke() {
        Context context = this.a;
        NoNetworkBigView noNetworkBigView = this.b;
        ShortTvDetailListFragment shortTvDetailListFragment = this.c;
        return ShortTvDetailListFragment.k0(context, noNetworkBigView, shortTvDetailListFragment);
    }
}


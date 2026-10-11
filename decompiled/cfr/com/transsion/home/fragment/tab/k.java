/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.tn.lib.view.NoNetworkBigView;
import com.transsion.home.fragment.tab.MovieFragment;
import kotlin.jvm.functions.Function0;

public final class k
implements Function0 {
    public final /* synthetic */ NoNetworkBigView a;
    public final /* synthetic */ MovieFragment b;

    public /* synthetic */ k(NoNetworkBigView noNetworkBigView, MovieFragment movieFragment) {
        this.a = noNetworkBigView;
        this.b = movieFragment;
    }

    public final Object invoke() {
        NoNetworkBigView noNetworkBigView = this.a;
        MovieFragment movieFragment = this.b;
        return MovieFragment.y0(noNetworkBigView, movieFragment);
    }
}


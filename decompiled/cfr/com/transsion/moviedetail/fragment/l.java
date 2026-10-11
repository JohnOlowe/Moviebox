/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.moviedetailapi.bean.DubsInfo;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ MovieDetailFragment a;

    public /* synthetic */ l(MovieDetailFragment movieDetailFragment) {
        this.a = movieDetailFragment;
    }

    public final Object invoke(Object object) {
        MovieDetailFragment movieDetailFragment = this.a;
        object = (DubsInfo)object;
        return MovieDetailFragment.o0(movieDetailFragment, (DubsInfo)object);
    }
}


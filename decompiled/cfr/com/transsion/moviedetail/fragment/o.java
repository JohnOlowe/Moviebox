/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ RestrictTipsDialog a;
    public final /* synthetic */ MovieDetailFragment b;

    public /* synthetic */ o(RestrictTipsDialog restrictTipsDialog, MovieDetailFragment movieDetailFragment) {
        this.a = restrictTipsDialog;
        this.b = movieDetailFragment;
    }

    public final Object invoke(Object object) {
        RestrictTipsDialog restrictTipsDialog = this.a;
        MovieDetailFragment movieDetailFragment = this.b;
        boolean bl = (Boolean)object;
        return MovieDetailFragment.D0(restrictTipsDialog, movieDetailFragment, bl);
    }
}


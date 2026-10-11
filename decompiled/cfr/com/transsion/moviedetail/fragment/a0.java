/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ MovieDetailFragment a;

    public /* synthetic */ a0(MovieDetailFragment movieDetailFragment) {
        this.a = movieDetailFragment;
    }

    public final Object invoke(Object object) {
        MovieDetailFragment movieDetailFragment = this.a;
        object = (AddToDownloadEvent)object;
        return MovieDetailFragment.x0(movieDetailFragment, (AddToDownloadEvent)object);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ MovieDetailFragment a;

    public /* synthetic */ j(MovieDetailFragment movieDetailFragment) {
        this.a = movieDetailFragment;
    }

    public final Object invoke(Object object) {
        MovieDetailFragment movieDetailFragment = this.a;
        object = (DownloadListBean)object;
        return MovieDetailFragment.u0(movieDetailFragment, (DownloadListBean)object);
    }
}


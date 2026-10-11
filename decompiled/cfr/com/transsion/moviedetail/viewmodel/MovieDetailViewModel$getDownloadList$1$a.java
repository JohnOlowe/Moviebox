/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class MovieDetailViewModel$getDownloadList$1$a
implements c {
    final /* synthetic */ MovieDetailViewModel a;

    MovieDetailViewModel$getDownloadList$1$a(MovieDetailViewModel movieDetailViewModel) {
        this.a = movieDetailViewModel;
    }

    public final Object a(DownloadListBean downloadListBean, Continuation continuation) {
        this.a.w().n(downloadListBean);
        return Unit.a;
    }
}


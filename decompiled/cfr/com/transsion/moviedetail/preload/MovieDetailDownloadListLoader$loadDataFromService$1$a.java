/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import qm.b;

final class MovieDetailDownloadListLoader$loadDataFromService$1$a
implements c {
    final /* synthetic */ MovieDetailDownloadListLoader a;

    MovieDetailDownloadListLoader$loadDataFromService$1$a(MovieDetailDownloadListLoader movieDetailDownloadListLoader) {
        this.a = movieDetailDownloadListLoader;
    }

    public final Object a(DownloadListBean object, Continuation object2) {
        if (object == null) {
            object = this.a;
            object2 = null;
            ((b)object).c(null);
        } else {
            object2 = this.a;
            ((b)object2).d(object);
        }
        return Unit.a;
    }
}


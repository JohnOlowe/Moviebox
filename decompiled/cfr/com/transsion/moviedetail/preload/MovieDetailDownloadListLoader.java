/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import androidx.lifecycle.b0;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader$loadDataFromService$1;
import com.transsion.moviedetail.preload.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import qm.b;
import qy.a;

public final class MovieDetailDownloadListLoader
extends b {
    private String f;
    private final Lazy g;

    public MovieDetailDownloadListLoader(String object) {
        Intrinsics.h(object, "subjectId");
        this.f = object;
        object = new c();
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a k() {
        return MovieDetailDownloadListLoader.o();
    }

    public static final /* synthetic */ a l(MovieDetailDownloadListLoader movieDetailDownloadListLoader) {
        return movieDetailDownloadListLoader.m();
    }

    private final a m() {
        return (a)this.g.getValue();
    }

    private static final a o() {
        return (a)zg.c.e.a().h(a.class);
    }

    public void h(b0 object) {
        n0 n02 = o0.a(y0.b());
        MovieDetailDownloadListLoader$loadDataFromService$1 movieDetailDownloadListLoader$loadDataFromService$1 = new MovieDetailDownloadListLoader$loadDataFromService$1(this, null);
        object = i.d(n02, null, null, movieDetailDownloadListLoader$loadDataFromService$1, 3, null);
        this.j((t1)object);
    }

    public final String n() {
        return this.f;
    }

    public final void p(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.f = string2;
    }
}


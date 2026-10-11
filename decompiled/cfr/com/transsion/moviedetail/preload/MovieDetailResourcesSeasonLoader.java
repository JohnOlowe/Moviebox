/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import androidx.lifecycle.b0;
import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader$loadDataFromService$1;
import com.transsion.moviedetail.preload.e;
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
import zg.c;

public final class MovieDetailResourcesSeasonLoader
extends b {
    private String f;
    private final Lazy g;

    public MovieDetailResourcesSeasonLoader(String object) {
        Intrinsics.h(object, "subjectId");
        this.f = object;
        object = new e();
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a k() {
        return MovieDetailResourcesSeasonLoader.o();
    }

    public static final /* synthetic */ a l(MovieDetailResourcesSeasonLoader movieDetailResourcesSeasonLoader) {
        return movieDetailResourcesSeasonLoader.m();
    }

    private final a m() {
        return (a)this.g.getValue();
    }

    private static final a o() {
        return (a)c.e.a().h(a.class);
    }

    public void h(b0 object) {
        n0 n02 = o0.a(y0.b());
        MovieDetailResourcesSeasonLoader$loadDataFromService$1 movieDetailResourcesSeasonLoader$loadDataFromService$1 = new MovieDetailResourcesSeasonLoader$loadDataFromService$1(this, null);
        object = i.d(n02, null, null, movieDetailResourcesSeasonLoader$loadDataFromService$1, 3, null);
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


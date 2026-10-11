/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import qm.b;

final class MovieDetailResourcesSeasonLoader$loadDataFromService$1$a
implements c {
    final /* synthetic */ MovieDetailResourcesSeasonLoader a;

    MovieDetailResourcesSeasonLoader$loadDataFromService$1$a(MovieDetailResourcesSeasonLoader movieDetailResourcesSeasonLoader) {
        this.a = movieDetailResourcesSeasonLoader;
    }

    public final Object a(ResourcesSeasonList object, Continuation object2) {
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


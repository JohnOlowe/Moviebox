/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class MovieDetailViewModel$wantToSee$1$a
implements c {
    final /* synthetic */ MovieDetailViewModel a;

    MovieDetailViewModel$wantToSee$1$a(MovieDetailViewModel movieDetailViewModel) {
        this.a = movieDetailViewModel;
    }

    public final Object a(BaseDto baseDto, Continuation continuation) {
        a$a.f(lg.a.a, "MovieDetailViewModel", "end", false, 4, null);
        MovieDetailViewModel.p(this.a).q(baseDto);
        return Unit.a;
    }
}


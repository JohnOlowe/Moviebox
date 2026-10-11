/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.publish.model.PostEntity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class MovieDetailViewModel$postRequestResource$1$a
implements c {
    final /* synthetic */ MovieDetailViewModel a;

    MovieDetailViewModel$postRequestResource$1$a(MovieDetailViewModel movieDetailViewModel) {
        this.a = movieDetailViewModel;
    }

    public final Object a(PostEntity postEntity, Continuation continuation) {
        this.a.H().n(postEntity);
        return Unit.a;
    }
}


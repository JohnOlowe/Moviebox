/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.RoomEntranceResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class MovieDetailViewModel$getRoomPostEntrance$1$a
implements c {
    final /* synthetic */ MovieDetailViewModel a;

    MovieDetailViewModel$getRoomPostEntrance$1$a(MovieDetailViewModel movieDetailViewModel) {
        this.a = movieDetailViewModel;
    }

    public final Object a(RoomEntranceResponse roomEntranceResponse, Continuation continuation) {
        this.a.I().n(roomEntranceResponse);
        return Unit.a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class LocationPlaceViewModel$getCache$1$a
implements c {
    final /* synthetic */ LocationPlaceViewModel a;

    LocationPlaceViewModel$getCache$1$a(LocationPlaceViewModel locationPlaceViewModel) {
        this.a = locationPlaceViewModel;
    }

    public final Object a(List list2, Continuation continuation) {
        LocationPlaceViewModel.d(this.a).q(list2);
        return Unit.a;
    }
}


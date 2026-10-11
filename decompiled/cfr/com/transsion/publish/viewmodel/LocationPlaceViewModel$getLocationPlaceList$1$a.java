/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.publish.api.bean.LocationPlaceBean;
import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class LocationPlaceViewModel$getLocationPlaceList$1$a
implements c {
    final /* synthetic */ LocationPlaceViewModel a;

    LocationPlaceViewModel$getLocationPlaceList$1$a(LocationPlaceViewModel locationPlaceViewModel) {
        this.a = locationPlaceViewModel;
    }

    public final Object a(LocationPlaceBean list2, Continuation object) {
        object = LocationPlaceViewModel.e(this.a);
        list2 = list2 != null ? ((LocationPlaceBean)((Object)list2)).getItems() : null;
        ((b0)object).n(list2);
        return Unit.a;
    }
}


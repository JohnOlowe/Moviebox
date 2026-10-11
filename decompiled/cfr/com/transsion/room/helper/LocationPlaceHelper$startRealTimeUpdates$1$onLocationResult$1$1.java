/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import android.location.Address;
import com.transsion.room.api.bean.LocationPlace;
import com.transsion.room.helper.LocationPlaceHelper;
import com.transsion.room.helper.LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ double $latitude;
    final /* synthetic */ double $longitude;
    int label;

    LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1(double d9, double d10, Function1 function1, Continuation continuation) {
        this.$latitude = d9;
        this.$longitude = d10;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        double d9 = this.$latitude;
        double d10 = this.$longitude;
        Function1 function1 = this.$callback;
        object = new LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1(d9, d10, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object3 = LocationPlaceHelper.a;
            double d9 = this.$latitude;
            double d10 = this.$longitude;
            Address address = LocationPlaceHelper.h((LocationPlaceHelper)object3, d9, d10);
            object = a.a;
            d9 = this.$longitude;
            d10 = this.$latitude;
            Object object4 = new StringBuilder();
            String string2 = "Location--update--------------2 success ";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(d9);
            ((StringBuilder)object4).append(", :");
            ((StringBuilder)object4).append(d10);
            ((StringBuilder)object4).append(", address:");
            ((StringBuilder)object4).append(address);
            object4 = ((StringBuilder)object4).toString();
            ((a$a)object).c("LocationP", (String)object4, n9 != 0);
            d9 = this.$latitude;
            d10 = this.$longitude;
            object = LocationPlaceHelper.g((LocationPlaceHelper)object3, d9, d10, address);
            object4 = y0.c();
            Function1 function1 = this.$callback;
            object3 = new LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1$1(function1, (LocationPlace)object, null);
            this.label = n9;
            object = i.g((CoroutineContext)object4, (Function2)object3, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}


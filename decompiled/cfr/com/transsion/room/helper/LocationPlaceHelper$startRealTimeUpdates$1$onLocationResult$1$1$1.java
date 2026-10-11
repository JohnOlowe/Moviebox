/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.transsion.room.api.bean.LocationPlace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ LocationPlace $data;
    int label;

    LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1$1(Function1 function1, LocationPlace locationPlace, Continuation continuation) {
        this.$callback = function1;
        this.$data = locationPlace;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        LocationPlace locationPlace = this.$data;
        object = new LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1$1(function1, locationPlace, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$callback;
            LocationPlace locationPlace = this.$data;
            object.invoke(locationPlace);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

